@echo off
echo ===============================================
echo   启动合作伙伴列表微服务
echo ===============================================
echo.
echo 请确保已启动: MySQL, Redis, Nacos
echo.
pause

set root=D:\pinda-tms-master-e\pinda-tms-master-e

echo 启动 pd-base...
start "pd-base" cmd /k "cd /d %root%\pd-base && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 10

echo 启动 pd-aggregation...
start "pd-aggregation" cmd /k "cd /d %root%\pd-aggregation && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 10

echo 启动 pd-partner...
start "pd-partner" cmd /k "cd /d %root%\pd-partner && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 10

echo 启动 pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run serve"

echo.
echo 所有服务已启动！
echo 访问: http://localhost:3000/#/partner/list
echo.
pause
