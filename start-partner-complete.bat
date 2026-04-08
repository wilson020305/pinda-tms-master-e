@echo off
chcp 65001 >nul 2>&1

echo ===============================================
echo   启动合作伙伴列表微服务
echo ===============================================
echo.

echo 请确保已启动:
echo   1. MySQL (端口 3306)
echo   2. Redis (端口 6379)
echo   3. Nacos (端口 8848)
echo.

set /p go="是否继续? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo 启动服务...
echo.

set root=D:\pinda-tms-master-e\pinda-tms-master-e

echo [1/4] pd-base...
start "pd-base" cmd /k "cd /d %root%\pd-base && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 8 /nobreak

echo [2/4] pd-aggregation...
start "pd-aggregation" cmd /k "cd /d %root%\pd-aggregation && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 8 /nobreak

echo [3/4] pd-partner...
start "pd-partner" cmd /k "cd /d %root%\pd-partner && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 8 /nobreak

echo [4/4] pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run serve"

echo.
echo 所有服务已启动！
echo.
echo 访问: http://localhost:3000/#/partner/list
echo.
pause
