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
Increments the patch number of the project's explicit Maven version.
.DESCRIPTION
Updates only the direct project/version value, preserving UTF-8 encoding, BOM,
whitespace and line endings. Supports numeric major.minor.patch with an optional
-SNAPSHOT suffix. Inherited, property-based and other version forms are rejected.
No Git commands, tags, publishing or Maven release goals are executed.
.PARAMETER PomPath
POM to update; defaults to development/pom.xml relative to this script.
.PARAMETER Release
Releases the current snapshot number or increments a numeric version.
.PARAMETER ExistingVersions
Numeric versions are reserved. Snapshots specify the earliest eligible release.
.PARAMETER ScmTag
Updates scm/tag, or its referenced property, along with the project version.
.PARAMETER SetVersion
Sets an explicit validated version instead of incrementing it.
.PARAMETER ReadCurrent
Reads the explicit project version without changing the file.
.PARAMETER DryRun
Prints the next version without writing the POM.
.OUTPUTS
The new project version as a single string.
.EXAMPLE
pwsh -File .github/scripts/bump-pom-version.ps1 -DryRun
#>
[CmdletBinding(DefaultParameterSetName = 'Increment')]
param(
    [string] $PomPath = (Join-Path $PSScriptRoot '../../development/pom.xml'),
    [Parameter(ParameterSetName = 'Increment')]
    [switch] $Release,
    [Parameter(ParameterSetName = 'Increment')]
    [string[]] $ExistingVersions = @(),
    [Parameter(ParameterSetName = 'Increment')]
    [Parameter(ParameterSetName = 'Set')]
    [ValidatePattern('^(HEAD|v[0-9]+\.[0-9]+\.[0-9]+)$')]
    [string] $ScmTag,
    [Parameter(Mandatory, ParameterSetName = 'Set')]
    [ValidatePattern('^\d+\.\d+\.\d+(?:-SNAPSHOT)?$')]
    [string] $SetVersion,
    [Parameter(Mandatory, ParameterSetName = 'Read')]
    [switch] $ReadCurrent,
    [Parameter(ParameterSetName = 'Increment')]
    [Parameter(ParameterSetName = 'Set')]
    [switch] $DryRun
)

