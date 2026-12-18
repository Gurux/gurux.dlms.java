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
Atomically reserves a Maven version and an annotated tag for an exact push SHA.
.DESCRIPTION
Run in an isolated CI checkout of SourceSha. The branch and annotated tag
advance atomically to the same release commit. If newer pushes have arrived,
merge the release into the newer tree while keeping the tagged build exact.
Reruns verify and reuse both current and legacy release records.
.PARAMETER Branch
Publication branch, for example master or main.
.PARAMETER SourceSha
Exact commit from the push event. The initial checkout must match this SHA.
.PARAMETER RepositoryPath
Isolated checkout to operate on; defaults to the current directory.
.PARAMETER PomPath
Repository-relative library POM, using forward slashes; defaults to development/pom.xml.
The path must stay inside the checkout. Examples are not part of the release.
.PARAMETER CentralProbe
Optional test seam returning a status code or a response with StatusCode and Headers. Production uses an HTTPS
HEAD request; only 200 and 404 are accepted. No publishing is performed here.
.PARAMETER ResumeTag
Resume an existing, recorded release without allocating a new version.
.PARAMETER DeploymentId
Central Portal deployment UUID to check before resuming the recorded release.
.PARAMETER NoUpload
The operator verified that the recorded release has no upload in Central Portal.
.PARAMETER Build
Builds and signs with Maven before pushing new refs, or when resuming an upload.
Tests are skipped; publishing is performed by a separate workflow step.
.PARAMETER TempRoot
Parent for the script's private temporary state directory.
.OUTPUTS
Version, Tag, Commit, Source and RepositoryPath for the verified release.
#>
[CmdletBinding()]
param(
    [Parameter(Mandatory)] [string] $Branch,
    [Parameter(Mandatory)] [ValidatePattern('^[0-9a-f]{40,64}$')] [string] $SourceSha,
    [string] $RepositoryPath = (Get-Location).Path,
    [ValidatePattern('^(?:[A-Za-z0-9_.-]+/)*pom\.xml$')]
    [string] $PomPath = 'development/pom.xml',
    [scriptblock] $CentralProbe,
    [ValidatePattern('^$|^v[0-9]+\.[0-9]+\.[0-9]+$')] [string] $ResumeTag,
    [string] $DeploymentId,
    [switch] $NoUpload,
    [switch] $Build,
    [string] $TempRoot = [IO.Path]::GetTempPath()
)
$ErrorActionPreference = 'Stop'
$repository = (Resolve-Path -LiteralPath $RepositoryPath).ProviderPath
if (($PomPath -split '/') -contains '..' -or ($PomPath -split '/') -contains '.') {
    throw 'The library POM must be a repository-relative path without traversal.'
}
$versionScript = Join-Path $PSScriptRoot 'bump-pom-version.ps1'
$state = Join-Path ([IO.Path]::GetFullPath($TempRoot)) ('gurux-release-' + [guid]::NewGuid().ToString('N'))
$counter = Join-Path $state 'counter'
$worktreeAdded = $false
$prepared = $false
$ownedCheckout = $false
$createdTag = $null
$marker = "Maven-Release-For: $Branch@$SourceSha"

function Invoke-ReleaseGit {
    <# Executes Git without a shell, returning output and the native exit status. #>
    param([string[]] $Arguments, [string] $At = $repository, [switch] $AllowFailure)
    $PSNativeCommandUseErrorActionPreference = $false
    $output = & git -C $At @Arguments 2>&1
    $code = $LASTEXITCODE
    $text = ($output | Out-String).Trim().Replace("`r`n", "`n")
    if ($code -ne 0 -and -not $AllowFailure) {
        throw "Git $($Arguments[0]) failed: $text"
    }
    return [pscustomobject]@{ Code = $code; Text = $text }
}

