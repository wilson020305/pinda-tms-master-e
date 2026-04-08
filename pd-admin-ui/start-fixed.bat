@echo off
echo 启动TMS系统前端 - 修复版
echo ======================================

echo 检查Node.js环境...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未检测到Node.js环境
    echo 请先安装Node.js: https://nodejs.org/
    pause
    exit /b 1
)

echo 检查http-server...
npx http-server --version >nul 2>&1
if %errorlevel% neq 0 (
    echo 安装http-server...
    npm install -g http-server
)

echo 启动前端服务...
echo 访问地址: http://localhost:9000
echo 修复版页面: http://localhost:9000/index-fixed.html
echo 连接测试: http://localhost:9000/test-connection-simple.html
echo 按 Ctrl+C 停止服务
echo.

npx http-server . -p 9000 -o index-fixed.html -c-1 --cors

pause
