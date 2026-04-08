@echo off
title 启动美观TMS前端
color 0A

echo ========================================
echo        启动美观TMS前端系统
echo ========================================
echo.

echo 🎨 正在启动美观的TMS前端界面...
echo.

echo 📁 前端文件: index-beautiful.html
echo 🌐 服务端口: 3000
echo 🎯 目标: 美观、功能完整、无CDN依赖
echo.

echo 🔍 检查Python是否可用...
python --version >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Python可用，使用Python启动HTTP服务
    echo.
    echo 🚀 启动Python HTTP服务器...
    echo 💡 服务地址: http://localhost:3000/index-beautiful.html
    echo 💡 按 Ctrl+C 停止服务
    echo.
    python -m http.server 3000
) else (
    echo ❌ Python不可用，尝试使用Node.js...
    echo.
    echo 🔍 检查Node.js是否可用...
    node --version >nul 2>&1
    if %errorlevel% equ 0 (
        echo ✅ Node.js可用，使用http-server启动
        echo.
        echo 🚀 启动http-server...
        echo 💡 服务地址: http://localhost:3000/index-beautiful.html
        echo 💡 按 Ctrl+C 停止服务
        echo.
        npx http-server . -p 3000 --cors
    ) else (
        echo ❌ 既没有Python也没有Node.js
        echo.
        echo 💡 请安装以下任一工具:
        echo    1. Python: https://www.python.org/downloads/
        echo    2. Node.js: https://nodejs.org/
        echo.
        echo 💡 或者直接双击 index-beautiful.html 文件
        echo.
        pause
        exit /b 1
    )
)

pause