function Get-ReleasePom {
    <# Reads explicit project coordinates, version and a literal or property SCM tag. #>
    param([string] $Path)
    $settings = [Xml.XmlReaderSettings]::new()
    $settings.DtdProcessing = [Xml.DtdProcessing]::Prohibit
    $settings.XmlResolver = $null
    $reader = [Xml.XmlReader]::Create($Path, $settings)
    $doc = [Xml.XmlDocument]::new()
    $doc.XmlResolver = $null
    try {
        $doc.Load($reader)
    } finally {
        $reader.Dispose()
    }
    $ns = [Xml.XmlNamespaceManager]::new($doc.NameTable)
    $prefix = ''
    if ($doc.DocumentElement.NamespaceURI) {
        $ns.AddNamespace('m', $doc.DocumentElement.NamespaceURI)
        $prefix = 'm:'
    }
    $root = '/' + $prefix + 'project/'
    $version = $doc.SelectSingleNode($root + $prefix + 'version', $ns)
    $group = $doc.SelectSingleNode($root + $prefix + 'groupId', $ns)
    $artifact = $doc.SelectSingleNode($root + $prefix + 'artifactId', $ns)
    $scm = $doc.SelectSingleNode($root + $prefix + 'scm/' + $prefix + 'tag', $ns)
    if (-not $version -or -not $group -or -not $artifact -or -not $scm) {
        throw 'Explicit project version, coordinates and scm/tag are required.'
    }
    $value = $version.InnerText.Trim()
    if ($value -notmatch '^(0|[1-9][0-9]*)\.(0|[1-9][0-9]*)\.(0|[1-9][0-9]*)(-SNAPSHOT)?$') {
        throw 'A numeric Maven version with optional -SNAPSHOT is required.'
    }
    $scmTag = $scm.InnerText.Trim()
    if ($scmTag -match '^\$\{(?<name>[A-Za-z0-9_.-]+)\}$') {
        $property = $doc.SelectSingleNode($root + $prefix + 'properties/' + $prefix + $Matches['name'], $ns)
        if (-not $property) {
            throw 'The scm/tag property must be defined in this POM.'
        }
        $scmTag = $property.InnerText.Trim()
    }
    $groupId = $group.InnerText.Trim()
    $artifactId = $artifact.InnerText.Trim()
    if ($groupId -notmatch '^[A-Za-z0-9_.-]+$' -or $artifactId -notmatch '^[A-Za-z0-9_.-]+$') {
        throw 'Unsupported Maven coordinates.'
    }
    return [pscustomobject]@{ Version = $value;
        Group = $groupId; Artifact = $artifactId;
        ScmTag = $scmTag; Line = (($value -split '\.')[0..1] -join '.') }
}

function Get-CentralReleaseStatus {
    <# Probes Central, never treating a network error as an absent version. #>
    param($Pom, [string] $Version)
    $path = "$($Pom.Group.Replace('.', '/'))/$($Pom.Artifact)/$Version/$($Pom.Artifact)-$Version.pom"
    $uri = "https://repo.maven.apache.org/maven2/$path"
    $delays = @(10, 30, 60, 120)
    for ($attempt = 0; ; $attempt++) {
        if ($CentralProbe) {
            $response = & $CentralProbe $uri
        } else {
            $response = Invoke-WebRequest -Method Head -Uri $uri -SkipHttpErrorCheck -TimeoutSec 30
        }
        $status = if ($response -is [int]) { $response } else { [int] $response.StatusCode }
        if ($status -in @(200, 404)) {
            return $status
        }
        if ($status -ne 429 -or $attempt -ge $delays.Count) {
            throw "Unable to check Maven Central (HTTP $status) after $($attempt + 1) attempt(s)."
        }

        $seconds = $delays[$attempt]
        if ($response.Headers) {
            $header = [string] (@($response.Headers['Retry-After'])[0])
            $retry = $null
            if ([Net.Http.Headers.RetryConditionHeaderValue]::TryParse($header, [ref] $retry)) {
                $wait = if ($null -ne $retry.Delta) { $retry.Delta } else { $retry.Date - [DateTimeOffset]::UtcNow }
                # Never retry sooner than Central requests or wait indefinitely on a CI runner.
                if ($wait.TotalSeconds -gt 300) {
                    throw "Maven Central HTTP 429: Retry-After exceeds 300 seconds. Rerun after $header."
                }
                $seconds = [Math]::Max([double] $seconds, [Math]::Ceiling($wait.TotalSeconds))
            }
        }
        Write-Warning "Maven Central HTTP 429. Retrying in $seconds seconds (retry $($attempt + 1)/$($delays.Count))."
        Start-Sleep -Seconds $seconds
    }
}

