# ===============================================
# 修复 pd-aggregation 启动失败
# ===============================================

Write-Host "===============================================" -ForegroundColor Cyan
Write-Host "  修复 pd-aggregation 启动失败" -ForegroundColor Cyan
Write-Host "===============================================" -ForegroundColor Cyan
Write-Host ""

$projectRoot = "D:\pinda-tms-master-e\pinda-tms-master-e"
$aggregationDir = "$projectRoot\pd-aggregation"
$configFile = "$aggregationDir\src\main\resources\application.yml"

Write-Host "[检查] 检查 pd-aggregation 配置..." -ForegroundColor Yellow

# 检查 Redis 连接
Write-Host "[检查] 检查 Redis 连接..." -ForegroundColor Yellow
$redisRunning = Test-NetConnection -ComputerName localhost -Port 6379 -WarningAction SilentlyContinue
if ($redisRunning.TcpTestSucceeded) {
    Write-Host "[✓] Redis 已启动 (localhost:6379)" -ForegroundColor Green
} else {
    Write-Host "[✗] Redis 未启动 (localhost:6379)" -ForegroundColor Red
    Write-Host "    请先启动 Redis 服务" -ForegroundColor Yellow
    Write-Host ""
    $continue = Read-Host "是否继续? (Y/N)"
    if ($continue -ne "Y" -and $continue -ne "y") {
        exit
    }
}

Write-Host ""
Write-Host "[修复] 修复 pd-aggregation 配置..." -ForegroundColor Yellow

# 检查配置文件
if (Test-Path $configFile) {
    $content = Get-Content $configFile -Raw
    
    # 检查是否有错误的 Redis 地址
    if ($content -match "host: 192\.168\.0\.188") {
        Write-Host "[发现] 发现错误的 Redis 地址: 192.168.0.188" -ForegroundColor Red
        Write-Host "[修复] 修改为 localhost..." -ForegroundColor Yellow
        
        $newContent = $content -replace "host: 192\.168\.0\.188", "host: localhost"
        Set-Content $configFile $newContent -Encoding UTF8
        
        Write-Host "[✓] Redis 地址已修改为 localhost" -ForegroundColor Green
    } else {
        Write-Host "[✓] Redis 地址配置正确" -ForegroundColor Green
    }
} else {
    Write-Host "[✗] 配置文件不存在: $configFile" -ForegroundColor Red
    exit
}

Write-Host ""
Write-Host "[清理] 清理 Maven 缓存..." -ForegroundColor Yellow
$targetDir = "$aggregationDir\target"
if (Test-Path $targetDir) {
    Remove-Item $targetDir -Recurse -Force
    Write-Host "[✓] 已清理 target 目录" -ForegroundColor Green
}

Write-Host ""
Write-Host "===============================================" -ForegroundColor Green
Write-Host "  修复完成！" -ForegroundColor Green
Write-Host "===============================================" -ForegroundColor Green
Write-Host ""
Write-Host "现在可以重新启动 pd-aggregation 服务:" -ForegroundColor Cyan
Write-Host "  cd $aggregationDir" -ForegroundColor Gray
Write-Host "  mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true" -ForegroundColor Gray
Write-Host ""
Write-Host "或使用启动脚本:" -ForegroundColor Cyan
Write-Host "  start-partner-services.bat" -ForegroundColor Gray
Write-Host ""
Write-Host "按任意键继续..." -ForegroundColor Yellow
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
