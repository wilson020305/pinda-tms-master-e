@echo off
title 启动品达TMS前端 (智能端口选择)
color 0E

echo ========================================
echo    启动品达TMS前端 (智能端口选择)
echo ========================================
echo.

echo 📁 当前目录: %CD%
echo.

echo 🔍 检查必要文件...
if not exist "index-cdn.html" (
    echo ❌ 找不到 index-cdn.html 文件
    echo 请确保在正确的目录运行此脚本
    pause
    exit /b 1
)

echo ✅ index-cdn.html 文件存在
echo.

echo 🔍 检查端口可用性...
set PORT=3000

:check_port
netstat -ano | findstr :%PORT% >nul
if %errorlevel% equ 0 (
    echo ⚠️  端口 %PORT% 被占用，尝试下一个端口...
    set /a PORT+=1
    if %PORT% gtr 3010 (
        echo ❌ 无法找到可用端口，请手动关闭占用端口的程序
        pause
        exit /b 1
    )
    goto check_port
)

echo ✅ 端口 %PORT% 可用
echo.

echo 🚀 启动HTTP服务器...
echo 服务器地址: http://localhost:%PORT%
echo 主页面: http://localhost:%PORT%/index-cdn.html
echo.
echo 💡 提示: 保持此窗口打开，按 Ctrl+C 停止服务器
echo.

REM 使用找到的可用端口，明确指定根目录，启用CORS
npx http-server . -p %PORT% -o index-cdn.html -c-1 --cors

pause
