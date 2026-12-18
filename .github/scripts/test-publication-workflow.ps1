# --------------------------------------------------------------------------
# Gurux Ltd
#
# Copyright (c) Gurux Ltd.
#
# This file is part of Gurux Device Framework.
#
# Commit: $Format:%H$
# Date:   $Format:%cI$
#
# This software is available under either of the following licenses:
#
# 1. GNU General Public License, version 2 only (GPL-2.0-only).
#    See the LICENSE file included with this distribution.
#
# 2. A commercial license granted by Gurux Ltd under a separate written
#    agreement. Use under this option requires a valid commercial license
#    and is governed by the terms of that agreement.
#
# If you have not obtained a commercial license from Gurux Ltd,
# use of this software is governed by GPL-2.0-only.
#
# Commercial licensing: https://www.gurux.fi/
#
# SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
# --------------------------------------------------------------------------

<#
.SYNOPSIS
Tests atomic release reservation and recovery with temporary local Git remotes.
.DESCRIPTION
Exercises both main and master, literal and property-based SCM tags, original
source isolation, concurrent-event order, tag floors, Central failures, retries
and broken mappings. Maven builds are omitted and Central responses are mocked.
No external repository, package publication or production credential is used.
#>
[CmdletBinding()]
param()
$ErrorActionPreference = 'Stop'
$prepareScript = Join-Path $PSScriptRoot 'prepare-maven-release.ps1'
$testRoot = Join-Path ([IO.Path]::GetTempPath()) ('gurux-release-tests-' + [guid]::NewGuid().ToString('N'))
$utf8 = [Text.UTF8Encoding]::new($false)
$bash = (Get-Command bash -ErrorAction SilentlyContinue).Source
if ($IsWindows) {
    $bash = Join-Path (Split-Path (Split-Path (Get-Command git).Source)) 'bin/bash.exe'
}
$checks = 0

function Start-Sleep {
    # Record retry delays without delaying local or CI tests.
    param([int] $Seconds)
    $retryDelays.Add($Seconds)
}

function Invoke-RestMethod {
    # Never contact Central in a fixture.
    param($Method, $TimeoutSec, $MaximumRedirection, $Uri, $Headers)
    if ($Method -ne 'Post' -or $Uri -cne "https://central.sonatype.com/api/v1/publisher/status?id=$fixtureId") {
        throw 'Unexpected status request.'
    }
    return $fixtureDeployment
}

function Invoke-TestGit {
    <# Runs Git in a fixture and returns output without exposing real credentials. #>
    param([string] $At, [string[]] $GitArgs, [switch] $AllowFailure)
    $PSNativeCommandUseErrorActionPreference = $false
    $output = & git -C $At @GitArgs 2>&1
    $code = $LASTEXITCODE
    if ($code -ne 0 -and -not $AllowFailure) {
        throw ($output | Out-String)
    }
    return ($output | Out-String).Trim()
}

function New-TestPush {
    <# Creates a later user commit without discarding the bot's version updates. #>
    param([string] $Name)
    Invoke-TestGit $seed @('pull','--ff-only','origin',$branch) | Out-Null
    [IO.File]::WriteAllText((Join-Path $seed ($Name + '.txt')),$Name,$utf8)
    Invoke-TestGit $seed @('add','--',($Name + '.txt')) | Out-Null
    Invoke-TestGit $seed @('commit','-m',$Name) | Out-Null
    Invoke-TestGit $seed @('push','origin',"HEAD:refs/heads/$branch") | Out-Null
    return Invoke-TestGit $seed @('rev-parse','HEAD')
}

