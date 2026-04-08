$services = @(
    @{name="pd-base"; path="pd-base\target\pd-base.jar"},
    @{name="pd-user"; path="pd-user\target\pd-user.jar"},
    @{name="pd-oms"; path="pd-oms\target\pd-oms.jar"},
    @{name="pd-work"; path="pd-work\target\pd-work.jar"},
    @{name="pd-dispatch"; path="pd-dispatch\target\pd-dispatch.jar"},
    @{name="pd-aggregation"; path="pd-aggregation\target\pd-aggregation.jar"},
    @{name="pd-web-manager"; path="pd-web\pd-web-manager\target\pd-web-manager.jar"},
    @{name="pd-resource"; path="pd-resource\target\pd-resource.jar"}
)

$logDir = "D:\pinda-tms-master-e\pinda-tms-master-e\logs\microservices_jar"
if (-not (Test-Path $logDir)) {
    New-Item -ItemType Directory -Path $logDir | Out-Null
}

foreach ($svc in $services) {
    $jarPath = "D:\pinda-tms-master-e\pinda-tms-master-e\" + $svc.path
    $logFile = "$logDir\" + $svc.name + ".log"
    
    Write-Host "Starting $($svc.name)..."
    
    $cmdArgs = "/c `"title $($svc.name) && java -Xmx256m -Xms128m -jar `"$jarPath`" --spring.profiles.active=local > `"$logFile`" 2>&1`""
    
    Start-Process -FilePath "cmd.exe" -ArgumentList $cmdArgs -WindowStyle Hidden
}

Write-Host "All services started in background!"
