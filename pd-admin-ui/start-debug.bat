@echo off
echo ========================================
echo TMS前端调试启动脚本
echo ========================================
echo.

echo 正在检查环境...
echo.

REM 检查Node.js
echo [1/3] 检查Node.js...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo    ✗ Node.js未安装或不在PATH中
    echo    请先安装Node.js: https://nodejs.org/
    pause
    exit /b 1
) else (
    for /f "tokens=*" %%i in ('node --version') do echo    ✓ Node.js版本: %%i
)

REM 检查npm
echo [2/3] 检查npm...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo    ✗ npm不可用
    pause
    exit /b 1
) else (
    for /f "tokens=*" %%i in ('npm --version') do echo    ✓ npm版本: %%i
)

REM 检查依赖
echo [3/3] 检查依赖包...
if not exist "node_modules" (
    echo    正在安装依赖包...
    npm install
    if %errorlevel% neq 0 (
        echo    ✗ 依赖包安装失败
        pause
        exit /b 1
    )
    echo    ✓ 依赖包安装完成
) else (
    echo    ✓ 依赖包已存在
)

echo.
echo ========================================
echo 环境检查完成，开始启动服务...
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

REM 启动开发服务器
npm run dev

pause
