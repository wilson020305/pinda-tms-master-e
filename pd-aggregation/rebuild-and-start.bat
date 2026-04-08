@echo off
title 重新构建并启动TMS后端服务
color 0E

echo ========================================
echo       重新构建并启动TMS后端服务
echo ========================================
echo.

echo 🔧 检测到的修复内容:
echo   1. 添加了Spring Boot Actuator依赖
echo   2. 创建了TestController测试端点
echo   3. 修复了端口配置问题
echo.

echo 🚀 开始重新构建项目...
echo.

cd /d "%~dp0"

echo 📁 当前目录: %CD%
echo 🔧 清理之前的构建...
mvn clean

echo.
echo 🔧 重新编译项目...
mvn compile

echo.
echo 🔧 打包项目...
mvn package -DskipTests

echo.
echo ✅ 构建完成，开始启动服务...
echo.

echo 🚀 启动后端服务 (端口8191)...
echo 使用配置文件: application-local.yml
echo 后端地址: http://localhost:8191
echo API路径: http://localhost:8191/tms-api
echo.

echo 📋 测试端点:
echo   - 健康检查: http://localhost:8191/tms-api/test/health
echo   - 简单测试: http://localhost:8191/tms-api/test/ping
echo   - 系统信息: http://localhost:8191/tms-api/test/info
echo.

echo 🧪 启动后可以测试:
echo   1. 直接访问后端: http://localhost:8191/tms-api/test/health
echo   2. 通过前端代理: http://localhost:8080/api/test/health
echo.

mvn spring-boot:run -Dspring-boot.run.profiles=local

pause
