@echo off
title TMS后端服务启动 (端口8191)
color 0B

echo ========================================
echo        TMS后端服务启动 (端口8191)
echo ========================================
echo.

echo 📋 当前配置:
echo   后端端口: 8191
echo   Context Path: /tms-api
echo   数据库: localhost:3306
echo   Redis: localhost:6379
echo.

echo 🔧 检查端口占用情况...
netstat -ano | findstr :8191
if %errorlevel% equ 0 (
    echo ⚠️  检测到端口8191占用，尝试自动结束占用进程...
    for /f "tokens=5" %%a in ('netstat -ano ^| findstr :8191') do taskkill /F /PID %%a >nul 2>&1
    timeout /t 1 >nul
    netstat -ano | findstr :8191 >nul
    if %errorlevel% equ 0 (
        echo ❌ 自动释放端口失败，请手动结束占用进程
        pause
        exit /b 1
    )
) else (
    echo ✅ 端口8191可用
)

echo.
echo 🔧 检查数据库连接...
echo 正在检查MySQL服务...
netstat -ano | findstr :3306
if %errorlevel% equ 0 (
    echo ✅ MySQL服务运行正常 (端口3306)
) else (
    echo ❌ MySQL服务未启动 (端口3306)
    echo    请先启动MySQL服务
    pause
    exit /b 1
)

echo.
echo 🔧 检查Redis连接...
echo 正在检查Redis服务...
netstat -ano | findstr :6379
if %errorlevel% equ 0 (
    echo ✅ Redis服务运行正常 (端口6379)
) else (
    echo ⚠️  Redis服务未启动 (端口6379)
    echo    后端服务可能无法正常启动
)

echo.
echo 🚀 启动后端服务 (端口8191)...
echo.

cd /d "%~dp0"

echo 📁 当前目录: %CD%
echo 🔧 使用配置文件: application.yml
echo 🌐 后端地址: http://localhost:8191
echo 🔗 API路径: http://localhost:8191/tms-api
echo.

echo 正在启动后端服务...
set "JAR_PATH=target\pd-aggregation.jar"
if not exist "%JAR_PATH%" set "JAR_PATH=target\pd-aggregation-1.0.0-SNAPSHOT.jar"
where mvn >nul 2>&1
if %errorlevel% equ 0 (
    mvn spring-boot:run -Dspring-boot.run.profiles=local
    if %errorlevel% neq 0 (
        if not exist "%JAR_PATH%" (
            echo ❌ Maven 启动失败，且未找到 Jar: %JAR_PATH%
            pause
            exit /b 1
        )
        echo ⚠️  Maven 启动失败，改为 Jar 直接启动: %JAR_PATH%
        java -jar "%JAR_PATH%" --spring.profiles.active=local
    )
) else (
    where java >nul 2>&1
    if %errorlevel% neq 0 (
        echo ❌ Maven 不可用且 Java 未安装或不在 PATH
        pause
        exit /b 1
    )
    if not exist "%JAR_PATH%" (
        echo ❌ Maven 不可用且未找到 Jar: %JAR_PATH%
        pause
        exit /b 1
    )
    echo ⚠️  Maven 不可用，改为 Jar 直接启动: %JAR_PATH%
    java -jar "%JAR_PATH%" --spring.profiles.active=local
)

pause
