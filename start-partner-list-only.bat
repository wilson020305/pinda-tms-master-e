@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo ===============================================
echo   启动合作伙伴列表 (简化版 - 仅启动必要服务)
echo ===============================================
echo.

set "projectRoot=D:\pinda-tms-master-e\pinda-tms-master-e"

echo 前置条件检查:
echo   1. MySQL 已启动 (端口 3306)
echo   2. Redis 已启动 (端口 6379)
echo   3. Nacos 已启动 (端口 8848)
echo.

set /p choice="是否继续? (Y/N): "
if /i "!choice!" neq "Y" (
    exit /b 0
)

echo.
echo 启动服务中...
echo.

echo [1/3] 启动 pd-base 基础服务...
start "pd-base" cmd /k "cd /d "!projectRoot!\pd-base" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 5 /nobreak >nul 2>&1

echo [2/3] 启动 pd-partner 合作伙伴服务 (端口 8211)...
start "pd-partner" cmd /k "cd /d "!projectRoot!\pd-partner" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 5 /nobreak >nul 2>&1

echo [3/3] 启动 pd-admin-ui 前端服务 (端口 8080)...
start "pd-admin-ui" cmd /k "cd /d "!projectRoot!\pd-admin-ui" && npm run serve"

echo.
echo ===============================================
echo   所有服务已启动！
echo ===============================================
echo.
echo 请等待 30-60 秒让所有服务完全启动
echo.
echo 访问地址:
echo   • 合作伙伴列表: http://localhost:8080/#/partner/list
echo   • 前端首页: http://localhost:8080
echo   • 合作伙伴API: http://localhost:8211/partner-api
echo.
pause
