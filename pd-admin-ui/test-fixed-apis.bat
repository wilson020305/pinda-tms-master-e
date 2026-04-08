@echo off
echo 测试修复后的API接口
echo ======================

echo.
echo 1. 测试ping接口 (/api/test/ping)...
curl -v http://localhost:8191/api/test/ping
echo.
echo.

echo 2. 测试Redis接口 (/api/test/redis)...
curl -v http://localhost:8191/api/test/redis
echo.
echo.

echo 3. 测试系统状态接口 (/api/test/status)...
curl -v http://localhost:8191/api/test/status
echo.
echo.

echo 测试完成！
pause
