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
Runs dependency-free regression tests for the POM version increment script.
.DESCRIPTION
Uses temporary POM files only. Does not change the workspace POM or contact Git.
#>
[CmdletBinding()]
param()
$ErrorActionPreference = 'Stop'
$scriptPath = Join-Path $PSScriptRoot 'bump-pom-version.ps1'
$testRoot = Join-Path ([IO.Path]::GetTempPath()) ('gurux-version-tests-' + [guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory -Path $testRoot | Out-Null
$utf8 = [Text.UTF8Encoding]::new($false)
$passed = 0

function Assert-Equal {
    <# Compares expected and actual scalar values and reports a named test failure. #>
    param($Expected, $Actual, [string] $Name)
    if ($Expected -cne $Actual) {
        throw "${Name}: expected [$Expected], got [$Actual]"
    }
}

try {
    foreach ($case in @(
        @('2.0.1-SNAPSHOT', '2.0.2-SNAPSHOT'),
        @('2.0.9-SNAPSHOT', '2.0.10-SNAPSHOT'),
        @('2.0.99-SNAPSHOT', '2.0.100-SNAPSHOT'),
        @('2.0.1', '2.0.2'),
        @('2.0.2147483647-SNAPSHOT', '2.0.2147483648-SNAPSHOT')
    )) {
        $path = Join-Path $testRoot 'pom.xml'
        $text = '<project xmlns="http://maven.apache.org/POM/4.0.0"><parent><version>8.0.0</version></parent><!-- <version>9.9.9</version> --><version>' + $case[0] + '</version><dependencies><dependency><version>4.13.2</version></dependency></dependencies></project>'
        [IO.File]::WriteAllText($path, $text, $utf8)
        Assert-Equal $case[1] (& $scriptPath -PomPath $path) 'Returned version'
        Assert-Equal ($text.Replace('<version>' + $case[0] + '</version>', '<version>' + $case[1] + '</version>')) ([IO.File]::ReadAllText($path)) 'Only root version changed'
        $passed++
    }
    foreach ($bom in @($false, $true)) {
        foreach ($newline in @("`n", "`r`n")) {
            $path = Join-Path $testRoot 'pom.xml'
            $text = '<?xml version="1.0" encoding="UTF-8"?>' + $newline + '<project>' + $newline + '  <!-- <version>2.0.1-SNAPSHOT</version> -->' + $newline + '  <version> 2.0.1-SNAPSHOT </version>' + $newline + '</project>' + $newline
            [IO.File]::WriteAllText($path, $text, [Text.UTF8Encoding]::new($bom))
            $before = [Convert]::ToBase64String([IO.File]::ReadAllBytes($path))
            Assert-Equal '2.0.2-SNAPSHOT' (& $scriptPath -PomPath $path -DryRun) 'Dry run result'
            Assert-Equal $before ([Convert]::ToBase64String([IO.File]::ReadAllBytes($path))) 'Dry run preserves bytes'
            Assert-Equal '2.0.2-SNAPSHOT' (& $scriptPath -PomPath $path) 'BOM/newline result'
            $expected = $text.Replace('> 2.0.1-SNAPSHOT <', '> 2.0.2-SNAPSHOT <')
            $encoding = [Text.UTF8Encoding]::new($bom)
            $expectedBytes = $encoding.GetPreamble() + $encoding.GetBytes($expected)
            Assert-Equal ([Convert]::ToBase64String($expectedBytes)) ([Convert]::ToBase64String([IO.File]::ReadAllBytes($path))) 'BOM/newlines/comments preserved'
            $passed++
        }
    }
    $path = Join-Path $testRoot 'pom.xml'
    $text = '<m:project xmlns:m="http://maven.apache.org/POM/4.0.0"><m:version>2.0.1-SNAPSHOT</m:version></m:project>'
    [IO.File]::WriteAllText($path, $text, $utf8)
    Assert-Equal '2.0.2-SNAPSHOT' (& $scriptPath -PomPath $path) 'Prefixed XML namespace'
    $passed++

    foreach ($text in @(
        '<project><version>${revision}</version></project>',
        '<project><version>2.0</version></project>',
        '<project><version>2.0.1-RC1</version></project>',
        '<project><parent><version>2.0.1</version></parent></project>',
        '<project><version>2.0.1</version><version>2.0.2</version></project>',
        '<project><version>2.0.1</project>',
        '<other><version>2.0.1</version></other>',
        '<!DOCTYPE project [<!ENTITY value "2.0.1">]><project><version>&value;</version></project>'
    )) {
        [IO.File]::WriteAllText($path, $text, $utf8)
        $failed = $false
        try {
            & $scriptPath -PomPath $path | Out-Null
        } catch {
            $failed = $true
        }
        Assert-Equal $true $failed 'Unsupported input rejected'
        Assert-Equal $text ([IO.File]::ReadAllText($path)) 'Rejected input unchanged'
        $passed++
    }
    foreach ($case in @(
        @('2.0.1-SNAPSHOT', '2.0.1'),
        @('2.0.9-SNAPSHOT', '2.0.9'),
        @('2.0.1', '2.0.2')
    )) {
        $text = '<project><version>' + $case[0] + '</version></project>'
        [IO.File]::WriteAllText($path, $text, $utf8)
        Assert-Equal $case[0] (& $scriptPath -PomPath $path -ReadCurrent) 'Current version'
        Assert-Equal $case[1] (& $scriptPath -PomPath $path -Release -DryRun) 'Release preview'
        Assert-Equal $text ([IO.File]::ReadAllText($path)) 'Release preview unchanged'
        Assert-Equal $case[1] (& $scriptPath -PomPath $path -Release) 'Release version'
        $passed++
    }
    $text = '<project><version>2.0.1-SNAPSHOT</version><dependency><version>4.13.2</version></dependency></project>'
    [IO.File]::WriteAllText($path, $text, $utf8)
    Assert-Equal '2.0.8' (& $scriptPath -PomPath $path -SetVersion '2.0.8') 'Set reserved release on older source'
    Assert-Equal '2.0.8' (& $scriptPath -PomPath $path -ReadCurrent) 'Read reserved release'
    Assert-Equal ($text.Replace('2.0.1-SNAPSHOT', '2.0.8')) ([IO.File]::ReadAllText($path)) 'Dependencies unchanged when setting release'
    $passed++
    $before = [IO.File]::ReadAllText($path)
    $failed = $false
    try {
        & $scriptPath -PomPath $path -SetVersion '2.0.2-RC1' | Out-Null
    } catch {
        $failed = $true
    }
    Assert-Equal $true $failed 'Invalid explicit release rejected'
    Assert-Equal $before ([IO.File]::ReadAllText($path)) 'Invalid explicit release unchanged'
    $passed++
    foreach ($case in @(
        @('2.0.1-SNAPSHOT', @('2.0.1'), '2.0.2'),
        @('2.0.1-SNAPSHOT', @('2.0.5-SNAPSHOT'), '2.0.5'),
        @('2.0.1-SNAPSHOT', @('2.0.2','2.0.10'), '2.0.11'),
        @('2.1.0', @('2.0.99','3.0.0','2.1.9-rc1'), '2.1.1'),
        @('2.0.1', @('02.0.99','nonsense'), '2.0.2')
    )) {
        [IO.File]::WriteAllText($path, '<project><version>' + $case[0] + '</version></project>', $utf8)
        Assert-Equal $case[2] (& $scriptPath -PomPath $path -Release -ExistingVersions $case[1] -DryRun) 'Tag-aware version selection'
        $passed++
    }
    foreach ($propertyTag in @($false, $true)) {
        $properties = ''
        $tag = 'HEAD'
        if ($propertyTag) {
            $properties = '<properties><scm.tag>HEAD</scm.tag></properties>'
            $tag = '${scm.tag}'
        }
        $text = '<project xmlns="http://maven.apache.org/POM/4.0.0"><version>2.0.1-SNAPSHOT</version>' + $properties + '<scm><tag>' + $tag + '</tag></scm></project>'
        [IO.File]::WriteAllText($path,$text,$utf8)
        Assert-Equal '2.0.2' (& $scriptPath -PomPath $path -SetVersion '2.0.2' -ScmTag 'v2.0.2' -DryRun) 'SCM dry-run result'
        Assert-Equal $text ([IO.File]::ReadAllText($path)) 'SCM dry-run unchanged'
        Assert-Equal '2.0.2' (& $scriptPath -PomPath $path -SetVersion '2.0.2' -ScmTag 'v2.0.2') 'SCM result'
        $expected = $text.Replace('2.0.1-SNAPSHOT','2.0.2').Replace('HEAD','v2.0.2')
        Assert-Equal $expected ([IO.File]::ReadAllText($path)) 'SCM literal/property preserved'
        Assert-Equal '2.0.2-SNAPSHOT' (& $scriptPath -PomPath $path -SetVersion '2.0.2-SNAPSHOT' -ScmTag HEAD) 'Development version result'
        Assert-Equal ($text.Replace('2.0.1-SNAPSHOT','2.0.2-SNAPSHOT')) ([IO.File]::ReadAllText($path)) 'Development SCM HEAD restored'
        $passed++
    }
    [IO.File]::WriteAllText($path,'<project><version>01.0.1</version></project>',$utf8)
    $failed = $false
    try {
        & $scriptPath -PomPath $path -Release | Out-Null
    } catch {
        $failed = $true
    }
    Assert-Equal $true $failed 'Ambiguous leading-zero version rejected'
    $passed++
    $libraryPom = (Resolve-Path -LiteralPath (Join-Path $PSScriptRoot '../../development/pom.xml')).ProviderPath
    $before = [Convert]::ToBase64String([IO.File]::ReadAllBytes($libraryPom))
    $explicit = & $scriptPath -PomPath $libraryPom -Release -DryRun
    Assert-Equal $explicit (& $scriptPath -Release -DryRun) 'Default library POM path'
    Assert-Equal $before ([Convert]::ToBase64String([IO.File]::ReadAllBytes($libraryPom))) 'Library dry run preserves bytes'
    $passed++
    Write-Output "Passed $passed version increment tests."
} finally {
    $resolvedRoot = [IO.Path]::GetFullPath($testRoot)
    $tempRoot = [IO.Path]::GetFullPath([IO.Path]::GetTempPath())
    if (-not $resolvedRoot.StartsWith($tempRoot, [StringComparison]::OrdinalIgnoreCase) -or
            [IO.Path]::GetFileName($resolvedRoot) -notlike 'gurux-version-tests-*') {
        throw 'Refusing to remove a directory outside the test temporary root.'
    }
    Remove-Item -LiteralPath $resolvedRoot -Recurse -Force
}
