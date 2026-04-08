@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

echo ===============================================
echo   修复 pd-aggregation 启动失败
echo ===============================================
echo.

set "projectRoot=D:\pinda-tms-master-e\pinda-tms-master-e"
set "aggregationDir=%projectRoot%\pd-aggregation"
set "configFile=%aggregationDir%\src\main\resources\application.yml"

echo [检查] 检查 pd-aggregation 配置...
echo.

REM 检查 Redis
echo [检查] 检查 Redis 连接...
netstat -ano | findstr ":6379" >nul 2>&1
if !errorlevel! equ 0 (
    echo [√] Redis 已启动 (localhost:6379)
) else (
    echo [×] Redis 未启动 (localhost:6379)
    echo     请先启动 Redis 服务
    echo.
    set /p choice="是否继续? (Y/N): "
    if /i "!choice!" neq "Y" (
        exit /b 0
    )
)

echo.
echo [修复] 修复 pd-aggregation 配置...

REM 检查配置文件并修复
if exist "!configFile!" (
    echo [发现] 检查 Redis 地址配置...
    
    REM 使用 PowerShell 进行文本替换
    powershell -Command "(Get-Content '!configFile!' -Raw) -replace 'host: 192\.168\.0\.188', 'host: localhost' | Set-Content '!configFile!' -Encoding UTF8"
    
    echo [√] Redis 地址已修改为 localhost
) else (
    echo [×] 配置文件不存在: !configFile!
    pause
    exit /b 1
)

echo.
echo [清理] 清理 Maven 缓存...
if exist "!aggregationDir!\target" (
    rmdir /s /q "!aggregationDir!\target"
    echo [√] 已清理 target 目录
)

echo.
echo ===============================================
echo   修复完成！
echo ===============================================
echo.
echo 现在可以重新启动 pd-aggregation 服务:
echo   cd %aggregationDir%
echo   mvn.cmd spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true
echo.
echo 或使用启动脚本:
echo   start-partner-services.bat
echo.
pause
