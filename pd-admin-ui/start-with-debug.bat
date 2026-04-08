@echo off
chcp 65001 >nul
title TMS前端启动和代理调试工具

echo.
echo ========================================
echo    TMS前端启动和代理调试工具
echo ========================================
echo.

echo [1/4] 检查Node.js环境...
node --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误: 未检测到Node.js，请先安装Node.js
    echo 下载地址: https://nodejs.org/
    pause
    exit /b 1
)
echo ✅ Node.js环境正常

echo.
echo [2/4] 检查端口占用...
netstat -ano | findstr ":8081" >nul
if %errorlevel% equ 0 (
    echo ⚠️  警告: 8081端口已被占用，正在清理...
    for /f "tokens=5" %%a in ('netstat -ano ^| findstr ":8081"') do (
        taskkill /f /pid %%a >nul 2>&1
    )
    echo ✅ 端口8081已清理
) else (
    echo ✅ 端口8081可用
)

echo.
echo [3/4] 启动前端开发服务器...
echo 正在启动Vue开发服务器，请稍候...
echo.
echo 启动成功后，浏览器将自动打开以下地址：
echo - 前端应用: http://localhost:8081
echo - 代理调试工具: http://localhost:8081/proxy-debug.html
echo - API测试工具: http://localhost:8081/api-test.html
echo.

start "TMS前端服务" cmd /k "npm run dev"

echo.
echo [4/4] 等待服务启动...
timeout /t 15 /nobreak >nul

echo.
echo 🚀 前端服务启动完成！
echo.
echo 📋 下一步操作：
echo 1. 等待浏览器自动打开前端应用
echo 2. 或者手动访问: http://localhost:8081
echo 3. 使用代理调试工具: http://localhost:8081/proxy-debug.html
echo 4. 使用API测试工具: http://localhost:8081/api-test.html
echo.
echo ⚠️  重要提示：
echo - 确保后端服务在8191端口运行
echo - 如果API请求失败，请使用代理调试工具诊断
echo - 查看浏览器控制台的代理日志
echo.
echo 🔧 故障排除步骤：
echo 1. 使用代理调试工具运行完整测试
echo 2. 检查代理配置是否正确工作
echo 3. 验证CORS头是否正确设置
echo 4. 查看代理请求和响应日志
echo.

echo 按任意键打开代理调试工具...
pause >nul

start http://localhost:8081/proxy-debug.html

echo.
echo ✅ 所有工具已启动完成！
echo.
echo 🎯 使用建议：
echo 1. 首先运行代理调试工具的"运行完整测试"
echo 2. 查看各阶段的测试结果
echo 3. 重点关注代理配置测试和CORS测试
echo 4. 如果代理不工作，检查Vue配置文件
echo 5. 如果CORS失败，检查后端CORS配置
echo.
pause
