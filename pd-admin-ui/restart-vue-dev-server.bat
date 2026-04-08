@echo off
echo ========================================
echo TMS Vue开发服务器重启脚本
echo ========================================
echo.

echo 正在停止现有的Vue开发服务器...
echo.

REM 查找并停止Vue开发服务器进程
tasklist /FI "IMAGENAME eq node.exe" 2>NUL | find /I "node.exe" >NUL
if %errorlevel% equ 0 (
    echo 发现Node.js进程，正在停止...
    taskkill /F /IM node.exe >NUL 2>&1
    if %errorlevel% equ 0 (
        echo    ✓ Node.js进程已停止
    ) else (
        echo    ⚠️ 无法停止Node.js进程，可能没有权限
    )
) else (
    echo    ℹ️ 未发现Node.js进程
)

echo.
echo 等待进程完全停止...
timeout /t 3 /nobreak >Nul

echo.
echo 正在检查端口占用情况...
netstat -ano | findstr ":8081" >nul
if %errorlevel% equ 0 (
    echo    ⚠️ 端口8081仍被占用，尝试强制释放...
    for /f "tokens=5" %%a in ('netstat -ano ^| findstr ":8081"') do (
        taskkill /F /PID %%a >nul 2>&1
    )
    timeout /t 2 /nobreak >Nul
) else (
    echo    ✓ 端口8081已释放
)

echo.
echo 正在清理临时文件...
if exist "node_modules/.cache" (
    rmdir /s /q "node_modules\.cache" >nul 2>&1
    echo    ✓ 缓存已清理
) else (
    echo    ℹ️ 无需清理缓存
)

echo.
echo ========================================
echo 开始启动Vue开发服务器...
echo ========================================
echo.
echo 前端地址: http://localhost:8081
echo 后端地址: http://localhost:8191
echo 代理配置: /api → http://localhost:8191/tms-api
echo.
echo 请确保后端服务已在8191端口启动
echo.
echo 按 Ctrl+C 停止服务
echo.

REM 启动Vue开发服务器
npm run dev

pause
