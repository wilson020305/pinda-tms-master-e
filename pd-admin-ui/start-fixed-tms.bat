@echo off
echo ========================================
echo TMS前端启动脚本 - 修复版本
echo ========================================
echo.
echo 正在启动TMS前端服务...
echo 端口: 8081
echo 代理: /api -> http://localhost:8191/tms-api
echo.

REM 检查Node.js是否安装
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到Node.js，请先安装Node.js
    pause
    exit /b 1
)

REM 检查npm是否可用
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: npm不可用，请检查Node.js安装
    pause
    exit /b 1
)

echo 检查依赖包...
if not exist "node_modules" (
    echo 正在安装依赖包...
    npm install
    if %errorlevel% neq 0 (
        echo 错误: 依赖包安装失败
        pause
        exit /b 1
    )
)

echo.
echo 启动开发服务器...
echo 前端地址: http://localhost:8081
echo 后端地址: http://localhost:8191
echo.
echo 按 Ctrl+C 停止服务
echo.

npm run dev

pause
