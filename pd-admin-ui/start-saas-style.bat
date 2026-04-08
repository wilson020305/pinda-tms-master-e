@echo off
echo ========================================
echo TMS前端 - SAAS风格启动脚本
echo ========================================
echo.

echo 检查Node.js环境...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到Node.js环境
    echo 请先安装Node.js: https://nodejs.org/
    pause
    exit /b 1
)

echo 检查npm环境...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到npm环境
    pause
    exit /b 1
)

echo 清理端口占用...
for /f "tokens=5" %%a in ('netstat -aon ^| findstr :8080') do (
    taskkill /f /pid %%a >nul 2>&1
)

echo.
echo 启动前端开发服务器...
echo 前端地址: http://localhost:8080
echo 后端代理: http://localhost:8191
echo.
echo 按 Ctrl+C 停止服务器
echo.

npm run dev

pause
