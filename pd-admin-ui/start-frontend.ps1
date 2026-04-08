# 启动品达TMS前端服务脚本
Write-Host "========================================" -ForegroundColor Yellow
Write-Host "        启动品达TMS前端服务" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Yellow
Write-Host ""

Write-Host "🔍 正在检测可用的运行环境..." -ForegroundColor Yellow
Write-Host ""

# 检测Python环境
$pythonAvailable = $false
try {
    $pythonVersion = python --version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ 检测到Python环境" -ForegroundColor Green
        Write-Host "   $pythonVersion" -ForegroundColor Gray
        $pythonAvailable = $true
    }
} catch {
    Write-Host "❌ 未检测到Python环境" -ForegroundColor Red
}

# 检测Node.js环境
$nodeAvailable = $false
try {
    $nodeVersion = node --version 2>&1
    if ($LASTEXITCODE -eq 0) {
        Write-Host "✅ 检测到Node.js环境" -ForegroundColor Green
        Write-Host "   $nodeVersion" -ForegroundColor Gray
        $nodeAvailable = $true
    }
} catch {
    Write-Host "❌ 未检测到Node.js环境" -ForegroundColor Red
}

Write-Host ""
Write-Host "📋 可用的启动方式:" -ForegroundColor Cyan
if ($pythonAvailable) {
    Write-Host "   1. Python HTTP服务器 (推荐)" -ForegroundColor White
}
if ($nodeAvailable) {
    Write-Host "   2. Node.js http-server" -ForegroundColor White
}

if (-not $pythonAvailable -and -not $nodeAvailable) {
    Write-Host "   ❌ 未检测到可用的运行环境" -ForegroundColor Red
    Write-Host ""
    Write-Host "请安装以下任一环境:" -ForegroundColor White
    Write-Host "   - Python 3.x: https://www.python.org/downloads/" -ForegroundColor Cyan
    Write-Host "   - Node.js: https://nodejs.org/" -ForegroundColor Cyan
    Write-Host ""
    Read-Host "按回车键退出"
    exit 1
}

Write-Host ""
Write-Host "💡 选择启动方式:" -ForegroundColor Yellow
if ($pythonAvailable) {
    Write-Host "   输入 1 使用Python (推荐)" -ForegroundColor White
}
if ($nodeAvailable) {
    Write-Host "   输入 2 使用Node.js" -ForegroundColor White
}
Write-Host "   输入 0 退出" -ForegroundColor White

$choice = Read-Host "请选择 (默认使用Python)"

if ($choice -eq "0") {
    Write-Host "退出启动..." -ForegroundColor Gray
    Read-Host "按回车键退出"
    exit 0
}

if ($choice -eq "2" -and $nodeAvailable) {
    Write-Host ""
    Write-Host "🚀 使用Node.js启动前端服务..." -ForegroundColor Green
    & ".\start-frontend-node.bat"
} elseif ($choice -eq "1" -and $pythonAvailable) {
    Write-Host ""
    Write-Host "🚀 使用Python启动前端服务..." -ForegroundColor Green
    & ".\start-frontend-server.bat"
} else {
    # 默认使用Python
    if ($pythonAvailable) {
        Write-Host ""
        Write-Host "🚀 使用Python启动前端服务 (默认)..." -ForegroundColor Green
        & ".\start-frontend-server.bat"
    } elseif ($nodeAvailable) {
        Write-Host ""
        Write-Host "🚀 使用Node.js启动前端服务..." -ForegroundColor Green
        & ".\start-frontend-node.bat"
    }
}

Write-Host ""
Write-Host "启动完成！" -ForegroundColor Green
