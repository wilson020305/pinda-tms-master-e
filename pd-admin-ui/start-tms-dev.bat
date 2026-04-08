@echo off
echo.
echo [信息] 启动品达TMS前端开发服务器...
echo.

%~d0
cd %~dp0

echo [信息] 当前目录: %CD%
echo [信息] 检查Node.js环境...

node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到Node.js，请先安装Node.js
    pause
    exit /b 1
)

echo [信息] Node.js版本: 
node --version

echo [信息] 检查npm环境...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到npm，请先安装npm
    pause
    exit /b 1
)

echo [信息] npm版本:
npm --version

echo [信息] 检查依赖是否安装...
if not exist "node_modules" (
    echo [信息] 首次运行，正在安装依赖...
    npm install
    if %errorlevel% neq 0 (
        echo [错误] 依赖安装失败
        pause
        exit /b 1
    )
)

echo [信息] 启动开发服务器...
echo [信息] 前端地址: http://localhost:3000
echo [信息] 后端代理: http://localhost:8191
echo.
echo [提示] 按 Ctrl+C 停止服务器
echo.

npm run dev

pause
