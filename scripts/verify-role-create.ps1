$ErrorActionPreference = 'Stop'

param(
    [string]$BaseUrl = 'http://localhost:8191/tms-api',
    [string]$Token = '',
    [string]$RoleName = '联调角色',
    [string]$RoleCode = '',
    [string]$DsType = 'SELF'
)

if ([string]::IsNullOrWhiteSpace($RoleCode)) {
    $RoleCode = 'AUTO_' + (Get-Date -Format 'yyyyMMddHHmmss')
}

function Get-ErrorBody {
    param([System.Management.Automation.ErrorRecord]$Err)
    try {
        if ($Err.Exception.Response -and $Err.Exception.Response.GetResponseStream()) {
            $reader = New-Object System.IO.StreamReader($Err.Exception.Response.GetResponseStream())
            $raw = $reader.ReadToEnd()
            $reader.Close()
            return $raw
        }
    } catch {
    }
    return $Err.Exception.Message
}

function Parse-ErrorMessage {
    param([string]$Raw)
    if ([string]::IsNullOrWhiteSpace($Raw)) {
        return ''
    }
    try {
        $obj = $Raw | ConvertFrom-Json
        if ($obj.errors -and $obj.errors.Count -gt 0) {
            $first = $obj.errors[0]
            if ($first.defaultMessage) { return [string]$first.defaultMessage }
            if ($first.message) { return [string]$first.message }
            return [string]$first
        }
        if ($obj.msg) { return [string]$obj.msg }
        if ($obj.message) { return [string]$obj.message }
        if ($obj.error) { return [string]$obj.error }
        return ($obj | ConvertTo-Json -Depth 10 -Compress)
    } catch {
        return $Raw
    }
}

function Invoke-Api {
    param(
        [string]$Method,
        [string]$Url,
        [object]$Body = $null,
        [hashtable]$Headers = @{}
    )

    try {
        if ($null -ne $Body) {
            $json = $Body | ConvertTo-Json -Depth 10
            $resp = Invoke-RestMethod -Method $Method -Uri $Url -Headers $Headers -ContentType 'application/json' -Body $json -TimeoutSec 15
        } else {
            $resp = Invoke-RestMethod -Method $Method -Uri $Url -Headers $Headers -TimeoutSec 15
        }
        return @{
            ok = $true
            response = $resp
            rawError = ''
            message = ''
        }
    } catch {
        $raw = Get-ErrorBody -Err $_
        return @{
            ok = $false
            response = $null
            rawError = $raw
            message = (Parse-ErrorMessage -Raw $raw)
        }
    }
}

$headers = @{
    'Accept' = 'application/json'
}
if (-not [string]::IsNullOrWhiteSpace($Token)) {
    $headers['Authorization'] = "Bearer $Token"
}

$healthUrl = "$BaseUrl/health"
$rolePageUrl = "$BaseUrl/authority/role/page?current=1&size=1"
$checkUrl = "$BaseUrl/authority/role/check/$RoleCode"
$createUrl = "$BaseUrl/authority/role"

$health = Invoke-Api -Method 'GET' -Url $healthUrl -Headers $headers
$rolePage = Invoke-Api -Method 'GET' -Url $rolePageUrl -Headers $headers
$check = Invoke-Api -Method 'GET' -Url $checkUrl -Headers $headers

$createPayload = @{
    name = $RoleName
    code = $RoleCode
    description = '接口联调自动创建'
    describe = '接口联调自动创建'
    dsType = $DsType
    status = '1'
}
$create = Invoke-Api -Method 'POST' -Url $createUrl -Headers $headers -Body $createPayload

$createCode = $null
$createMsg = ''
if ($create.ok -and $create.response) {
    try {
        $createCode = $create.response.code
        if ($create.response.message) {
            $createMsg = [string]$create.response.message
        } elseif ($create.response.msg) {
            $createMsg = [string]$create.response.msg
        }
    } catch {
    }
}

$final = [ordered]@{
    baseUrl = $BaseUrl
    roleCode = $RoleCode
    connectivity = [ordered]@{
        healthOk = $health.ok
        rolePageOk = $rolePage.ok
        healthError = $health.message
        rolePageError = $rolePage.message
    }
    roleCreate = [ordered]@{
        request = $createPayload
        httpOk = $create.ok
        businessCode = $createCode
        businessMessage = $createMsg
        parsedError = $create.message
        rawError = $create.rawError
        response = $create.response
    }
    roleCodeCheck = [ordered]@{
        ok = $check.ok
        parsedError = $check.message
        response = $check.response
    }
}

$final | ConvertTo-Json -Depth 20
