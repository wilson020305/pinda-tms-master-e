@echo off
chcp 65001 > nul
echo.
echo ====================================================
echo 🚀 TMS运输管理系统 - 服务启动脚本（包含Redis）
echo ====================================================
echo.

echo 📋 启动前检查...
echo - 确保MySQL已启动（端口3306）
echo - 确保Redis已启动（192.168.0.188:6379）
echo.

echo ⏳ 准备启动后端服务...
echo.

echo 1️⃣ 启动聚合服务（pd-aggregation）端口8191
echo.
cd /d "%~dp0pd-aggregation"
echo 当前目录: %cd%
start "聚合服务-8191" cmd /k "echo 启动聚合服务... && mvn spring-boot:run -Dspring-boot.run.profiles=local"

echo.
echo ⏳ 等待聚合服务启动（30秒）...
timeout /t 30 /nobreak > nul

echo.
echo 2️⃣ 启动Web管理服务（pd-web-manager）端口8161
echo.
cd /d "%~dp0pd-web\pd-web-manager"
echo 当前目录: %cd%
start "Web管理服务-8161" cmd /k "echo 启动Web管理服务... && mvn spring-boot:run -Dspring-boot.run.profiles=local"

echo.
echo ⏳ 等待Web管理服务启动（30秒）...
timeout /t 30 /nobreak > nul

echo.
echo ✅ 服务启动完成！
echo.
echo 🔗 测试链接：
echo - 聚合服务健康检查: http://localhost:8191/tms-api/actuator/health
echo - Web管理服务健康检查: http://localhost:8161/test/health
echo - Feign连接测试: http://localhost:8161/test/feign
echo.
echo 📱 前端访问:
echo - 运单管理页面: http://localhost:8080/#/waybill/list
echo.
echo 💡 启动顺序：MySQL → Redis → 聚合服务 → Web管理服务 → 前端
echo.
pause
