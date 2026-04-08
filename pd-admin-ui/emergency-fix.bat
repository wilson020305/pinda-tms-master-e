@echo off
chcp 65001 >nul
title TMS前端紧急修复工具

echo.
echo ========================================
echo    TMS前端紧急修复工具
echo ========================================
echo.

echo [1/6] 检查系统环境...
echo 检查Node.js版本...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误: 未检测到Node.js
    echo 请先安装Node.js: https://nodejs.org/
    pause
    exit /b 1
)
echo ✅ Node.js已安装

echo 检查npm版本...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误: 未检测到npm
    pause
    exit /b 1
)
echo ✅ npm已安装

echo.
echo [2/6] 检查端口占用情况...
echo 检查8081端口...
netstat -ano | findstr ":8081" >nul
if %errorlevel% equ 0 (
    echo ⚠️  警告: 8081端口已被占用
    echo 正在清理端口占用...
    for /f "tokens=5" %%a in ('netstat -ano ^| findstr ":8081"') do (
        echo 终止进程: %%a
        taskkill /f /pid %%a >nul 2>&1
    )
    echo ✅ 端口8081已清理
) else (
    echo ✅ 端口8081可用
)

echo 检查8191端口...
netstat -ano | findstr ":8191" >nul
if %errorlevel% equ 0 (
    echo ✅ 后端服务在8191端口运行
) else (
    echo ⚠️  警告: 后端服务未在8191端口运行
    echo 请确保后端服务已启动
)

echo.
echo [3/6] 检查项目依赖...
echo 检查node_modules目录...
if not exist "node_modules" (
    echo ❌ 错误: node_modules目录不存在
    echo 正在安装依赖...
    npm install
    if %errorlevel% neq 0 (
        echo ❌ 依赖安装失败
        pause
        exit /b 1
    )
    echo ✅ 依赖安装完成
) else (
    echo ✅ node_modules目录存在
)

echo.
echo [4/6] 检查配置文件...
echo 检查vue.config.js...
if not exist "vue.config.js" (
    echo ❌ 错误: vue.config.js不存在
    pause
    exit /b 1
)
echo ✅ vue.config.js存在

echo 检查package.json...
if not exist "package.json" (
    echo ❌ 错误: package.json不存在
    pause
    exit /b 1
)
echo ✅ package.json存在

echo.
echo [5/6] 启动Vue开发服务器...
echo 正在启动Vue开发服务器...
echo.
echo 启动命令: npm run dev
echo 预期端口: 8081
echo 预期地址: http://localhost:8081
echo.

start "TMS前端服务" cmd /k "npm run dev"

echo.
echo [6/6] 等待服务启动并测试...
echo 等待15秒让服务启动...
timeout /t 15 /nobreak >nul

echo.
echo 🔍 开始测试服务状态...
echo.

echo 测试前端服务连接...
curl -s -o nul -w "HTTP状态码: %%{http_code}\n" http://localhost:8081 2>nul
if %errorlevel% equ 0 (
    echo ✅ 前端服务连接成功
) else (
    echo ❌ 前端服务连接失败
    echo.
    echo 🔧 故障排除建议:
    echo 1. 检查控制台是否有错误信息
    echo 2. 确认npm run dev命令是否正常执行
    echo 3. 检查防火墙设置
    echo 4. 尝试使用不同端口
)

echo.
echo 测试代理配置...
curl -s -o nul -w "代理测试状态码: %%{http_code}\n" http://localhost:8081/api/authority/menu/router 2>nul
if %errorlevel% equ 0 (
    echo ✅ 代理配置工作正常
) else (
    echo ❌ 代理配置可能有问题
)

echo.
echo 🚀 修复完成！
echo.
echo 📋 下一步操作：
echo 1. 检查Vue开发服务器控制台输出
echo 2. 如果仍有问题，查看错误日志
echo 3. 尝试手动访问: http://localhost:8081
echo 4. 使用调试工具: http://localhost:8081/proxy-debug.html
echo.
echo ⚠️  如果问题持续存在：
echo - 检查Node.js版本是否兼容
echo - 尝试删除node_modules并重新安装
echo - 检查防火墙和杀毒软件设置
echo - 尝试使用不同的端口
echo.

echo 按任意键打开前端应用...
pause >nul

start http://localhost:8081

echo.
echo ✅ 所有修复步骤已完成！
echo 如果仍有问题，请查看控制台错误信息
echo.
pause
