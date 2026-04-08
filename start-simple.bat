@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo ===============================================
echo   启动合作伙伴列表微服务 (简化版)
echo ===============================================
echo.

set "projectRoot=D:\pinda-tms-master-e\pinda-tms-master-e"

echo 请确保以下服务已启动:
echo   1. MySQL (端口 3306)
echo   2. Redis (端口 6379)
echo.

set /p choice="是否继续? (Y/N): "
if /i "!choice!" neq "Y" (
    exit /b 0
)

echo.
echo 启动微服务中...
echo.

start "pd-base" cmd /k "cd /d "!projectRoot!\pd-base" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 3 /nobreak >nul 2>&1

start "pd-aggregation" cmd /k "cd /d "!projectRoot!\pd-aggregation" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 3 /nobreak >nul 2>&1

start "pd-partner" cmd /k "cd /d "!projectRoot!\pd-partner" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 3 /nobreak >nul 2>&1

start "pd-admin-ui" cmd /k "cd /d "!projectRoot!\pd-admin-ui" && npm run serve"

echo.
echo 所有服务已启动！
echo.
echo 访问地址: http://localhost:8080/#/partner/list
echo.
pause
