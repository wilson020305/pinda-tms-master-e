@echo off
chcp 65001 >nul
title 修复前端代理配置
color 0A

echo ========================================
echo    修复前端代理配置
echo ========================================
echo.

echo 正在备份原始配置文件...
copy vue.config.js vue.config.js.backup

echo 正在应用测试配置...
copy vue.config.test.js vue.config.js

echo.
echo 代理配置已修复！
echo.
echo 新配置内容:
echo   - 前端端口: 8080
echo   - 代理规则: /api -> http://localhost:8191/tms-api
echo   - 简化配置，移除复杂选项
echo.

echo 现在请重新启动前端服务:
echo   1. 停止当前前端服务 (Ctrl+C)
echo   2. 重新运行: npm run dev
echo   3. 测试连接: http://localhost:8080/test-connection.html
echo.

pause
