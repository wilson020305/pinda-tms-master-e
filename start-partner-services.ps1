# ===============================================
# 启动合作伙伴列表相关的全部微服务
# ===============================================

$ErrorActionPreference = "Continue"
$projectRoot = "D:\pinda-tms-master-e\pinda-tms-master-e"
$logDir = "$projectRoot\logs\partner-services"

# 创建日志目录
if (-not (Test-Path $logDir)) {
    New-Item -ItemType Directory -Path $logDir | Out-Null
}

Write-Host "===============================================" -ForegroundColor Cyan
Write-Host "  启动合作伙伴列表相关的全部微服务" -ForegroundColor Cyan
Write-Host "===============================================" -ForegroundColor Cyan
Write-Host ""

# 检查必要的服务
Write-Host "[检查] 检查必要的基础服务..." -ForegroundColor Yellow

# 检查 MySQL
$mysqlRunning = Test-NetConnection -ComputerName localhost -Port 3306 -WarningAction SilentlyContinue
if ($mysqlRunning.TcpTestSucceeded) {
    Write-Host "[✓] MySQL 已启动 (端口 3306)" -ForegroundColor Green
} else {
    Write-Host "[✗] MySQL 未启动 (端口 3306)" -ForegroundColor Red
    Write-Host "    请先启动 MySQL 服务" -ForegroundColor Yellow
}

# 检查 Redis
$redisRunning = Test-NetConnection -ComputerName localhost -Port 6379 -WarningAction SilentlyContinue
if ($redisRunning.TcpTestSucceeded) {
    Write-Host "[✓] Redis 已启动 (端口 6379)" -ForegroundColor Green
} else {
    Write-Host "[✗] Redis 未启动 (端口 6379)" -ForegroundColor Red
    Write-Host "    请先启动 Redis 服务" -ForegroundColor Yellow
}

Write-Host ""
$continue = Read-Host "是否继续启动微服务? (Y/N)"
if ($continue -ne "Y" -and $continue -ne "y") {
    Write-Host "[取消] 启动已取消" -ForegroundColor Yellow
    exit
}

Write-Host ""
Write-Host "[启动] 开始启动微服务..." -ForegroundColor Cyan
Write-Host ""

# 1. 启动 pd-base (基础服务)
Write-Host "[1/3] 启动 pd-base 基础服务..." -ForegroundColor Yellow
$baseLogFile = "$logDir\pd-base.log"
$baseDir = "$projectRoot\pd-base"
$basePid = Start-Process -FilePath "cmd.exe" -ArgumentList "/c", "cd /d $baseDir && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true" -RedirectStandardOutput $baseLogFile -PassThru -WindowStyle Hidden
Write-Host "    PID: $($basePid.Id)" -ForegroundColor Gray
Start-Sleep -Seconds 3

# 2. 启动 pd-aggregation (聚合服务)
Write-Host "[2/3] 启动 pd-aggregation 聚合服务 (端口 8191)..." -ForegroundColor Yellow
$aggLogFile = "$logDir\pd-aggregation.log"
$aggDir = "$projectRoot\pd-aggregation"
$aggPid = Start-Process -FilePath "cmd.exe" -ArgumentList "/c", "cd /d $aggDir && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true" -RedirectStandardOutput $aggLogFile -PassThru -WindowStyle Hidden
Write-Host "    PID: $($aggPid.Id)" -ForegroundColor Gray
Start-Sleep -Seconds 3

# 3. 启动 pd-partner (合作伙伴服务)
Write-Host "[3/3] 启动 pd-partner 合作伙伴服务 (端口 8211)..." -ForegroundColor Yellow
$partnerLogFile = "$logDir\pd-partner.log"
$partnerDir = "$projectRoot\pd-partner"
$partnerPid = Start-Process -FilePath "cmd.exe" -ArgumentList "/c", "cd /d $partnerDir && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true" -RedirectStandardOutput $partnerLogFile -PassThru -WindowStyle Hidden
Write-Host "    PID: $($partnerPid.Id)" -ForegroundColor Gray
Start-Sleep -Seconds 3

# 4. 启动前端服务
Write-Host "[4/4] 启动 pd-admin-ui 前端服务 (端口 8080)..." -ForegroundColor Yellow
$frontendLogFile = "$logDir\pd-admin-ui.log"
$frontendDir = "$projectRoot\pd-admin-ui"
$frontendPid = Start-Process -FilePath "cmd.exe" -ArgumentList "/c", "cd /d $frontendDir && npm run serve" -RedirectStandardOutput $frontendLogFile -PassThru -WindowStyle Hidden
Write-Host "    PID: $($frontendPid.Id)" -ForegroundColor Gray

Write-Host ""
Write-Host "===============================================" -ForegroundColor Green
Write-Host "  所有服务启动中..." -ForegroundColor Green
Write-Host "===============================================" -ForegroundColor Green
Write-Host ""
Write-Host "请等待 30-60 秒让所有服务完全启动" -ForegroundColor Yellow
Write-Host ""
Write-Host "启动的服务:" -ForegroundColor Cyan
Write-Host "  • pd-base (基础服务)" -ForegroundColor Gray
Write-Host "  • pd-aggregation (聚合服务) - 端口 8191" -ForegroundColor Gray
Write-Host "  • pd-partner (合作伙伴服务) - 端口 8211" -ForegroundColor Gray
Write-Host "  • pd-admin-ui (前端服务) - 端口 8080" -ForegroundColor Gray
Write-Host ""
Write-Host "访问地址:" -ForegroundColor Cyan
Write-Host "  • 合作伙伴列表: http://localhost:8080/#/partner/list" -ForegroundColor Green
Write-Host "  • 前端首页: http://localhost:8080" -ForegroundColor Green
Write-Host "  • 聚合服务: http://localhost:8191" -ForegroundColor Green
Write-Host "  • 合作伙伴API: http://localhost:8211/partner-api" -ForegroundColor Green
Write-Host ""
Write-Host "日志文件位置: $logDir" -ForegroundColor Gray
Write-Host ""
Write-Host "按任意键继续..." -ForegroundColor Yellow
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