function Test-CentralDeployment {
    <# Only a failed deployment permits another upload. A missing public POM is inconclusive. #>
    param([string] $Tag)
    if ($NoUpload) {
        return $false
    }
    if (!$DeploymentId) {
        throw "Release $Tag already exists. Run the workflow manually with this tag and its Central deployment ID, or confirm that no upload exists."
    }
    $id = [guid]::ParseExact($DeploymentId, 'D')
    $pair = "$($env:MAVEN_CENTRAL_USERNAME):$($env:MAVEN_CENTRAL_PASSWORD)"
    $token = [Convert]::ToBase64String([Text.Encoding]::UTF8.GetBytes($pair))
    $deployment = Invoke-RestMethod -Method Post -TimeoutSec 30 -MaximumRedirection 0 `
        -Uri "https://central.sonatype.com/api/v1/publisher/status?id=$id" `
        -Headers @{ Authorization = "Bearer $token" }
    if ($deployment.deploymentId -ne $id.ToString() -or
            $deployment.deploymentName -cne "$env:GITHUB_REPOSITORY-$Tag") {
        throw "Central deployment $id does not match $Tag."
    }
    switch ($deployment.deploymentState) {
        'PUBLISHED' { return $true }
        'FAILED' { return $false }
        default { throw "Central deployment $id is '$($deployment.deploymentState)'. No upload attempted. Check Central Portal before retrying." }
    }
}

function Invoke-ReleaseBuild {
    <# Builds and signs the exact release commit, without compiling or running tests or deploying. #>
    if (-not $Build) {
        return
    }
    Push-Location $repository
    try {
        $PSNativeCommandUseErrorActionPreference = $false
        & mvn -f $PomPath --batch-mode --no-transfer-progress -Preleases clean verify '-Dmaven.test.skip=true' '-Dgpg.signer=bc' '-Dgpg.bestPractices=true' 2>&1 | ForEach-Object { Write-Host $_ }
        if ($LASTEXITCODE -ne 0) {
            throw 'The release build or signing failed; no new refs were pushed.'
        }
        if ((Invoke-ReleaseGit -Arguments @('status','--porcelain','--untracked-files=no')).Text) {
            throw 'The build modified tracked source files.'
        }
    } finally {
        Pop-Location
    }
}
function Get-PreparedRelease {
    <# Verifies tag identity, original parent, POM-only changes and SCM metadata. #>
    param([string] $Commit, [string] $Version, $SourcePom)
    if ($Version -notmatch '^(0|[1-9][0-9]*)\.(0|[1-9][0-9]*)\.(0|[1-9][0-9]*)$') {
        throw 'The recorded release version must not be a SNAPSHOT.'
    }
    $tag = "v$Version"
    $type = (Invoke-ReleaseGit -Arguments @('cat-file','-t',"refs/tags/$tag")).Text
    $target = (Invoke-ReleaseGit -Arguments @('rev-parse',"refs/tags/$tag^{commit}")).Text
    if ($type -ne 'tag' -or $target -cne $Commit) {
        throw 'The annotated release tag does not match the recorded commit.'
    }
    $annotation = (Invoke-ReleaseGit -Arguments @('for-each-ref','--format=%(contents)',"refs/tags/$tag")).Text
    if (($annotation -split '\r?\n') -cnotcontains $marker) {
        throw 'The release tag does not identify this source push.'
    }
    $parents = (Invoke-ReleaseGit -Arguments @('rev-list','--parents','-n','1',$Commit)).Text -split ' '
    $changes = (Invoke-ReleaseGit -Arguments @('diff-tree','--no-commit-id','--name-only','-r',$SourceSha,$Commit)).Text
    if ($parents.Count -ne 2 -or $parents[1] -cne $SourceSha -or $changes -cne $PomPath) {
        throw 'The release commit must change only the POM of the original push.'
    }
    Invoke-ReleaseGit -Arguments @('checkout','--detach',$Commit) | Out-Null
    $pom = Get-ReleasePom (Join-Path $repository $PomPath)
    if ($pom.Version -cne $Version -or $pom.ScmTag -cne $tag -or
            $pom.Group -cne $SourcePom.Group -or $pom.Artifact -cne $SourcePom.Artifact) {
        throw 'The release POM does not match its tag, version or coordinates.'
    }
    return [pscustomobject]@{ Version = $Version; Tag = $tag; Commit = $Commit; Source = $SourceSha;
        Published = ((Get-CentralReleaseStatus $pom $Version) -eq 200);
        RepositoryPath = "$($pom.Group.Replace('.', '/'))/$($pom.Artifact)/$Version/$($pom.Artifact)-$Version.pom" }
}

