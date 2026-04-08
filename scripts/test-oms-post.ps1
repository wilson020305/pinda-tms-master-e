$payload = @{ page = 1; size = 10 } | ConvertTo-Json

Write-Host '--- Testing direct OMS POST ---'
try {
    $resp = Invoke-RestMethod -Uri 'http://localhost:8187/oms-api/order/page' -Method Post -ContentType 'application/json' -Body $payload
    $resp | ConvertTo-Json -Depth 10
} catch {
    Write-Host 'Direct error:'
    Write-Host $_.Exception.Message
    if ($_.ErrorDetails) { Write-Host $_.ErrorDetails }
}

Write-Host '--- Testing via Gateway POST ---'
try {
    $resp2 = Invoke-RestMethod -Uri 'http://localhost:8760/api/gate/oms/order/page' -Method Post -ContentType 'application/json' -Body $payload
    $resp2 | ConvertTo-Json -Depth 10
} catch {
    Write-Host 'Gateway error:'
    Write-Host $_.Exception.Message
    if ($_.ErrorDetails) { Write-Host $_.ErrorDetails }
}

