# TMS 服务测试脚本

Write-Host "===============================================" -ForegroundColor Green
Write-Host "        TMS 服务连通性测试" -ForegroundColor Green  
Write-Host "===============================================" -ForegroundColor Green

# 测试服务端口
$services = @{
    "pd-aggregation" = "http://localhost:8191"
    "pd-web-manager" = "http://localhost:8161" 
    "pd-admin-ui" = "http://localhost:8080"
}

function Test-ServiceHealth($name, $url) {
    Write-Host "[测试] $name ($url)" -ForegroundColor Yellow
    
    try {
        $response = Invoke-WebRequest -Uri $url -TimeoutSec 5 -UseBasicParsing -ErrorAction Stop
        Write-Host "  ✅ 服务正常 (状态码: $($response.StatusCode))" -ForegroundColor Green
        return $true
    }
    catch {
        Write-Host "  ❌ 服务不可用: $($_.Exception.Message)" -ForegroundColor Red
        return $false
    }
}

function Test-SpecificEndpoint($name, $url) {
    Write-Host "[测试] $name" -ForegroundColor Yellow
    
    try {
        $response = Invoke-WebRequest -Uri $url -TimeoutSec 10 -UseBasicParsing -ErrorAction Stop
        Write-Host "  ✅ 接口正常 (状态码: $($response.StatusCode))" -ForegroundColor Green
        return $true
    }
    catch {
        Write-Host "  ❌ 接口异常: $($_.Exception.Message)" -ForegroundColor Red
        return $false
    }
}

Write-Host ""
Write-Host "1. 基础服务连通性测试" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

$healthyServices = 0
foreach ($service in $services.GetEnumerator()) {
    if (Test-ServiceHealth -name $service.Key -url $service.Value) {
        $healthyServices++
    }
    Start-Sleep -Milliseconds 500
}

Write-Host ""
Write-Host "2. 特定接口测试" -ForegroundColor Cyan  
Write-Host "================================" -ForegroundColor Cyan

# 测试web-manager的健康检查接口
Test-SpecificEndpoint -name "Web Manager 健康检查" -url "http://localhost:8161/test/health"
Start-Sleep -Milliseconds 500

# 测试Feign连接
Test-SpecificEndpoint -name "Web Manager Feign测试" -url "http://localhost:8161/test/feign"
Start-Sleep -Milliseconds 500

Write-Host ""
Write-Host "3. 测试汇总" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

Write-Host "基础服务: $healthyServices/$($services.Count) 正常" -ForegroundColor $(if ($healthyServices -eq $services.Count) { "Green" } else { "Yellow" })

if ($healthyServices -eq $services.Count) {
    Write-Host ""
    Write-Host "🎉 所有服务运行正常!" -ForegroundColor Green
    Write-Host "你现在可以访问:" -ForegroundColor Green
    Write-Host "  - 前端界面: http://localhost:8080" -ForegroundColor Cyan
    Write-Host "  - 运单管理: http://localhost:8080/#/waybill/list" -ForegroundColor Cyan
    Write-Host "  - 管理后台: http://localhost:8161" -ForegroundColor Cyan
} else {
    Write-Host ""
    Write-Host "⚠️  部分服务未启动，请检查:" -ForegroundColor Yellow
    Write-Host "1. 确认MySQL和Redis服务已启动" -ForegroundColor Yellow
    Write-Host "2. 运行 start-all-services.bat 启动所有服务" -ForegroundColor Yellow
    Write-Host "3. 检查端口是否被占用" -ForegroundColor Yellow
}

Write-Host ""
Read-Host "按任意键退出"
