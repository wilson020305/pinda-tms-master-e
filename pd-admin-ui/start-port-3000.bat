@echo off
title 启动品达TMS前端 (端口3000)
color 0C

echo ========================================
echo      启动品达TMS前端 (端口3000)
echo ========================================
echo.

echo 📁 当前目录: %CD%
echo.

echo 🔍 检查必要文件...
if not exist "index-cdn.html" (
    echo ❌ 找不到 index-cdn.html 文件
    echo 请确保在正确的目录运行此脚本
    pause
    exit /b 1
)

echo ✅ index-cdn.html 文件存在
echo.

echo 🚀 启动HTTP服务器...
echo 服务器地址: http://localhost:3000
echo 主页面: http://localhost:3000/index-cdn.html
echo.
echo 💡 提示: 保持此窗口打开，按 Ctrl+C 停止服务器
echo.

REM 使用端口3000，明确指定根目录，启用CORS
npx http-server . -p 3000 -o index-cdn.html -c-1 --cors

pause