try {
    Invoke-ReleaseGit -Arguments @('check-ref-format',"refs/heads/$Branch") | Out-Null
    if ((Invoke-ReleaseGit -Arguments @('rev-parse','HEAD')).Text -cne $SourceSha -or
            (Invoke-ReleaseGit -Arguments @('status','--porcelain','--untracked-files=no')).Text) {
        throw 'Start from a clean checkout of the exact source SHA.'
    }
    if (($DeploymentId -or $NoUpload) -and !$ResumeTag) {
        throw 'A deployment check or a no-upload confirmation requires a release tag.'
    }
    if ($DeploymentId -and $NoUpload) {
        throw 'Cannot skip the deployment check when an ID is supplied.'
    }
    $initialSha = $SourceSha
    $ownedCheckout = $true
    $sourcePom = Get-ReleasePom (Join-Path $repository $PomPath)
    Invoke-ReleaseGit -Arguments @('config','user.name','github-actions[bot]') | Out-Null
    Invoke-ReleaseGit -Arguments @('config','user.email','41898282+github-actions[bot]@users.noreply.github.com') | Out-Null
    New-Item -ItemType Directory -Path $state | Out-Null
    Invoke-ReleaseGit -Arguments @('fetch','--tags','origin',"refs/heads/$Branch") | Out-Null
    Invoke-ReleaseGit -Arguments @('worktree','add','--detach',$counter,'FETCH_HEAD') | Out-Null
    $worktreeAdded = $true
    if ($ResumeTag) {
        $SourceSha = (Invoke-ReleaseGit -Arguments @('rev-parse',"refs/tags/$ResumeTag^")).Text
        $marker = "Maven-Release-For: $Branch@$SourceSha"
    }
    for ($attempt = 1; $attempt -le 5; $attempt++) {
        Invoke-ReleaseGit -Arguments @('fetch','--tags','origin',"refs/heads/$Branch") | Out-Null
        $tip = (Invoke-ReleaseGit -Arguments @('rev-parse','FETCH_HEAD')).Text
        Invoke-ReleaseGit -Arguments @('checkout','--detach','--force',$tip) -At $counter | Out-Null
        $record = (Invoke-ReleaseGit -Arguments @('log',$tip,'--format=%H','--fixed-strings',"--grep=$marker",'-1')).Text
        if ($record) {
            $message = (Invoke-ReleaseGit -Arguments @('show','-s','--format=%B',$record)).Text
            $commit = [regex]::Match($message,'(?m)^Maven-Release-Commit: ([0-9a-f]{40,64})$')
            $version = [regex]::Match($message,'(?m)^Maven-Release-Version: ([0-9.]+)$')
            if (-not $version.Success) {
                throw 'Missing release version in the recorded commit.'
            }
            # Older workflows stored a separate release SHA on the branch.
            $releaseCommit = if ($commit.Success) { $commit.Groups[1].Value } else { $record }
            $result = Get-PreparedRelease $releaseCommit $version.Groups[1].Value $sourcePom
            if ($ResumeTag -and $result.Tag -cne $ResumeTag) {
                throw 'The requested release tag does not match the recorded version.'
            }
            if (!$result.Published -and $Build) {
                $result.Published = Test-CentralDeployment $result.Tag
            }
            if (-not $result.Published) {
                Invoke-ReleaseBuild
            }
            $prepared = $true
            return $result
        }
        if ($ResumeTag) {
            throw "No release record for $ResumeTag on $Branch. No new version was created."
        }
        $counterPom = Get-ReleasePom (Join-Path $counter $PomPath)
        if ($counterPom.Line -cne $sourcePom.Line -or $counterPom.Group -cne $sourcePom.Group -or
                $counterPom.Artifact -cne $sourcePom.Artifact) {
            throw 'The source and publication branch must have the same release line and coordinates.'
        }
        $tags = (Invoke-ReleaseGit -Arguments @('tag','--list','v*')).Text -split '\r?\n'
        $versions = @($sourcePom.Version) + @($tags | Where-Object { $_ -match '^v\d+\.\d+\.\d+$' } | ForEach-Object { $_.Substring(1) })
        $version = $null
        for ($candidate = 0; $candidate -lt 100; $candidate++) {
            $version = & $versionScript -PomPath (Join-Path $counter $PomPath) -Release -ExistingVersions $versions
            if ((Get-CentralReleaseStatus $sourcePom $version) -eq 404) {
                break
            }
            $version = $null
        }
        if (-not $version) {
            throw 'No unused release found within 100 patch increments.'
        }
        $tag = "v$version"
        $recordMessage = "$marker`nMaven-Release-Version: $version"
        & $versionScript -PomPath (Join-Path $repository $PomPath) -SetVersion $version -ScmTag $tag | Out-Null
        Invoke-ReleaseGit -Arguments @('add','--',$PomPath) | Out-Null
        Invoke-ReleaseGit -Arguments @('commit','-m',"chore(release): $version",'-m',$recordMessage,'--',$PomPath) | Out-Null
        $releaseCommit = (Invoke-ReleaseGit -Arguments @('rev-parse','HEAD')).Text
        Invoke-ReleaseGit -Arguments @('tag','-a',$tag,'-m',"Release $version",'-m',$marker) | Out-Null
        $createdTag = $tag
        $result = Get-PreparedRelease $releaseCommit $version $sourcePom
        if ($result.Published) {
            throw 'The version became published during preparation; retry this run.'
        }
        Invoke-ReleaseBuild
        $branchCommit = $releaseCommit
        if ($tip -cne $SourceSha) {
            # Never reintroduce a source removed by a branch rewrite.
            Invoke-ReleaseGit -Arguments @('merge-base','--is-ancestor',$SourceSha,$tip) | Out-Null
            & $versionScript -PomPath (Join-Path $counter $PomPath) -SetVersion $version -ScmTag $tag | Out-Null
            Invoke-ReleaseGit -Arguments @('add','--',$PomPath) -At $counter | Out-Null
            $tree = (Invoke-ReleaseGit -Arguments @('write-tree') -At $counter).Text
            $branchCommit = (Invoke-ReleaseGit -Arguments @('commit-tree',$tree,'-p',$tip,'-p',$releaseCommit,
                '-m',"Merge release $tag into $Branch")).Text
        }
        $push = Invoke-ReleaseGit -Arguments @('push','--atomic','origin',"${branchCommit}:refs/heads/$Branch","refs/tags/$tag") -AllowFailure
        if ($push.Code -eq 0) {
            $createdTag = $null
            $prepared = $true
            return $result
        }
        Write-Host "Atomic reservation attempt $attempt failed; retrying the latest branch."
        Invoke-ReleaseGit -Arguments @('tag','-d',$tag) | Out-Null
        $createdTag = $null
        Invoke-ReleaseGit -Arguments @('checkout','--detach',$SourceSha) | Out-Null
    }
    throw 'Unable to push the atomic release reservation. Check branch/tag rules and retry.'
} finally {
    if (-not $prepared -and $ownedCheckout) {
        if ($createdTag) {
            Invoke-ReleaseGit -Arguments @('tag','-d',$createdTag) -AllowFailure | Out-Null
        }
        Invoke-ReleaseGit -Arguments @('restore','--source=HEAD','--staged','--worktree','--',$PomPath) -AllowFailure | Out-Null
        Invoke-ReleaseGit -Arguments @('checkout','--detach',$initialSha) -AllowFailure | Out-Null
    }

    $resolvedState = [IO.Path]::GetFullPath($state)
    $resolvedTemp = [IO.Path]::GetFullPath($TempRoot).TrimEnd([IO.Path]::DirectorySeparatorChar) + [IO.Path]::DirectorySeparatorChar
    if (-not $resolvedState.StartsWith($resolvedTemp,[StringComparison]::OrdinalIgnoreCase) -or
            [IO.Path]::GetFileName($resolvedState) -notlike 'gurux-release-*') {
        throw 'Refusing cleanup outside the owned release temporary directory.'
    }
    if ($worktreeAdded) {
        $resolvedCounter = [IO.Path]::GetFullPath($counter)
        if ($resolvedCounter -cne (Join-Path $resolvedState 'counter')) {
            throw 'Refusing worktree cleanup outside the owned release state.'
        }
        Invoke-ReleaseGit -Arguments @('worktree','remove','--force',$resolvedCounter) -AllowFailure | Out-Null
    }
    if (Test-Path -LiteralPath $resolvedState) {
        Remove-Item -LiteralPath $resolvedState -Recurse -Force
    }
}
