# 启动美观TMS前端 (PowerShell版本)
param(
    [switch]$Help
)

if ($Help) {
    Write-Host "美观TMS前端启动脚本使用方法:" -ForegroundColor Green
    Write-Host "  .\start-beautiful.ps1          # 启动美观TMS前端" -ForegroundColor Yellow
    Write-Host "  .\start-beautiful.ps1 -Help    # 显示帮助信息" -ForegroundColor Yellow
    exit 0
}

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "        启动美观TMS前端系统" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "🎨 正在启动美观的TMS前端界面..." -ForegroundColor Green
Write-Host ""

Write-Host "📁 前端文件: index-beautiful.html" -ForegroundColor White
Write-Host "🌐 服务端口: 3000" -ForegroundColor White
Write-Host "🎯 目标: 美观、功能完整、无CDN依赖" -ForegroundColor White
Write-Host ""

Write-Host "🔍 检查Python是否可用..." -ForegroundColor Yellow
try {
    $pythonVersion = python --version 2>$null
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ Python可用: $pythonVersion" -ForegroundColor Green
        Write-Host ""
        Write-Host "🚀 启动Python HTTP服务器..." -ForegroundColor Green
        Write-Host "💡 服务地址: http://localhost:3000/index-beautiful.html" -ForegroundColor Cyan
        Write-Host "💡 按 Ctrl+C 停止服务" -ForegroundColor Yellow
        Write-Host ""
        python -m http.server 3000
    } else {
        throw "Python不可用"
    }
} catch {
    Write-Host "❌ Python不可用，尝试使用Node.js..." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "🔍 检查Node.js是否可用..." -ForegroundColor Yellow
    
    try {
        $nodeVersion = node --version 2>$null
        if ($LASTEXITCODE -eq 0) {
            Write-Host "✅ Node.js可用: $nodeVersion" -ForegroundColor Green
            Write-Host ""
            Write-Host "🚀 启动http-server..." -ForegroundColor Green
            Write-Host "💡 服务地址: http://localhost:3000/index-beautiful.html" -ForegroundColor Cyan
            Write-Host "💡 按 Ctrl+C 停止服务" -ForegroundColor Yellow
            Write-Host ""
            npx http-server . -p 3000 --cors
        } else {
            throw "Node.js不可用"
        }
    } catch {
        Write-Host "❌ 既没有Python也没有Node.js" -ForegroundColor Red
        Write-Host ""
        Write-Host "💡 请安装以下任一工具:" -ForegroundColor Yellow
        Write-Host "   1. Python: https://www.python.org/downloads/" -ForegroundColor White
        Write-Host "   2. Node.js: https://nodejs.org/" -ForegroundColor White
        Write-Host ""
        Write-Host "💡 或者直接双击 index-beautiful.html 文件" -ForegroundColor Yellow
        Write-Host ""
        Read-Host "按任意键退出"
        exit 1
    }
}
