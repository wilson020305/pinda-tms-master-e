# TMS Vue开发服务器重启脚本 (PowerShell版本)
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "TMS Vue开发服务器重启脚本" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "正在停止现有的Vue开发服务器..." -ForegroundColor Yellow
Write-Host ""

# 查找并停止Vue开发服务器进程
$nodeProcesses = Get-Process -Name "node" -ErrorAction SilentlyContinue
if ($nodeProcesses) {
    Write-Host "发现Node.js进程，正在停止..." -ForegroundColor Yellow
    try {
        Stop-Process -Name "node" -Force -ErrorAction Stop
        Write-Host "    ✓ Node.js进程已停止" -ForegroundColor Green
    } catch {
        Write-Host "    ⚠️ 无法停止Node.js进程，可能没有权限" -ForegroundColor Yellow
    }
} else {
    Write-Host "    ℹ️ 未发现Node.js进程" -ForegroundColor Blue
}

Write-Host ""
Write-Host "等待进程完全停止..." -ForegroundColor Yellow
Start-Sleep -Seconds 3

Write-Host ""
Write-Host "正在检查端口占用情况..." -ForegroundColor Yellow
$port8081 = Get-NetTCPConnection -LocalPort 8081 -ErrorAction SilentlyContinue
if ($port8081) {
    Write-Host "    ⚠️ 端口8081仍被占用，尝试强制释放..." -ForegroundColor Yellow
    foreach ($connection in $port8081) {
        try {
            Stop-Process -Id $connection.OwningProcess -Force -ErrorAction Stop
        } catch {
            Write-Host "    无法停止进程 $($connection.OwningProcess)" -ForegroundColor Red
        }
    }
    Start-Sleep -Seconds 2
} else {
    Write-Host "    ✓ 端口8081已释放" -ForegroundColor Green
}

Write-Host ""
Write-Host "正在清理临时文件..." -ForegroundColor Yellow
if (Test-Path "node_modules\.cache") {
    try {
        Remove-Item "node_modules\.cache" -Recurse -Force -ErrorAction Stop
        Write-Host "    ✓ 缓存已清理" -ForegroundColor Green
    } catch {
        Write-Host "    ⚠️ 无法清理缓存: $($_.Exception.Message)" -ForegroundColor Yellow
    }
} else {
    Write-Host "    ℹ️ 无需清理缓存" -ForegroundColor Blue
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "开始启动Vue开发服务器..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "前端地址: http://localhost:8081" -ForegroundColor Green
Write-Host "后端地址: http://localhost:8191" -ForegroundColor Green
Write-Host "代理配置: /api → http://localhost:8191/tms-api" -ForegroundColor Green
Write-Host ""
Write-Host "请确保后端服务已在8191端口启动" -ForegroundColor Yellow
Write-Host ""
Write-Host "按 Ctrl+C 停止服务" -ForegroundColor Yellow
Write-Host ""

# 启动Vue开发服务器
try {
    npm run dev
} catch {
    Write-Host "启动失败: $($_.Exception.Message)" -ForegroundColor Red
    Read-Host "按回车键退出"
}
