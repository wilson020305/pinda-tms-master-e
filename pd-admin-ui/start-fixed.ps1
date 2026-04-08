# 启动品达TMS前端 (修复版)
Write-Host "========================================" -ForegroundColor Green
Write-Host "      启动品达TMS前端 (修复版)" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

Write-Host "📁 当前目录: $(Get-Location)" -ForegroundColor Cyan
Write-Host ""

Write-Host "🔍 检查必要文件..." -ForegroundColor Yellow
if (-not (Test-Path "index-cdn.html")) {
    Write-Host "❌ 找不到 index-cdn.html 文件" -ForegroundColor Red
    Write-Host "请确保在正确的目录运行此脚本" -ForegroundColor White
    Read-Host "按回车键退出"
    exit 1
}

Write-Host "✅ index-cdn.html 文件存在" -ForegroundColor Green
Write-Host ""

Write-Host "🚀 启动HTTP服务器..." -ForegroundColor Yellow
Write-Host "服务器地址: http://localhost:8080" -ForegroundColor Cyan
Write-Host "主页面: http://localhost:8080/index-cdn.html" -ForegroundColor Cyan
Write-Host ""
Write-Host "💡 提示: 保持此窗口打开，按 Ctrl+C 停止服务器" -ForegroundColor White
Write-Host ""

try {
    # 明确指定根目录，启用CORS
    npx http-server . -p 8080 -o index-cdn.html -c-1 --cors
} catch {
    Write-Host "❌ 启动失败: $($_.Exception.Message)" -ForegroundColor Red
    Read-Host "按回车键退出"
}
