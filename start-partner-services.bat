@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo ===============================================
echo   启动合作伙伴列表相关的全部微服务
echo ===============================================
echo.

set "projectRoot=D:\pinda-tms-master-e\pinda-tms-master-e"
set "logDir=!projectRoot!\logs\partner-services"

if not exist "!logDir!" (
    mkdir "!logDir!"
)

echo [检查] 检查必要的基础服务...
echo.

REM 检查 MySQL
netstat -ano 2>nul | findstr ":3306" >nul 2>&1
if !errorlevel! equ 0 (
    echo [√] MySQL 已启动 (端口 3306)
) else (
    echo [×] MySQL 未启动 (端口 3306)
    echo     请先启动 MySQL 服务
)

REM 检查 Redis
netstat -ano 2>nul | findstr ":6379" >nul 2>&1
if !errorlevel! equ 0 (
    echo [√] Redis 已启动 (端口 6379)
) else (
    echo [×] Redis 未启动 (端口 6379)
    echo     请先启动 Redis 服务
)

echo.
set /p choice="是否继续启动微服务? (Y/N): "
if /i "!choice!" neq "Y" (
    echo [取消] 启动已取消
    pause
    exit /b 0
)

echo.
echo [启动] 开始启动微服务...
echo.

REM 1. 启动 pd-base
echo [1/4] 启动 pd-base 基础服务...
start "pd-base" cmd /k "cd /d "!projectRoot!\pd-base" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 3 /nobreak >nul 2>&1

REM 2. 启动 pd-aggregation
echo [2/4] 启动 pd-aggregation 聚合服务 (端口 8191)...
start "pd-aggregation" cmd /k "cd /d "!projectRoot!\pd-aggregation" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 3 /nobreak >nul 2>&1

REM 3. 启动 pd-partner
echo [3/4] 启动 pd-partner 合作伙伴服务 (端口 8211)...
start "pd-partner" cmd /k "cd /d "!projectRoot!\pd-partner" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 3 /nobreak >nul 2>&1

REM 4. 启动前端服务
echo [4/4] 启动 pd-admin-ui 前端服务 (端口 8080)...
start "pd-admin-ui" cmd /k "cd /d "!projectRoot!\pd-admin-ui" && npm run serve"

echo.
echo ===============================================
echo   所有服务启动中...
echo ===============================================
echo.
echo 请等待 30-60 秒让所有服务完全启动
echo.
echo 启动的服务:
echo   • pd-base (基础服务)
echo   • pd-aggregation (聚合服务) - 端口 8191
echo   • pd-partner (合作伙伴服务) - 端口 8211
echo   • pd-admin-ui (前端服务) - 端口 8080
echo.
echo 访问地址:
echo   • 合作伙伴列表: http://localhost:8080/#/partner/list
echo   • 前端首页: http://localhost:8080
echo   • 聚合服务: http://localhost:8191
echo   • 合作伙伴API: http://localhost:8211/partner-api
echo.
echo 日志文件位置: !logDir!
echo.
pause
