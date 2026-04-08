# TMS前端 - SAAS风格启动脚本 (PowerShell)
Write-Host "========================================" -ForegroundColor Green
Write-Host "TMS前端 - SAAS风格启动脚本" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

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

# 检查npm环境
Write-Host "检查npm环境..." -ForegroundColor Yellow
try {
    $npmVersion = npm --version 2>$null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "npm版本: $npmVersion" -ForegroundColor Green
    } else {
        throw "npm未安装"
    }
} catch {
    Write-Host "错误: 未检测到npm环境" -ForegroundColor Red
    Read-Host "按回车键退出"
    exit 1
}

# 清理端口占用
Write-Host "清理端口占用..." -ForegroundColor Yellow
try {
    $processes = Get-NetTCPConnection -LocalPort 8080 -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess
    foreach ($pid in $processes) {
        Stop-Process -Id $pid -Force -ErrorAction SilentlyContinue
    }
    Write-Host "端口8080已清理" -ForegroundColor Green
} catch {
    Write-Host "端口清理完成" -ForegroundColor Green
}

Write-Host ""
Write-Host "启动前端开发服务器..." -ForegroundColor Green
Write-Host "前端地址: http://localhost:8080" -ForegroundColor Cyan
Write-Host "后端代理: http://localhost:8191" -ForegroundColor Cyan
Write-Host ""
Write-Host "按 Ctrl+C 停止服务器" -ForegroundColor Yellow
Write-Host ""

# 启动开发服务器
npm run dev

Read-Host "按回车键退出"
