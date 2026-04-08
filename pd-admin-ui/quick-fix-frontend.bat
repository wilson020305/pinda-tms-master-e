@echo off
chcp 65001 >nul
title TMS前端快速修复工具

echo.
echo ========================================
echo    TMS前端快速修复工具
echo ========================================
echo.

echo [1/5] 备份当前配置...
echo 备份vue.config.js...
if exist "vue.config.js" (
    copy "vue.config.js" "vue.config.js.backup" >nul
    echo ✅ 已备份为 vue.config.js.backup
) else (
    echo ❌ vue.config.js不存在
)

echo.
echo [2/5] 应用简化配置...
echo 复制简化配置文件...
copy "vue.config.simple.js" "vue.config.js" >nul
if %errorlevel% equ 0 (
    echo ✅ 已应用简化配置
) else (
    echo ❌ 配置文件复制失败
    pause
    exit /b 1
)

echo.
echo [3/5] 清理并重新安装依赖...
echo 删除node_modules...
if exist "node_modules" (
    rmdir /s /q "node_modules" >nul 2>&1
    echo ✅ 已删除node_modules
)

echo 清理npm缓存...
npm cache clean --force >nul 2>&1
echo ✅ 已清理npm缓存

echo 重新安装依赖...
npm install
if %errorlevel% neq 0 (
    echo ❌ 依赖安装失败
    echo 正在恢复原配置...
    copy "vue.config.js.backup" "vue.config.js" >nul
    pause
    exit /b 1
)
echo ✅ 依赖安装完成

echo.
echo [4/5] 启动前端服务...
echo 正在启动Vue开发服务器...
echo.

start "TMS前端服务" cmd /k "npm run dev"

echo 等待服务启动...
timeout /t 20 /nobreak >nul

echo.
echo [5/5] 测试修复效果...
echo 🔍 开始测试前端服务...
echo.

echo 测试前端服务连接...
curl -s -o nul -w "HTTP状态码: %%{http_code}\n" http://localhost:8081 2>nul
if %errorlevel% equ 0 (
    echo ✅ 前端服务连接成功
) else (
    echo ❌ 前端服务连接失败
)

echo.
echo 测试代理配置...
curl -s -o nul -w "代理测试状态码: %%{http_code}\n" http://localhost:8081/api/authority/menu/router 2>nul
if %errorlevel% equ 0 (
    echo ✅ 前端代理配置工作正常
    echo 🎉 前后端连接成功！
) else (
    echo ❌ 前端代理配置仍有问题
)

echo.
echo 🚀 快速修复完成！
echo.
echo 📋 修复结果：
echo - 配置文件: ✅ 已简化
echo - 项目依赖: ✅ 已重新安装
echo - 前端服务: 需要检查状态
echo - 代理配置: 需要检查状态
echo.
echo 🔧 如果问题仍然存在：
echo 1. 检查Vue开发服务器控制台错误信息
echo 2. 查看是否有编译错误
echo 3. 检查Node.js版本兼容性
echo 4. 尝试使用不同的Node.js版本
echo.
echo 📱 下一步操作：
echo 1. 检查Vue开发服务器控制台
echo 2. 访问: http://localhost:8081
echo 3. 使用调试工具: http://localhost:8081/proxy-debug.html
echo 4. 如果仍有问题，运行: check-frontend-nodejs.bat
echo.

echo 按任意键打开前端应用...
pause >nul

start http://localhost:8081

echo.
echo ✅ 快速修复已完成！
echo 如果仍有问题，请查看控制台错误信息
echo.
pause
