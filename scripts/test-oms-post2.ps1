$payload = @{ page = 1; size = 10 } | ConvertTo-Json

function Test-Post($name, $url) {
  Write-Host ("--- Testing {0} ---" -f $name)
  try {
    $resp = Invoke-WebRequest -Uri $url -Method Post -ContentType 'application/json' -Body $payload -ErrorAction Stop
    Write-Host ('Status: ' + [int]$resp.StatusCode)
    $resp.Content
  } catch {
    Write-Host ('Error: ' + $_.Exception.Message)
    if ($_.Exception.Response) {
      try {
        $stream = $_.Exception.Response.GetResponseStream()
        $reader = New-Object System.IO.StreamReader($stream)
        $text = $reader.ReadToEnd()
        Write-Host 'Response Body:'
        Write-Output $text
      } catch {
        Write-Host 'No response body.'
      }
    }
  }
}

Test-Post 'Direct OMS' 'http://localhost:8187/oms-api/order/page'
Test-Post 'Gateway OMS' 'http://localhost:8760/api/gate/oms/order/page'

