# TMS系统 - Redis连接测试脚本
Write-Host ""
Write-Host "🔍 TMS系统 - Redis连接测试" -ForegroundColor Green
Write-Host "=====================================" -ForegroundColor Green

$redisHost = "192.168.0.188"
$redisPort = 6379

Write-Host "📡 测试Redis服务器连接: $redisHost:$redisPort" -ForegroundColor Yellow

try {
    # 使用Test-NetConnection测试连接
    $connection = Test-NetConnection -ComputerName $redisHost -Port $redisPort -WarningAction SilentlyContinue
    
    if ($connection.TcpTestSucceeded) {
        Write-Host "✅ Redis连接成功！" -ForegroundColor Green
        Write-Host "   - 主机: $redisHost" -ForegroundColor White
        Write-Host "   - 端口: $redisPort" -ForegroundColor White
        Write-Host "   - 状态: 连接正常" -ForegroundColor Green
    } else {
        Write-Host "❌ Redis连接失败！" -ForegroundColor Red
        Write-Host "   - 主机: $redisHost" -ForegroundColor White  
        Write-Host "   - 端口: $redisPort" -ForegroundColor White
        Write-Host "   - 错误: 无法建立TCP连接" -ForegroundColor Red
        Write-Host ""
        Write-Host "🔧 解决方案:" -ForegroundColor Yellow
        Write-Host "   1. 检查Redis服务器是否启动" -ForegroundColor White
        Write-Host "   2. 检查防火墙设置" -ForegroundColor White
        Write-Host "   3. 检查网络连接" -ForegroundColor White
        Write-Host "   4. 确认Redis配置允许外部连接" -ForegroundColor White
    }
} catch {
    Write-Host "❌ 连接测试异常: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host ""
Write-Host "🌐 网络信息:" -ForegroundColor Cyan
try {
    $networkInfo = Get-NetIPConfiguration | Where-Object {$_.IPv4Address -ne $null} | Select-Object -First 1
    Write-Host "   - 本地IP: $($networkInfo.IPv4Address.IPAddress)" -ForegroundColor White
    Write-Host "   - 子网掩码: $($networkInfo.IPv4Address.PrefixLength)" -ForegroundColor White
} catch {
    Write-Host "   - 无法获取网络信息" -ForegroundColor Red
}

Write-Host ""
Write-Host "📊 服务状态检查:" -ForegroundColor Cyan

# 检查本地端口占用
$ports = @(8191, 8161, 3306)
foreach ($port in $ports) {
    $portCheck = Get-NetTCPConnection -LocalPort $port -ErrorAction SilentlyContinue
    if ($portCheck) {
        $serviceName = switch ($port) {
            8191 { "聚合服务" }
            8161 { "Web管理服务" }
            3306 { "MySQL" }
        }
        Write-Host "   ✅ $serviceName (端口$port): 正在运行" -ForegroundColor Green
    } else {
        $serviceName = switch ($port) {
            8191 { "聚合服务" }
            8161 { "Web管理服务" }
            3306 { "MySQL" }
        }
        Write-Host "   ❌ $serviceName (端口$port): 未运行" -ForegroundColor Red
    }
}

Write-Host ""
Write-Host "按任意键继续..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
