@echo off
chcp 65001 >nul
echo ========================================
echo 启动前端 - 忽略ESLint错误
echo ========================================
echo.

echo 正在启动前端开发服务器...
echo 注意：此模式会忽略ESLint错误，仅用于开发测试
echo.

set ESLINT_NO_DEV_ERRORS=true
npm run dev

pause
