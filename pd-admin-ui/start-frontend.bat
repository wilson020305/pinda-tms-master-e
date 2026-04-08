@echo off
title 启动品达TMS前端服务
color 0E

echo ========================================
echo        启动品达TMS前端服务
echo ========================================
echo.

echo 🔍 正在检测可用的运行环境...
echo.

REM 检测Python环境
python --version >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ 检测到Python环境
    set PYTHON_AVAILABLE=1
) else (
    echo ❌ 未检测到Python环境
    set PYTHON_AVAILABLE=0
)

REM 检测Node.js环境
node --version >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ 检测到Node.js环境
    set NODE_AVAILABLE=1
) else (
    echo ❌ 未检测到Node.js环境
    set NODE_AVAILABLE=0
)

echo.
echo 📋 可用的启动方式:
if %PYTHON_AVAILABLE% equ 1 (
    echo   1. Python HTTP服务器 (推荐)
)
if %NODE_AVAILABLE% equ 1 (
    echo   2. Node.js http-server
)
if %PYTHON_AVAILABLE% equ 0 if %NODE_AVAILABLE% equ 0 (
    echo   ❌ 未检测到可用的运行环境
    echo.
    echo 请安装以下任一环境:
    echo   - Python 3.x: https://www.python.org/downloads/
    echo   - Node.js: https://nodejs.org/
    echo.
    pause
    exit /b 1
)

echo.
echo 💡 选择启动方式:
if %PYTHON_AVAILABLE% equ 1 (
    echo   输入 1 使用Python (推荐)
)
if %NODE_AVAILABLE% equ 1 (
    echo   输入 2 使用Node.js
)
echo   输入 0 退出

set /p choice="请选择 (默认使用Python): "

if "%choice%"=="0" (
    echo 退出启动...
    pause
    exit /b 0
)

if "%choice%"=="2" if %NODE_AVAILABLE% equ 1 (
    echo.
    echo 🚀 使用Node.js启动前端服务...
    call start-frontend-node.bat
    goto :end
)

if "%choice%"=="1" if %PYTHON_AVAILABLE% equ 1 (
    echo.
    echo 🚀 使用Python启动前端服务...
    call start-frontend-server.bat
    goto :end
)

REM 默认使用Python
if %PYTHON_AVAILABLE% equ 1 (
    echo.
    echo 🚀 使用Python启动前端服务 (默认)...
    call start-frontend-server.bat
    goto :end
)

REM 如果Python不可用，尝试Node.js
if %NODE_AVAILABLE% equ 1 (
    echo.
    echo 🚀 使用Node.js启动前端服务...
    call start-frontend-node.bat
    goto :end
)

:end
echo.
echo 启动完成！
pause
