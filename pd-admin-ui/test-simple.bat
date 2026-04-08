@echo off
echo ========================================
echo    品达TMS系统 - 简单接口测试
echo ========================================
echo.
echo 正在打开简单接口测试页面...
echo.
echo 请确保后端服务已启动在端口8191
echo.
echo 测试接口包括：
echo • /test/hello - 简单问候
echo • /test/ping - Ping测试
echo • /test/info - 系统信息
echo.
echo 这些是简化后的接口，应该能正常工作
echo.
start "" "simple-test.html"
echo.
echo 简单接口测试页面已打开，请开始测试
pause
