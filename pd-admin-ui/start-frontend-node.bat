@echo off
title 启动品达TMS前端服务器 (Node.js版本)
color 0B

echo ========================================
echo    启动品达TMS前端服务器 (Node.js版本)
echo ========================================
echo.

echo 正在检查Node.js环境...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 未检测到Node.js环境
    echo.
    echo 请先安装Node.js，然后重新运行此脚本
    echo 下载地址: https://nodejs.org/
    echo.
    echo 或者使用Python版本: start-frontend-server.bat
    echo.
    pause
    exit /b 1
)

echo ✅ Node.js环境检测成功
node --version

echo.
echo 正在检查http-server...
npx http-server --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 📦 正在安装http-server...
    npm install -g http-server
)

echo.
echo 正在启动前端服务器...
echo.

REM 切换到脚本所在目录
cd /d "%~dp0"

REM 启动http-server
echo 🚀 服务器启动中...
echo 📁 服务目录: %CD%
echo 🌐 服务地址: http://localhost:8080
echo 📄 主页面: http://localhost:8080/index-cdn.html
echo.
echo 💡 提示: 保持此窗口打开，按 Ctrl+C 停止服务器
echo.

npx http-server -p 8080 -o index-cdn.html

pause
