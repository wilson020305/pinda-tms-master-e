@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo ===============================================
echo   快速诊断和启动合作伙伴列表微服务
echo ===============================================
echo.

set "projectRoot=D:\pinda-tms-master-e\pinda-tms-master-e"

echo [诊断] 检查系统环境...
echo.

REM 检查 MySQL
echo [检查] MySQL (端口 3306)...
netstat -ano 2>nul | findstr ":3306" >nul 2>&1
if !errorlevel! equ 0 (
    echo   [√] MySQL 已启动
) else (
    echo   [×] MySQL 未启动 - 请先启动 MySQL
)

REM 检查 Redis
echo [检查] Redis (端口 6379)...
netstat -ano 2>nul | findstr ":6379" >nul 2>&1
if !errorlevel! equ 0 (
    echo   [√] Redis 已启动
) else (
    echo   [×] Redis 未启动 - 请先启动 Redis
)

REM 检查 Maven
echo [检查] Maven...
mvn -version >nul 2>&1
if !errorlevel! equ 0 (
    echo   [√] Maven 已安装
) else (
    echo   [×] Maven 未安装或不在 PATH 中
)

REM 检查 Node.js
echo [检查] Node.js...
node -v >nul 2>&1
if !errorlevel! equ 0 (
    echo   [√] Node.js 已安装
) else (
    echo   [×] Node.js 未安装或不在 PATH 中
)

echo.
echo [诊断] 检查端口占用...
echo.

REM 检查端口占用
for %%P in (8185 8191 8211 8080) do (
    netstat -ano 2>nul | findstr ":%%P" >nul 2>&1
    if !errorlevel! equ 0 (
        echo   [×] 端口 %%P 被占用
    ) else (
        echo   [√] 端口 %%P 可用
    )
)

echo.
set /p choice="是否继续启动微服务? (Y/N): "
if /i "!choice!" neq "Y" (
    echo [取消] 启动已取消
    pause
    exit /b 0
)

echo.
echo ===============================================
echo   启动微服务
echo ===============================================
echo.

REM 启动 pd-base
echo [1/4] 启动 pd-base 基础服务...
start "pd-base" cmd /k "cd /d "!projectRoot!\pd-base" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 5 /nobreak >nul 2>&1

REM 启动 pd-aggregation
echo [2/4] 启动 pd-aggregation 聚合服务 (端口 8191)...
start "pd-aggregation" cmd /k "cd /d "!projectRoot!\pd-aggregation" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 5 /nobreak >nul 2>&1

REM 启动 pd-partner
echo [3/4] 启动 pd-partner 合作伙伴服务 (端口 8211)...
start "pd-partner" cmd /k "cd /d "!projectRoot!\pd-partner" && mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 5 /nobreak >nul 2>&1

REM 启动前端
echo [4/4] 启动 pd-admin-ui 前端服务 (端口 8080)...
start "pd-admin-ui" cmd /k "cd /d "!projectRoot!\pd-admin-ui" && npm run serve"

echo.
echo ===============================================
echo   所有服务启动中...
echo ===============================================
echo.
echo 请等待 30-60 秒让所有服务完全启动
echo.
echo 访问地址:
echo   • 合作伙伴列表: http://localhost:8080/#/partner/list
echo   • 前端首页: http://localhost:8080
echo   • 聚合服务: http://localhost:8191/tms-api
echo   • 合作伙伴API: http://localhost:8211/partner-api
echo.
echo 日志位置: !projectRoot!\logs\partner-services\
echo.
pause
