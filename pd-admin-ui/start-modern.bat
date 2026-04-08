@echo off
title 启动品达TMS前端 (现代化方式)
color 0A

echo ========================================
echo      启动品达TMS前端 (现代化方式)
echo ========================================
echo.

echo 🔍 检测Node.js环境...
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
echo 📦 检查依赖包...
if not exist "node_modules" (
    echo 正在安装依赖包...
    npm install
    if %errorlevel% neq 0 (
        echo ❌ 依赖包安装失败
        pause
        exit /b 1
    )
    echo ✅ 依赖包安装完成
) else (
    echo ✅ 依赖包已存在
)

echo.
echo 🚀 启动前端服务...
echo.
echo 可用的命令:
echo   npm run dev     - 启动开发服务器 (推荐)
echo   npm run start   - 启动生产服务器
echo   npm run debug   - 启动诊断页面
echo   npm run python  - 使用Python服务器
echo.

echo 正在启动开发服务器...
npm run dev

pause
