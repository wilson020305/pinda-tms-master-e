# TMS Web Manager Service 启动脚本
# PowerShell版本

Write-Host "===============================================" -ForegroundColor Green
Write-Host "        启动 TMS Web Manager Service" -ForegroundColor Green  
Write-Host "===============================================" -ForegroundColor Green

# 设置项目路径
$projectPath = "C:\Users\ASUS\Desktop\pinda-tms-master-e"
$servicePath = "$projectPath\pd-web\pd-web-manager"

Write-Host "[INFO] 切换到项目目录: $servicePath" -ForegroundColor Yellow
Set-Location $servicePath

# 检查Maven是否可用
if (-not (Get-Command "mvn" -ErrorAction SilentlyContinue)) {
    Write-Host "[ERROR] Maven 未安装或不在PATH中" -ForegroundColor Red
    Write-Host "[INFO] 请安装Maven或配置环境变量" -ForegroundColor Yellow
    Read-Host "按任意键退出"
    exit 1
}

Write-Host "[INFO] 启动 pd-web-manager 服务..." -ForegroundColor Yellow
Write-Host "[INFO] 端口: 8161" -ForegroundColor Cyan
Write-Host "[INFO] 应用: pd-web-manager" -ForegroundColor Cyan

# 编译项目
Write-Host "[INFO] 编译项目中..." -ForegroundColor Yellow
& mvn clean compile -DskipTests

if ($LASTEXITCODE -ne 0) {
    Write-Host "[ERROR] 项目编译失败" -ForegroundColor Red
    Read-Host "按任意键退出"
    exit 1
}

Write-Host "[INFO] 编译完成，启动服务..." -ForegroundColor Green
Write-Host "[INFO] 服务将在 http://localhost:8161 启动" -ForegroundColor Cyan
Write-Host "[INFO] 健康检查: http://localhost:8161/test/health" -ForegroundColor Cyan
Write-Host "[INFO] Feign测试: http://localhost:8161/test/feign" -ForegroundColor Cyan
Write-Host "[INFO] 运单接口: http://localhost:8161/transport-order-manager/page" -ForegroundColor Cyan
Write-Host "[INFO] 按 Ctrl+C 停止服务" -ForegroundColor Yellow
Write-Host ""

# 启动服务
try {
    & mvn spring-boot:run -D"spring-boot.run.profiles=local"
}
catch {
    Write-Host "[ERROR] 服务启动失败: $_" -ForegroundColor Red
}

Read-Host "按任意键退出"
