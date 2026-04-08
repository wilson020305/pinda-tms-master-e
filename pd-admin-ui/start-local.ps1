Write-Host "启动品达TMS管理系统前端 - 本地版" -ForegroundColor Green
Write-Host "======================================" -ForegroundColor Green

# 检查Node.js环境
Write-Host "检查Node.js环境..." -ForegroundColor Yellow
try {
    $nodeVersion = node --version 2>$null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "Node.js版本: $nodeVersion" -ForegroundColor Green
    } else {
        throw "Node.js未安装"
    }
} catch {
    Write-Host "错误: 未检测到Node.js环境" -ForegroundColor Red
    Write-Host "请先安装Node.js: https://nodejs.org/" -ForegroundColor Red
    Read-Host "按回车键退出"
    exit 1
}

# 检查http-server
Write-Host "检查http-server..." -ForegroundColor Yellow
try {
    $httpServerVersion = npx http-server --version 2>$null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "http-server已安装" -ForegroundColor Green
    } else {
        throw "http-server未安装"
    }
} catch {
    Write-Host "安装http-server..." -ForegroundColor Yellow
    npm install -g http-server
}

# 启动前端服务
Write-Host "启动前端服务..." -ForegroundColor Green
Write-Host "访问地址: http://localhost:9000" -ForegroundColor Cyan
Write-Host "按 Ctrl+C 停止服务" -ForegroundColor Yellow
Write-Host ""

try {
    npx http-server . -p 9000 -o index-local.html -c-1 --cors
} catch {
    Write-Host "服务启动失败: $_" -ForegroundColor Red
}

Read-Host "按回车键退出"