$ErrorActionPreference = 'Stop'
$resolvedPath = (Resolve-Path -LiteralPath $PomPath).ProviderPath
$bytes = [IO.File]::ReadAllBytes($resolvedPath)
$hasBom = $bytes.Length -ge 3 -and $bytes[0] -eq 239 -and $bytes[1] -eq 187 -and $bytes[2] -eq 191
$offset = 0
if ($hasBom) {
    $offset = 3
}
$text = [Text.UTF8Encoding]::new($false, $true).GetString($bytes, $offset, $bytes.Length - $offset)
$settings = [Xml.XmlReaderSettings]::new()
$settings.DtdProcessing = [Xml.DtdProcessing]::Prohibit
$settings.XmlResolver = $null
$reader = [Xml.XmlReader]::Create([IO.StringReader]::new($text), $settings)
$document = [Xml.XmlDocument]::new()
$document.XmlResolver = $null
try {
    $document.Load($reader)
} finally {
    $reader.Dispose()
}
$project = $document.DocumentElement
if ($project.LocalName -ne 'project' -or $project.NamespaceURI -notin @('', 'http://maven.apache.org/POM/4.0.0')) {
    throw 'Expected a Maven project document.'
}
$versions = @($project.ChildNodes | Where-Object {
    $_.NodeType -eq [Xml.XmlNodeType]::Element -and $_.LocalName -eq 'version' -and $_.NamespaceURI -eq $project.NamespaceURI
})
if ($versions.Count -ne 1 -or @($versions[0].ChildNodes | Where-Object { $_.NodeType -eq [Xml.XmlNodeType]::Element }).Count -ne 0) {
    throw 'Expected exactly one explicit project/version value.'
}
$oldVersion = $versions[0].InnerText.Trim()
if ($ReadCurrent) {
    Write-Output $oldVersion
    return
}
if ($PSCmdlet.ParameterSetName -eq 'Set') {
    $newVersion = $SetVersion
} else {
    $match = [regex]::Match($oldVersion, '^(?<major>0|[1-9][0-9]*)\.(?<minor>0|[1-9][0-9]*)\.(?<patch>0|[1-9][0-9]*)(?<suffix>-SNAPSHOT)?$')
    if (-not $match.Success) {
        throw "Unsupported project version: $oldVersion"
    }
    $patch = [Numerics.BigInteger]::Parse($match.Groups['patch'].Value, [Globalization.CultureInfo]::InvariantCulture)
    if (-not $Release -or -not $match.Groups['suffix'].Success) {
        $patch = $patch + 1
    }
    foreach ($existing in $ExistingVersions) {
        $candidate = [regex]::Match($existing, '^(?<major>0|[1-9][0-9]*)\.(?<minor>0|[1-9][0-9]*)\.(?<patch>0|[1-9][0-9]*)(?<suffix>-SNAPSHOT)?$')
        if ($candidate.Success -and $candidate.Groups['major'].Value -eq $match.Groups['major'].Value -and
                $candidate.Groups['minor'].Value -eq $match.Groups['minor'].Value) {
            $value = [Numerics.BigInteger]::Parse($candidate.Groups['patch'].Value, [Globalization.CultureInfo]::InvariantCulture)
            if (-not $candidate.Groups['suffix'].Success) {
                $value = $value + 1
            }
            if ($value -gt $patch) {
                $patch = $value
            }
        }
    }
    $suffix = $match.Groups['suffix'].Value
    if ($Release) {
        $suffix = ''
    }
    $newVersion = '{0}.{1}.{2}{3}' -f $match.Groups['major'].Value, $match.Groups['minor'].Value,
        $patch.ToString([Globalization.CultureInfo]::InvariantCulture), $suffix
}
# Locate the actual root version element rather than matching comments or dependencies.
$reader = [Xml.XmlReader]::Create([IO.StringReader]::new($text), $settings)
$elementOffset = -1
try {
    while ($reader.Read()) {
        if ($reader.NodeType -eq [Xml.XmlNodeType]::Element -and $reader.Depth -eq 1 -and
                $reader.LocalName -eq 'version' -and $reader.NamespaceURI -eq $project.NamespaceURI) {
            $lines = @(0) + @([regex]::Matches($text, "`n") | ForEach-Object { $_.Index + 1 })
            $elementOffset = $lines[$reader.LineNumber - 1] + $reader.LinePosition - 2
            break
        }
    }
} finally {
    $reader.Dispose()
}
if ($elementOffset -lt 0) {
    throw 'Unable to locate the project version in the original XML.'
}
$pattern = '^(<[^>]+>)(\s*)(?<version>' + [regex]::Escape($oldVersion) + ')(\s*)(</[^>]+>)'
$value = [regex]::Match($text.Substring($elementOffset), $pattern)
if (-not $value.Success) {
    throw 'The project version must contain a plain text value.'
}
$start = $elementOffset + $value.Groups['version'].Index
$updated = $text.Substring(0, $start) + $newVersion + $text.Substring($start + $oldVersion.Length)
if ($ScmTag) {
    $namespace = $project.NamespaceURI
    $scm = @($project.ChildNodes | Where-Object { $_.LocalName -eq 'scm' -and $_.NamespaceURI -eq $namespace })
    $tag = @($scm.ChildNodes | Where-Object { $_.LocalName -eq 'tag' -and $_.NamespaceURI -eq $namespace })
    if ($scm.Count -ne 1 -or $tag.Count -ne 1) {
        throw 'Expected an explicit scm/tag element.'
    }
    $target = 'project/scm/tag'
    $property = [regex]::Match($tag[0].InnerText.Trim(), '^\$\{(?<name>[A-Za-z0-9_.-]+)\}$')
    if ($property.Success) {
        $properties = @($project.ChildNodes | Where-Object { $_.LocalName -eq 'properties' -and $_.NamespaceURI -eq $namespace })
        $values = @($properties.ChildNodes | Where-Object { $_.LocalName -eq $property.Groups['name'].Value -and $_.NamespaceURI -eq $namespace })
        if ($properties.Count -ne 1 -or $values.Count -ne 1) {
            throw 'The scm/tag property must be defined in this POM.'
        }
        $target = 'project/properties/' + $property.Groups['name'].Value
    }
    $scmReader = [Xml.XmlReader]::Create([IO.StringReader]::new($updated), $settings)
    $parts = [Collections.Generic.List[string]]::new()
    $scmOffset = -1
    try {
        while ($scmReader.Read()) {
            if ($scmReader.NodeType -eq [Xml.XmlNodeType]::Element) {
                while ($parts.Count -gt $scmReader.Depth) {
                    $parts.RemoveAt($parts.Count - 1)
                }
                $parts.Add($scmReader.LocalName)
                if (($parts -join '/') -eq $target -and $scmReader.NamespaceURI -eq $namespace) {
                    $lines = @(0) + @([regex]::Matches($updated, "`n") | ForEach-Object { $_.Index + 1 })
                    $scmOffset = $lines[$scmReader.LineNumber - 1] + $scmReader.LinePosition - 2
                    break
                }
            }
        }
    } finally {
        $scmReader.Dispose()
    }
    if ($scmOffset -lt 0) {
        throw 'Unable to locate the SCM tag in the original XML.'
    }
    $scmValue = [regex]::Match($updated.Substring($scmOffset), '^(?<open><[^>]+>)(?<leading>\s*)(?<value>[^<]*?)(?<trailing>\s*)(</[^>]+>)')
    if (-not $scmValue.Success) {
        throw 'The SCM tag must contain plain text.'
    }
    $scmStart = $scmOffset + $scmValue.Groups['value'].Index
    $updated = $updated.Substring(0, $scmStart) + $ScmTag + $updated.Substring($scmStart + $scmValue.Groups['value'].Length)
}
if (-not $DryRun) {
    [IO.File]::WriteAllText($resolvedPath, $updated, [Text.UTF8Encoding]::new($hasBom))
}
Write-Output $newVersion
