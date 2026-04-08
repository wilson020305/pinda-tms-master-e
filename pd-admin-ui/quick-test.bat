@echo off
echo ========================================
echo TMS网络连接快速诊断工具
echo ========================================
echo.

echo 正在检查网络连接状态...
echo.

REM 检查前端端口
echo [1/4] 检查前端端口 8081...
netstat -an | findstr ":8081" >nul
if %errorlevel% equ 0 (
    echo    ✓ 前端端口 8081 正在监听
) else (
    echo    ✗ 前端端口 8081 未监听
)

REM 检查后端端口
echo [2/4] 检查后端端口 8191...
netstat -an | findstr ":8191" >nul
if %errorlevel% equ 0 (
    echo    ✓ 后端端口 8191 正在监听
) else (
    echo    ✗ 后端端口 8191 未监听
)

REM 测试本地连接
echo [3/4] 测试本地连接...
ping -n 1 localhost >nul
if %errorlevel% equ 0 (
    echo    ✓ 本地连接正常
) else (
    echo    ✗ 本地连接异常
)

REM 测试端口连接
echo [4/4] 测试端口连接...
echo    测试前端端口 8081...
powershell -Command "try { $response = Invoke-WebRequest -Uri 'http://localhost:8081' -TimeoutSec 5; Write-Host '    ✓ 前端端口可访问' } catch { Write-Host '    ✗ 前端端口无法访问' }"

echo    测试后端端口 8191...
powershell -Command "try { $response = Invoke-WebRequest -Uri 'http://localhost:8191' -TimeoutSec 5; Write-Host '    ✓ 后端端口可访问' } catch { Write-Host '    ✗ 后端端口无法访问' }"

echo.
echo ========================================
echo 诊断完成！
echo ========================================
echo.
echo 如果发现问题，请检查：
echo 1. 前端服务是否已启动 (npm run dev)
echo 2. 后端服务是否已启动 (端口8191)
echo 3. 防火墙是否阻止了端口访问
echo 4. 端口是否被其他程序占用
echo.
echo 建议操作：
echo 1. 先启动后端服务
echo 2. 再启动前端服务
echo 3. 使用 test-network-connection.html 进行详细测试
echo.
pause
