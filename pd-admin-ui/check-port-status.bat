@echo off
echo ========================================
echo TMS端口状态检查脚本
echo ========================================
echo.

echo 正在检查端口占用情况...
echo.

REM 检查8081端口（前端）
echo [1/3] 检查前端端口 8081...
netstat -ano | findstr ":8081" >nul
if %errorlevel% equ 0 (
    echo    ✓ 端口 8081 被占用
    echo    详细信息:
    netstat -ano | findstr ":8081"
) else (
    echo    ✗ 端口 8081 未被占用
)

echo.

REM 检查8191端口（后端）
echo [2/3] 检查后端端口 8191...
netstat -ano | findstr ":8191" >nul
if %errorlevel% equ 0 (
    echo    ✓ 端口 8191 被占用
    echo    详细信息:
    netstat -ano | findstr ":8191"
) else (
    echo    ✗ 端口 8191 未被占用
)

echo.

REM 检查Node.js进程
echo [3/3] 检查Node.js进程...
tasklist /FI "IMAGENAME eq node.exe" 2>NUL | find /I "node.exe" >NUL
if %errorlevel% equ 0 (
    echo    ✓ 发现Node.js进程
    echo    进程信息:
    tasklist /FI "IMAGENAME eq node.exe"
) else (
    echo    ✗ 未发现Node.js进程
)

echo.
echo ========================================
echo 检查完成！
echo ========================================
echo.

REM 提供清理建议
if exist "node_modules\.cache" (
    echo 发现缓存文件夹: node_modules\.cache
    echo 建议清理缓存以解决代理配置问题
    echo.
    echo 清理命令:
    echo   rmdir /s /q "node_modules\.cache"
    echo.
)

echo 如果发现端口被占用，可以使用以下命令强制释放:
echo   taskkill /F /PID <进程ID>
echo.
echo 按任意键退出...
pause >nul
