# 品达TMS前端开发服务器启动脚本
Write-Host ""
Write-Host "[信息] 启动品达TMS前端开发服务器..." -ForegroundColor Green
Write-Host ""

# 切换到脚本所在目录
Set-Location $PSScriptRoot

Write-Host "[信息] 当前目录: $(Get-Location)" -ForegroundColor Yellow

# 检查Node.js环境
Write-Host "[信息] 检查Node.js环境..." -ForegroundColor Yellow
try {
    $nodeVersion = node --version 2>$null
    if ($nodeVersion) {
        Write-Host "[信息] Node.js版本: $nodeVersion" -ForegroundColor Green
    } else {
        throw "Node.js not found"
    }
} catch {
    Write-Host "[错误] 未找到Node.js，请先安装Node.js" -ForegroundColor Red
    Read-Host "按回车键退出"
    exit 1
}

# 检查npm环境
Write-Host "[信息] 检查npm环境..." -ForegroundColor Yellow
try {
    $npmVersion = npm --version 2>$null
    if ($npmVersion) {
        Write-Host "[信息] npm版本: $npmVersion" -ForegroundColor Green
    } else {
        throw "npm not found"
    }
} catch {
    Write-Host "[错误] 未找到npm，请先安装npm" -ForegroundColor Red
    Read-Host "按回车键退出"
    exit 1
}

# 检查依赖是否安装
Write-Host "[信息] 检查依赖是否安装..." -ForegroundColor Yellow
if (-not (Test-Path "node_modules")) {
    Write-Host "[信息] 首次运行，正在安装依赖..." -ForegroundColor Yellow
    npm install
    if ($LASTEXITCODE -ne 0) {
        Write-Host "[错误] 依赖安装失败" -ForegroundColor Red
        Read-Host "按回车键退出"
        exit 1
    }
}

Write-Host "[信息] 启动开发服务器..." -ForegroundColor Green
Write-Host "[信息] 前端地址: http://localhost:3000" -ForegroundColor Cyan
Write-Host "[信息] 后端代理: http://localhost:8191" -ForegroundColor Cyan
Write-Host ""
Write-Host "[提示] 按 Ctrl+C 停止服务器" -ForegroundColor Yellow
Write-Host ""

# 启动开发服务器
npm run dev
