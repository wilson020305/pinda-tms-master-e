# TMS前端启动脚本 - 修复版本 (PowerShell)
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "TMS前端启动脚本 - 修复版本" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "正在启动TMS前端服务..." -ForegroundColor Yellow
Write-Host "端口: 8081" -ForegroundColor Green
Write-Host "代理: /api -> http://localhost:8191/tms-api" -ForegroundColor Green
Write-Host ""

# 检查Node.js是否安装
try {
    $nodeVersion = node --version 2>$null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ Node.js版本: $nodeVersion" -ForegroundColor Green
    } else {
        throw "Node.js未安装"
    }
} catch {
    Write-Host "✗ 错误: 未检测到Node.js，请先安装Node.js" -ForegroundColor Red
    Read-Host "按回车键退出"
    exit 1
}

# 检查npm是否可用
try {
    $npmVersion = npm --version 2>$null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✓ npm版本: $npmVersion" -ForegroundColor Green
    } else {
        throw "npm不可用"
    }
} catch {
    Write-Host "✗ 错误: npm不可用，请检查Node.js安装" -ForegroundColor Red
    Read-Host "按回车键退出"
    exit 1
}

Write-Host ""
Write-Host "检查依赖包..." -ForegroundColor Yellow

# 检查node_modules目录
if (-not (Test-Path "node_modules")) {
    Write-Host "正在安装依赖包..." -ForegroundColor Yellow
    npm install
    if ($LASTEXITCODE -ne 0) {
        Write-Host "✗ 错误: 依赖包安装失败" -ForegroundColor Red
        Read-Host "按回车键退出"
        exit 1
    }
    Write-Host "✓ 依赖包安装完成" -ForegroundColor Green
} else {
    Write-Host "✓ 依赖包已存在" -ForegroundColor Green
}

Write-Host ""
Write-Host "启动开发服务器..." -ForegroundColor Yellow
Write-Host "前端地址: http://localhost:8081" -ForegroundColor Cyan
Write-Host "后端地址: http://localhost:8191" -ForegroundColor Cyan
Write-Host ""
Write-Host "按 Ctrl+C 停止服务" -ForegroundColor Yellow
Write-Host ""

# 启动开发服务器
npm run dev
