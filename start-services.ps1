$services = @("pd-base", "pd-oms", "pd-user", "pd-work", "pd-dispatch")
$logDir = "D:\pinda-tms-master-e\pinda-tms-master-e\logs\microservices"

if (-not (Test-Path $logDir)) {
    New-Item -ItemType Directory -Path $logDir | Out-Null
}

foreach ($service in $services) {
    $serviceDir = "D:\pinda-tms-master-e\pinda-tms-master-e\$service"
    $logFile = "$logDir\$service.log"
    
    Write-Host "Starting $service..."
    
    $cmdArgs = "/c `"cd /d $serviceDir && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true > `"$logFile`" 2>&1`""
    
    Start-Process -FilePath "cmd.exe" -ArgumentList $cmdArgs -WindowStyle Hidden
}

Write-Host "All requested services have been started in background."
