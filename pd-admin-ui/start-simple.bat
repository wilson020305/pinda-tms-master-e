@echo off
echo 启动TMS系统 - 简单测试版本
echo ================================

echo 检查Node.js环境...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到Node.js环境
    echo 请先安装Node.js: https://nodejs.org/
    pause
    exit /b 1
)

echo 启动简单测试页面...
echo 访问地址: http://localhost:8080/test-simple.html
echo 按 Ctrl+C 停止服务
echo.

npx http-server . -p 8080 -o test-simple.html -c-1 --cors

pause
