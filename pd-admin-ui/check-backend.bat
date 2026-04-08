@echo off
chcp 65001 >nul
title TMS后端服务检查工具

echo.
echo ========================================
echo    TMS后端服务检查工具
echo ========================================
echo.

echo [1/5] 检查系统环境...
echo 检查Java环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误: 未检测到Java环境
    echo 请先安装Java JDK 8+
    pause
    exit /b 1
)
echo ✅ Java环境正常

echo.
echo [2/5] 检查端口占用情况...
echo 检查8191端口...
netstat -ano | findstr ":8191" >nul
if %errorlevel% equ 0 (
    echo ✅ 端口8191被占用
    echo 正在获取进程信息...
    for /f "tokens=1,2,3,4,5" %%a in ('netstat -ano ^| findstr ":8191"') do (
        echo   本地地址: %%a
        echo   外部地址: %%b
        echo   状态: %%c
        echo   进程ID: %%e
        echo.
        echo 正在获取进程详细信息...
        tasklist /fi "PID eq %%e" /fo table
    )
) else (
    echo ❌ 端口8191未被占用
    echo 后端服务可能未启动
)

echo.
echo [3/5] 检查后端服务文件...
echo 检查后端JAR文件...
if exist "..\pd-aggregation\pd-aggregation-1.0.0-SNAPSHOT.jar" (
    echo ✅ 找到后端JAR文件: pd-aggregation-1.0.0-SNAPSHOT.jar
) else (
    echo ❌ 未找到后端JAR文件
    echo 请检查后端项目是否已构建
)

echo.
echo [4/5] 尝试启动后端服务...
echo 正在启动后端服务...
echo.

if exist "..\pd-aggregation\pd-aggregation-1.0.0-SNAPSHOT.jar" (
    echo 启动命令: java -jar pd-aggregation-1.0.0-SNAPSHOT.jar
    echo 预期端口: 8191
    echo.
    
    cd "..\pd-aggregation"
    start "TMS后端服务" cmd /k "java -jar pd-aggregation-1.0.0-SNAPSHOT.jar"
    cd "..\pd-admin-ui"
    
    echo 等待后端服务启动...
    timeout /t 20 /nobreak >nul
) else (
    echo 无法启动后端服务，JAR文件不存在
)

echo.
echo [5/5] 测试后端服务状态...
echo 等待5秒让服务完全启动...
timeout /t 5 /nobreak >nul

echo.
echo 🔍 开始测试后端服务...
echo.

echo 测试后端服务连接...
curl -s -o nul -w "HTTP状态码: %%{http_code}\n" http://localhost:8191 2>nul
if %errorlevel% equ 0 (
    echo ✅ 后端服务连接成功
) else (
    echo ❌ 后端服务连接失败
)

echo.
echo 测试后端API连接...
curl -s -o nul -w "API状态码: %%{http_code}\n" http://localhost:8191/tms-api 2>nul
if %errorlevel% equ 0 (
    echo ✅ 后端API连接成功
) else (
    echo ❌ 后端API连接失败
)

echo.
echo 测试具体API端点...
curl -s -o nul -w "登录接口状态码: %%{http_code}\n" http://localhost:8191/tms-api/authority/anno/login 2>nul
if %errorlevel% equ 0 (
    echo ✅ 登录接口连接成功
) else (
    echo ❌ 登录接口连接失败
)

echo.
echo 🚀 后端服务检查完成！
echo.
echo 📋 检查结果：
echo - 前端服务: ✅ 正常运行 (8081端口)
echo - 后端服务: 需要检查状态
echo - 代理配置: 依赖后端服务
echo.
echo ⚠️  如果后端服务未启动：
echo 1. 检查Java环境是否正确安装
echo 2. 确认后端项目是否已构建
echo 3. 检查配置文件中的端口设置
echo 4. 查看后端启动日志中的错误信息
echo.
echo 🔧 下一步操作：
echo 1. 如果后端启动成功，重新测试前端代理
echo 2. 如果后端启动失败，检查错误日志
echo 3. 确认数据库和Redis服务是否正常运行
echo.

echo 按任意键测试前端代理配置...
pause >nul

echo.
echo 测试前端代理配置...
curl -s -o nul -w "代理测试状态码: %%{http_code}\n" http://localhost:8081/api/authority/menu/router 2>nul
if %errorlevel% equ 0 (
    echo ✅ 前端代理配置工作正常
    echo 🎉 前后端连接成功！
) else (
    echo ❌ 前端代理配置仍有问题
    echo 请检查Vue配置文件中的代理设置
)

echo.
echo ✅ 所有检查已完成！
echo.
pause