function Invoke-TestRelease {
    <# Starts from a fresh exact-SHA checkout, matching a GitHub Actions rerun. #>
    param([string] $Sha, [string] $Name, [switch] $ExpectFailure, [switch] $Build,
        [hashtable] $Recovery = @{})
    $checkout = Join-Path $fixture $Name
    Invoke-TestGit $fixture @('clone','--quiet','--branch',$branch,$remote,$checkout) | Out-Null
    Invoke-TestGit $checkout @('checkout','--detach',$Sha) | Out-Null
    $failed = $false
    $result = $null
    try {
        $result = & $prepareScript -Branch $branch -SourceSha $Sha -RepositoryPath $checkout -CentralProbe $probe -TempRoot $fixture -Build:$Build @Recovery
    } catch {
        $failed = $true
        $failureMessage = $_.Exception.Message
        if (-not $ExpectFailure) {
            throw
        }
    }
    if ($ExpectFailure) {
        if (-not $failed) {
            throw 'The invalid release was accepted.'
        }
        if ((Invoke-TestGit $checkout @('rev-parse','HEAD')) -cne $Sha -or
                (Invoke-TestGit $checkout @('status','--porcelain','--untracked-files=no'))) {
            $actualHead = Invoke-TestGit $checkout @('rev-parse','HEAD')
            $actualStatus = Invoke-TestGit $checkout @('status','--porcelain','--untracked-files=no')
            throw "A failed preparation did not restore its source checkout: $failureMessage; HEAD=$actualHead; expected=$Sha; status=$actualStatus"
        }
        return
    }
    if ($Recovery.ResumeTag) {
        $Sha = (Invoke-TestGit $remote @('rev-parse',"refs/tags/$($Recovery.ResumeTag)^"))
    }
    if ($result.Source -cne $Sha -or $result.Tag -cne "v$($result.Version)") {
        throw 'Release output does not match the push.'
    }
    $tagCommit = Invoke-TestGit $remote @('rev-parse',"refs/tags/$($result.Tag)^{commit}")
    Invoke-TestGit $remote @('merge-base','--is-ancestor',$tagCommit,$branch) | Out-Null
    $parent = Invoke-TestGit $remote @('rev-parse',"$tagCommit^")
    $changed = Invoke-TestGit $remote @('diff-tree','--no-commit-id','--name-only','-r',$Sha,$tagCommit)
    if ($result.Commit -cne $tagCommit -or $parent -cne $Sha -or $changed -cne 'development/pom.xml') {
        throw 'The tag does not identify a POM-only child of the source commit.'
    }
    return $result
}

