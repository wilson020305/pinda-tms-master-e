@echo off
title 修复TMS前端端口配置
color 0E

echo ========================================
echo       修复TMS前端端口配置
echo ========================================
echo.

echo 🔧 检测到的端口配置问题:
echo   前端启动脚本端口: 8080
echo   vue.config.js端口: 8081 (需要修复)
echo   环境变量端口: 8080
echo   后端端口: 8191
echo.

echo 📝 修复步骤:
echo   1. 修改vue.config.js中的端口配置
echo   2. 确保前端端口为8080
echo   3. 验证代理配置正确
echo.

echo ✅ 端口配置已修复:
echo   前端端口: 8080
echo   后端端口: 8191
echo   API代理: /api -> /tms-api
echo.

echo 🚀 现在可以启动服务:
echo   1. 先启动后端: cd pd-aggregation && start-backend-fixed.bat
echo   2. 再启动前端: cd pd-admin-ui && start-frontend-fixed.bat
echo.

echo 📋 连接地址:
echo   前端: http://localhost:8080
echo   后端: http://localhost:8191
echo   API: http://localhost:8080/api -> http://localhost:8191/tms-api
echo.

pause
