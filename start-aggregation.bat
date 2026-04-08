@echo off
echo ===============================================
echo        启动 TMS Aggregation Service
echo ===============================================

REM 设置编码
chcp 65001

REM 切换到项目目录
cd /d "%~dp0"

echo [INFO] 启动 pd-aggregation 服务...
echo [INFO] 端口: 8191
echo [INFO] 应用: pd-aggregation
set "JAR_PATH=target\pd-aggregation.jar"
if not exist "%JAR_PATH%" set "JAR_PATH=target\pd-aggregation-1.0.0-SNAPSHOT.jar"
for /f "tokens=5" %%a in ('netstat -ano ^| findstr :8191') do taskkill /F /PID %%a >nul 2>&1

REM 进入pd-aggregation目录
cd pd-aggregation

REM 检查Maven是否可用
where mvn >nul 2>&1
if %errorlevel% equ 0 (
    echo [INFO] 检测到 Maven，执行编译并启动...
    call mvn clean compile -DskipTests
    if %errorlevel% neq 0 (
        echo [ERROR] 项目编译失败
        pause
        exit /b 1
    )
    echo [INFO] 编译完成，启动服务...
    echo [INFO] 服务将在 http://localhost:8191 启动
    echo [INFO] 按 Ctrl+C 停止服务
    echo.
    call mvn spring-boot:run -Dspring-boot.run.profiles=local
    if %errorlevel% neq 0 (
        if exist "%JAR_PATH%" (
            echo [WARN] Maven 启动失败，回退到 Jar 启动: %JAR_PATH%
            java -jar "%JAR_PATH%" --spring.profiles.active=local
        )
    )
    pause
    exit /b %errorlevel%
)

where java >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Maven 不可用，且 Java 未安装或不在 PATH 中
    echo [INFO] 请安装 Maven 或将 Java 加入 PATH
    pause
    exit /b 1
)

if not exist "%JAR_PATH%" (
    echo [ERROR] Maven 不可用且未找到可运行的 Jar 文件: %JAR_PATH%
    echo [INFO] 请先在可用 Maven 环境构建 pd-aggregation
    pause
    exit /b 1
)

echo [WARN] Maven 不可用，使用 Jar 直接启动: %JAR_PATH%
echo [INFO] 服务将在 http://localhost:8191 启动
echo [INFO] 按 Ctrl+C 停止服务
echo.
java -jar "%JAR_PATH%" --spring.profiles.active=local
pause
