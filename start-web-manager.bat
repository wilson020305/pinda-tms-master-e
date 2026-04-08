@echo off
echo ===============================================
echo        启动 TMS Web Manager Service
echo ===============================================

REM 设置编码
chcp 65001

REM 切换到项目目录
cd /d "%~dp0"

echo [INFO] 启动 pd-web-manager 服务...
echo [INFO] 端口: 8161
echo [INFO] 应用: pd-web-manager

REM 进入pd-web-manager目录
cd pd-web\pd-web-manager

REM 检查Maven是否可用
where mvn >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Maven 未安装或不在PATH中
    echo [INFO] 请安装Maven或配置环境变量
    pause
    exit /b 1
)

REM 跳过测试编译项目
echo [INFO] 编译项目中...
call mvn clean compile -DskipTests

if %errorlevel% neq 0 (
    echo [ERROR] 项目编译失败
    pause
    exit /b 1
)

echo [INFO] 编译完成，启动服务...
echo [INFO] 服务将在 http://localhost:8161 启动
echo [INFO] 健康检查: http://localhost:8161/test/health
echo [INFO] Feign测试: http://localhost:8161/test/feign
echo [INFO] 按 Ctrl+C 停止服务
echo.

REM 使用local配置启动服务
call mvn spring-boot:run -Dspring-boot.run.profiles=local

pause
