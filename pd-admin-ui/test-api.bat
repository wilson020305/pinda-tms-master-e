@echo off
echo ========================================
echo    品达TMS系统 - API接口测试
echo ========================================
echo.
echo 正在打开API测试页面...
echo.
echo 请确保后端服务已启动在端口8191
echo.
echo 测试接口包括：
echo • /api/test/ping - 测试连接
echo • /api/test/status - 系统状态
echo • /api/health/check - 健康检查
echo • /api/health/db - 数据库状态
echo • /api/health/info - 系统信息
echo.
start "" "test-api.html"
echo.
echo API测试页面已打开，请开始测试接口连接
pause
