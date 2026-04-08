# 启动品达TMS前端 (现代化方式)
Write-Host "========================================" -ForegroundColor Green
Write-Host "      启动品达TMS前端 (现代化方式)" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

Write-Host "🔍 检测Node.js环境..." -ForegroundColor Yellow
try {
    $nodeVersion = node --version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ Node.js环境检测成功" -ForegroundColor Green
        Write-Host "   版本: $nodeVersion" -ForegroundColor Gray
    } else {
        throw "Node.js命令执行失败"
    }
} catch {
    Write-Host "❌ 未检测到Node.js环境" -ForegroundColor Red
    Write-Host ""
    Write-Host "请先安装Node.js，然后重新运行此脚本" -ForegroundColor White
    Write-Host "下载地址: https://nodejs.org/" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "或者使用Python版本: start-frontend-server.ps1" -ForegroundColor White
    Write-Host ""
    Read-Host "按回车键退出"
    exit 1
}

Write-Host ""
Write-Host "📦 检查依赖包..." -ForegroundColor Yellow
if (-not (Test-Path "node_modules")) {
    Write-Host "正在安装依赖包..." -ForegroundColor Yellow
    try {
        npm install
        if ($LASTEXITCODE -eq 0) {
            Write-Host "✅ 依赖包安装完成" -ForegroundColor Green
        } else {
            throw "依赖包安装失败"
        }
    } catch {
        Write-Host "❌ 依赖包安装失败" -ForegroundColor Red
        Read-Host "按回车键退出"
        exit 1
    }
} else {
    Write-Host "✅ 依赖包已存在" -ForegroundColor Green
}

Write-Host ""
Write-Host "🚀 启动前端服务..." -ForegroundColor Yellow
Write-Host ""
Write-Host "可用的命令:" -ForegroundColor Cyan
Write-Host "  npm run dev     - 启动开发服务器 (推荐)" -ForegroundColor White
Write-Host "  npm run start   - 启动生产服务器" -ForegroundColor White
Write-Host "  npm run debug   - 启动诊断页面" -ForegroundColor White
Write-Host "  npm run python  - 使用Python服务器" -ForegroundColor White
Write-Host ""

Write-Host "正在启动开发服务器..." -ForegroundColor Green
try {
    npm run dev
} catch {
    Write-Host "❌ 启动失败: $($_.Exception.Message)" -ForegroundColor Red
    Read-Host "按回车键退出"
}
