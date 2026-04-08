# Stop pd-oms if running (best-effort)
Get-Process -Name java -ErrorAction SilentlyContinue | Where-Object { $_.Path -like '*pd-oms*' } | Stop-Process -Force -ErrorAction SilentlyContinue

Start-Process powershell -ArgumentList '-NoProfile','-Command','cd D:\pinda-tms-master-i\pd-oms; mvn spring-boot:run' -WindowStyle Minimized
Start-Sleep -Seconds 10

# Probe endpoints
Invoke-WebRequest -Uri 'http://localhost:8187/oms-api/order/statistics' -UseBasicParsing | Select-Object StatusCode

$payload = @{ page = 1; size = 10 } | ConvertTo-Json
try {
  $resp = Invoke-WebRequest -Uri 'http://localhost:8187/oms-api/order/page' -Method Post -ContentType 'application/json' -Body $payload -UseBasicParsing -ErrorAction Stop
  Write-Host ('Direct POST /order/page Status: ' + [int]$resp.StatusCode)
  $resp.Content
} catch {
  Write-Host ('Direct POST /order/page Error: ' + $_.Exception.Message)
  if ($_.Exception.Response) { $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream()); $txt = $reader.ReadToEnd(); Write-Host 'Response Body:'; Write-Output $txt }
}

