# 启动品达TMS前端服务器脚本
Write-Host "========================================" -ForegroundColor Green
Write-Host "        启动品达TMS前端服务器" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

Write-Host "正在检查Python环境..." -ForegroundColor Yellow
try {
    $pythonVersion = python --version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ Python环境检测成功" -ForegroundColor Green
        Write-Host "   $pythonVersion" -ForegroundColor Gray
    } else {
        throw "Python命令执行失败"
    }
} catch {
    Write-Host "❌ 未检测到Python环境" -ForegroundColor Red
    Write-Host ""
    Write-Host "请先安装Python 3.x，然后重新运行此脚本" -ForegroundColor White
    Write-Host "下载地址: https://www.python.org/downloads/" -ForegroundColor Cyan
    Write-Host ""
    Read-Host "按回车键退出"
    exit 1
}

Write-Host ""
Write-Host "正在启动前端服务器..." -ForegroundColor Yellow
Write-Host ""

# 切换到脚本所在目录
$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptPath

# 启动Python HTTP服务器
try {
    & python start-frontend-server.py
} catch {
    Write-Host "❌ 启动服务器失败: $($_.Exception.Message)" -ForegroundColor Red
    Read-Host "按回车键退出"
}