function Set-TestHook {
    <# Installs a shell hook in the local bare remote to exercise atomic push rejection. #>
    param([string] $Text)
    if (-not $bash -or -not (Test-Path -LiteralPath $bash)) {
        throw 'Git Bash or Bash is required to exercise receive-hook failures.'
    }
    $path = Join-Path $remote 'hooks/pre-receive'
    [IO.File]::WriteAllText($path,$Text.Replace("`r`n","`n") + "`n",$utf8)
    & $bash -c 'chmod +x "$1"' -- $path.Replace('\','/')
    if ($LASTEXITCODE -ne 0) {
        throw 'Unable to enable the receive hook.'
    }
}

try {
    New-Item -ItemType Directory -Path $testRoot | Out-Null
    foreach ($branch in @('master','main')) {
        $fixture = Join-Path $testRoot $branch
        $remote = Join-Path $fixture 'remote.git'
        $seed = Join-Path $fixture 'seed'
        New-Item -ItemType Directory -Force $fixture,$seed | Out-Null
        Invoke-TestGit $fixture @('init','--bare',"--initial-branch=$branch",$remote) | Out-Null
        Invoke-TestGit $seed @('init',"--initial-branch=$branch") | Out-Null
        Invoke-TestGit $seed @('config','user.name','Local release test') | Out-Null
        Invoke-TestGit $seed @('config','user.email','release-test@example.invalid') | Out-Null
        Invoke-TestGit $seed @('remote','add','origin',$remote) | Out-Null
        New-Item -ItemType Directory -Path (Join-Path $seed 'development'),(Join-Path $seed 'example') | Out-Null
        $developmentSuffix = '-SNAPSHOT'
        $properties = ''
        $scm = 'HEAD'
        if ($branch -eq 'main') {
            $properties = '<properties><scm.tag>HEAD</scm.tag></properties>'
            $scm = '${scm.tag}'
        }
        $pom = '<project xmlns="http://maven.apache.org/POM/4.0.0"><groupId>org.gurux</groupId><artifactId>fixture</artifactId><version>2.0.1' + $developmentSuffix + '</version>' + $properties + '<scm><tag>' + $scm + '</tag></scm></project>'
        [IO.File]::WriteAllText((Join-Path $seed 'development/pom.xml'),$pom,$utf8)
        $decoyPom = '<project><version>9.9.9</version></project>'
        [IO.File]::WriteAllText((Join-Path $seed 'pom.xml'),$decoyPom,$utf8)
        [IO.File]::WriteAllText((Join-Path $seed 'example/pom.xml'),$decoyPom,$utf8)
        [IO.File]::WriteAllText((Join-Path $seed 'source.txt'),'original source',$utf8)
        Invoke-TestGit $seed @('add','.') | Out-Null
        Invoke-TestGit $seed @('commit','-m','Original source') | Out-Null
        Invoke-TestGit $seed @('push','origin',"HEAD:refs/heads/$branch") | Out-Null
        $first = Invoke-TestGit $seed @('rev-parse','HEAD')
        $second = New-TestPush 'newer-code'
        $state = @{ Published = [Collections.Generic.HashSet[string]]::new(); Status = 0; RaceAction = $null }
        $retryDelays = [Collections.Generic.List[int]]::new()
        $responses = [Collections.Generic.Queue[object]]::new()
        $probe = {
            param($Uri)
            if ($responses.Count) {
                return $responses.Dequeue()
            }
            if ($state.Status) {
                return $state.Status
            }
            if ($state.RaceAction) {
                $action = $state.RaceAction
                $state.RaceAction = $null
                & $action
            }
            foreach ($value in $state.Published) {
                if ($Uri.EndsWith("-$value.pom")) {
                    return 200
                }
            }
            return 404
        }.GetNewClosure()
        $responses.Enqueue([pscustomobject]@{ StatusCode = 429; Headers = @{ 'Retry-After' = @('17') } })
        $responses.Enqueue([pscustomobject]@{ StatusCode = 429; Headers = @{ 'Retry-After' = 'invalid' } })
        $one = Invoke-TestRelease $first 'first-job'
        if (($retryDelays -join ',') -ne '17,30') {
            throw "Unexpected Central retry delays: $retryDelays"
        }
        $retryDelays.Clear()
        if ($one.Version -cne '2.0.1' -or $one.Published) {
            throw 'Unexpected first release.'
        }
        $development = [xml](Invoke-TestGit $remote @('show',"${branch}:development/pom.xml"))
        $developmentTag = [string] $development.project.scm.tag
        if ($branch -eq 'main') {
            $developmentTag = [string] $development.project.properties.'scm.tag'
        }
        if ([string] $development.project.version -cne $one.Version -or $developmentTag -cne $one.Tag) {
            throw 'The branch POM must record the release version and tag.'
        }
        $releasedFiles = Invoke-TestGit $remote @('ls-tree','--name-only',$one.Commit)
        if (($releasedFiles -split '\r?\n') -contains 'newer-code.txt' -or
                (Invoke-TestGit $remote @('show',"${branch}:newer-code.txt")) -cne 'newer-code') {
            throw 'The release included later code or the branch lost it.'
        }
        foreach ($unrelatedPom in @('pom.xml','example/pom.xml')) {
            if ((Invoke-TestGit $remote @('show', "${branch}:$unrelatedPom")) -cne $decoyPom -or
                    (Invoke-TestGit $remote @('show', "$($one.Commit):$unrelatedPom")) -cne $decoyPom) {
                throw 'Publication changed an unrelated root or example POM.'
            }
        }
        $checks++
        $state.Published.Add('2.0.1') | Out-Null
        $head = Invoke-TestGit $remote @('rev-parse',$branch)
        $again = Invoke-TestRelease $first 'rerun-job'
        if ($again.Commit -cne $one.Commit -or -not $again.Published -or
                (Invoke-TestGit $remote @('rev-parse',$branch)) -cne $head) {
            throw 'A successful rerun created another release or lost its publication status.'
        }
        $checks++
        Set-TestHook "#!/bin/sh`nif [ ! -f rejected-once-marker ]; then`n  touch rejected-once-marker`n  exit 1`nfi`nexit 0"
        $two = Invoke-TestRelease $second 'retry-job'
        if ($two.Version -cne '2.0.2' -or -not (Test-Path -LiteralPath (Join-Path $remote 'rejected-once-marker'))) {
            throw 'A rejected atomic push advanced the counter or retry failed.'
        }
        $checks++
        $third = New-TestPush 'third-code'
        Invoke-TestGit $seed @('tag','-a','v2.0.10','-m','Earlier reserved version') | Out-Null
        Invoke-TestGit $seed @('push','origin','refs/tags/v2.0.10') | Out-Null
        $state.Published.Add('2.0.11') | Out-Null
        $three = Invoke-TestRelease $third 'tag-floor-job'
        if ((Invoke-TestGit $remote @('rev-parse',$branch)) -cne $three.Commit) {
            throw 'The branch and tag must point to the same release commit.'
        }
        $retry = Invoke-TestRelease $third 'direct-rerun'
        if ($retry.Commit -cne $three.Commit -or $retry.Published) {
            throw 'An unpublished release must reuse the tagged branch commit.'
        }
        if ($three.Version -cne '2.0.12') {
            throw 'Tags or published Central versions were not respected.'
        }
        $checks++
        $raceSource = New-TestPush 'race-source'
        $state.RaceAction = {
            & git -C $seed pull --ff-only origin $branch 2>&1 | Out-Null
            if ($LASTEXITCODE -ne 0) {
                throw 'Race fixture pull failed.'
            }
            [IO.File]::WriteAllText((Join-Path $seed 'racing-code.txt'),'racing-code',[Text.UTF8Encoding]::new($false))
            & git -C $seed add -- racing-code.txt
            & git -C $seed commit -m 'Concurrent user push' 2>&1 | Out-Null
            & git -C $seed push origin "HEAD:refs/heads/$branch" 2>&1 | Out-Null
            if ($LASTEXITCODE -ne 0) {
                throw 'Race fixture push failed.'
            }
        }.GetNewClosure()
        $raced = Invoke-TestRelease $raceSource 'racing-job'
        if ($raced.Version -cne '2.0.13' -or
                (Invoke-TestGit $remote @('show',"${branch}:racing-code.txt")) -cne 'racing-code') {
            throw 'A concurrent push was lost or incorrectly advanced the counter.'
        }
        $checks++
        $buildSource = New-TestPush 'build-success-code'
        $fakeSuccess = Join-Path $fixture 'successful-maven.ps1'
        $successBody = @'
if ($args -notcontains '-f' -or $args -notcontains 'development/pom.xml' -or
        $args -notcontains '-Preleases' -or $args -notcontains 'verify' -or
        $args -notcontains '-Dmaven.test.skip=true' -or $args -contains 'deploy') {
    throw 'The release build must verify the library POM without deploying.'
}
$builtPom = [xml][IO.File]::ReadAllText((Join-Path (Get-Location).Path 'development/pom.xml'))
if ([string] $builtPom.project.version -notmatch '^[0-9]+[.][0-9]+[.][0-9]+$') {
    throw 'The build must use the prepared release version.'
}
[IO.File]::WriteAllText($env:GURUX_TEST_BUILD_MARKER, [string] $builtPom.project.version)
if ($IsWindows) { & $env:COMSPEC /d /c 'exit 0' } else { & sh -c 'exit 0' }
'@
        [IO.File]::WriteAllText($fakeSuccess,$successBody,$utf8)
        $oldAlias = Get-Alias -Name mvn -Scope Global -ErrorAction SilentlyContinue
        $oldMarker = $env:GURUX_TEST_BUILD_MARKER
        $env:GURUX_TEST_BUILD_MARKER = Join-Path $fixture 'built-version.txt'
        try {
            Set-Alias -Name mvn -Value $fakeSuccess -Scope Global
            $built = Invoke-TestRelease $buildSource 'build-success-job' -Build
            if ([IO.File]::ReadAllText($env:GURUX_TEST_BUILD_MARKER) -cne $built.Version) {
                throw 'Maven did not build the recorded release version.'
            }
            $fixtureId = [guid]::NewGuid().ToString()
            $fixtureDeployment = @{ deploymentId = $fixtureId; deploymentState = 'PUBLISHING'
                deploymentName = "$env:GITHUB_REPOSITORY-$($built.Tag)" }
            $resume = @{ ResumeTag = $built.Tag; DeploymentId = $fixtureId }
            $tipSha = Invoke-TestGit $remote @('rev-parse',$branch)
            Invoke-TestRelease $buildSource 'unknown-upload' -Build -ExpectFailure
            Invoke-TestRelease $tipSha 'in-progress' -Build -Recovery $resume -ExpectFailure
            $fixtureDeployment.deploymentState = 'PUBLISHED'
            $done = Invoke-TestRelease $tipSha 'portal-published' -Build -Recovery $resume
            if (!$done.Published -or $done.Commit -cne $built.Commit) {
                throw 'An already published deployment would be uploaded twice.'
            }
            $fixtureDeployment.deploymentState = 'FAILED'
            $failedUpload = Invoke-TestRelease $tipSha 'retry-failed' -Build -Recovery $resume
            if ($failedUpload.Published -or $failedUpload.Commit -cne $built.Commit) {
                throw 'Failed deployment did not reuse the original release.'
            }
            $fixtureDeployment.deploymentName = 'unrelated'
            Invoke-TestRelease $tipSha 'wrong-deployment' -Build -Recovery $resume -ExpectFailure
            $notSent = Invoke-TestRelease $tipSha 'not-sent' -Build -Recovery @{ResumeTag=$built.Tag; NoUpload=$true}
            if ($notSent.Published -or $notSent.Commit -cne $built.Commit -or
                    (Invoke-TestGit $remote @('rev-parse',$branch)) -cne $tipSha) {
                throw 'Recovery unexpectedly changed the release.'
            }
            $checks += 6
        } finally {
            $env:GURUX_TEST_BUILD_MARKER = $oldMarker
            if ($oldAlias) {
                Set-Alias -Name mvn -Value $oldAlias.Definition -Scope Global
            } else {
                Remove-Alias -Name mvn -Scope Global
            }
        }
        $checks++
        $fourth = New-TestPush 'fourth-code'
        $head = Invoke-TestGit $remote @('rev-parse',$branch)
        $tags = Invoke-TestGit $remote @('tag','--list')
        $state.Status = 429
        Invoke-TestRelease $fourth 'rate-limited-job' -ExpectFailure
        if (($retryDelays -join ',') -ne '10,30,60,120') {
            throw "Unexpected retry limit or delays: $retryDelays"
        }
        $retryDelays.Clear()
        $checks++
        $state.Status = 503
        Invoke-TestRelease $fourth 'unavailable-job' -ExpectFailure
        if ((Invoke-TestGit $remote @('rev-parse',$branch)) -cne $head -or
                (Invoke-TestGit $remote @('tag','--list')) -cne $tags) {
            throw 'A Central error changed remote refs.'
        }
        $state.Status = 0
        $checks++
        $fakeMaven = Join-Path $fixture 'fake-maven.ps1'
                $fakeBody = @('Write-Output ''Simulated signing failure''', 'if ($IsWindows) { & $env:COMSPEC /d /c ''exit 1'' } else { & sh -c ''exit 1'' }') -join "`n"
        [IO.File]::WriteAllText($fakeMaven,$fakeBody + "`n",$utf8)
        $oldAlias = Get-Alias -Name mvn -Scope Global -ErrorAction SilentlyContinue
        try {
            Set-Alias -Name mvn -Value $fakeMaven -Scope Global
            Invoke-TestRelease $fourth 'build-failed-job' -ExpectFailure -Build
        } finally {
            if ($oldAlias) {
                Set-Alias -Name mvn -Value $oldAlias.Definition -Scope Global
            } else {
                Remove-Alias -Name mvn -Scope Global
            }
        }
        if ((Invoke-TestGit $remote @('rev-parse',$branch)) -cne $head -or
                (Invoke-TestGit $remote @('tag','--list')) -cne $tags) {
            throw 'A build failure pushed a release reservation.'
        }
        $checks++
        Set-TestHook "#!/bin/sh`nexit 1"
        Invoke-TestRelease $fourth 'denied-job' -ExpectFailure
        if ((Invoke-TestGit $remote @('rev-parse',$branch)) -cne $head -or
                (Invoke-TestGit $remote @('tag','--list')) -cne $tags) {
            throw 'A denied atomic push partially changed refs.'
        }
        $checks++
        Remove-Item -LiteralPath (Join-Path $remote 'hooks/pre-receive')
        Invoke-TestGit $remote @('update-ref','refs/tags/v2.0.1',$third) | Out-Null
        Invoke-TestRelease $first 'damaged-tag-job' -ExpectFailure
        $checks++
    }
    Write-Output "Passed $checks atomic release integration scenarios across master and main."
} finally {
    $resolved = [IO.Path]::GetFullPath($testRoot)
    $parent = [IO.Path]::GetFullPath([IO.Path]::GetTempPath()).TrimEnd([IO.Path]::DirectorySeparatorChar) + [IO.Path]::DirectorySeparatorChar
    if (-not $resolved.StartsWith($parent,[StringComparison]::OrdinalIgnoreCase) -or
            [IO.Path]::GetFileName($resolved) -notlike 'gurux-release-tests-*') {
        throw 'Refusing cleanup outside the owned release-test directory.'
    }
    if (Test-Path -LiteralPath $resolved) {
        Remove-Item -LiteralPath $resolved -Recurse -Force
    }
}
