@echo off
title TMS后端服务启动 - Bean冲突已修复
color 0A

echo ========================================
echo       TMS后端服务启动 - Bean冲突已修复
echo ========================================
echo.

echo ✅ 已修复的问题:
echo   1. 删除了重复的TestController类
echo   2. 添加了Spring Boot Actuator依赖
echo   3. 修复了端口配置问题
echo.

echo 🔧 检查端口占用情况...
netstat -ano | findstr :8191
if %errorlevel% equ 0 (
    echo ❌ 端口8191已被占用，请先停止占用该端口的服务
    pause
    exit /b 1
) else (
    echo ✅ 端口8191可用
)

echo.
echo 🔧 检查数据库服务...
netstat -ano | findstr :3306
if %errorlevel% equ 0 (
    echo ✅ MySQL服务运行正常
) else (
    echo ❌ MySQL服务未启动
    echo    请先启动MySQL服务
    pause
    exit /b 1
)

echo.
echo 🚀 启动后端服务 (端口8191)...
echo.

cd /d "%~dp0"

echo 📁 当前目录: %CD%
echo 🔧 使用配置文件: application-local.yml
echo 🌐 后端地址: http://localhost:8191
echo 🔗 API路径: http://localhost:8191/tms-api
echo.

echo 📋 测试端点:
echo   - 健康检查: http://localhost:8191/tms-api/test/health
echo   - 简单测试: http://localhost:8191/tms-api/test/ping
echo   - 系统信息: http://localhost:8191/tms-api/test/info
echo.

echo 正在启动后端服务...
mvn spring-boot:run -Dspring-boot.run.profiles=local

pause
