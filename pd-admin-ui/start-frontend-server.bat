@echo off
title 启动品达TMS前端服务器
color 0A

echo ========================================
echo        启动品达TMS前端服务器
echo ========================================
echo.

echo 正在检查Python环境...
python --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 未检测到Python环境
    echo.
    echo 请先安装Python 3.x，然后重新运行此脚本
    echo 下载地址: https://www.python.org/downloads/
    echo.
    pause
    exit /b 1
)

echo ✅ Python环境检测成功
python --version

echo.
echo 正在启动前端服务器...
echo.

REM 切换到脚本所在目录
cd /d "%~dp0"

REM 启动Python HTTP服务器
python start-frontend-server.py

pause
