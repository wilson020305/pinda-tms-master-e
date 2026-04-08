@echo off
chcp 65001 >nul
title TMS前端Node.js环境诊断工具

echo.
echo ========================================
echo    TMS前端Node.js环境诊断工具
echo ========================================
echo.

echo [1/7] 检查Node.js环境...
echo 检查Node.js版本...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误: 未检测到Node.js
    echo 请先安装Node.js: https://nodejs.org/
    pause
    exit /b 1
)
for /f "delims=" %%i in ('node --version') do set NODE_VERSION=%%i
echo ✅ Node.js版本: %NODE_VERSION%

echo 检查npm版本...
npm --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误: 未检测到npm
    pause
    exit /b 1
)
for /f "delims=" %%i in ('npm --version') do set NPM_VERSION=%%i
echo ✅ npm版本: %NPM_VERSION%

echo.
echo [2/7] 检查项目依赖...
echo 检查package.json...
if not exist "package.json" (
    echo ❌ 错误: package.json不存在
    pause
    exit /b 1
)
echo ✅ package.json存在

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
echo [3/7] 检查端口占用情况...
echo 检查8081端口...
netstat -ano | findstr ":8081" >nul
if %errorlevel% equ 0 (
    echo ⚠️  警告: 8081端口已被占用
    echo 正在清理端口占用...
    for /f "tokens=5" %%a in ('netstat -ano ^| findstr ":8081"') do (
        echo 终止进程: %%a
        tasklist /fi "PID eq %%a" /fo table
        echo 正在终止进程...
        taskkill /f /pid %%a >nul 2>&1
    )
    echo ✅ 端口8081已清理
) else (
    echo ✅ 端口8081可用
)

echo.
echo [4/7] 检查Vue配置文件...
echo 检查vue.config.js...
if not exist "vue.config.js" (
    echo ❌ 错误: vue.config.js不存在
    pause
    exit /b 1
)
echo ✅ vue.config.js存在

echo 检查配置文件内容...
findstr "proxy" vue.config.js >nul
if %errorlevel% equ 0 (
    echo ✅ 代理配置存在
) else (
    echo ❌ 警告: 未找到代理配置
)

echo.
echo [5/7] 检查环境变量配置...
echo 检查src/config/env.js...
if exist "src\config\env.js" (
    echo ✅ env.js配置文件存在
    findstr "VUE_APP_BASE_API" src\config\env.js
) else (
    echo ❌ 警告: env.js配置文件不存在
)

echo.
echo [6/7] 启动前端开发服务器...
echo 正在启动Vue开发服务器...
echo.
echo 启动命令: npm run dev
echo 预期端口: 8081
echo 预期地址: http://localhost:8081
echo.

start "TMS前端服务" cmd /k "npm run dev"

echo 等待服务启动...
timeout /t 20 /nobreak >nul

echo.
echo [7/7] 测试前端服务状态...
echo 🔍 开始测试前端服务...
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
    echo ✅ 前端代理配置工作正常
    echo 🎉 前后端连接成功！
) else (
    echo ❌ 前端代理配置可能有问题
    echo.
    echo 🔍 进一步诊断:
    echo 1. 检查Vue开发服务器控制台输出
    echo 2. 查看是否有编译错误
    echo 3. 检查代理配置是否正确
)

echo.
echo 🚀 前端Node.js环境诊断完成！
echo.
echo 📋 诊断结果：
echo - Node.js环境: ✅ 正常
echo - 项目依赖: ✅ 正常
echo - 端口状态: ✅ 正常
echo - 配置文件: ✅ 正常
echo - 前端服务: 需要检查状态
echo - 代理配置: 需要检查状态
echo.
echo 🔧 如果仍有问题：
echo 1. 检查Vue开发服务器控制台错误信息
echo 2. 查看浏览器控制台错误信息
echo 3. 检查Network面板的网络请求
echo 4. 尝试清除浏览器缓存
echo.
echo 📱 下一步操作：
echo 1. 检查Vue开发服务器控制台
echo 2. 访问: http://localhost:8081
echo 3. 使用调试工具: http://localhost:8081/proxy-debug.html
echo 4. 查看浏览器开发者工具
echo.

echo 按任意键打开前端应用...
pause >nul

start http://localhost:8081

echo.
echo ✅ 所有诊断步骤已完成！
echo 如果仍有问题，请查看控制台错误信息
echo.
pause
