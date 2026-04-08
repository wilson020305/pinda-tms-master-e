@echo off
chcp 65001 >nul
echo ========================================
echo 🔄 TMS前端强制重启脚本
echo ========================================
echo.

echo 📋 当前状态检查...
echo.

echo 🔍 检查端口占用情况...
netstat -ano | findstr :8081
echo.

echo 🔍 检查Node.js进程...
tasklist /fi "imagename eq node.exe"
echo.

echo ⚠️  即将停止所有Node.js进程...
echo.
pause

echo 🛑 停止所有Node.js进程...
taskkill /f /im node.exe >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ 所有Node.js进程已停止
) else (
    echo ℹ️  没有发现Node.js进程
)
echo.

echo 🧹 清理缓存目录...
if exist "node_modules\.cache" (
    rmdir /s /q "node_modules\.cache" >nul 2>&1
    echo ✅ 已清理 node_modules\.cache
) else (
    echo ℹ️  node_modules\.cache 目录不存在
)

if exist "dist" (
    rmdir /s /q "dist" >nul 2>&1
    echo ✅ 已清理 dist 目录
) else (
    echo ℹ️  dist 目录不存在
)

if exist "pinda" (
    rmdir /s /q "pinda" >nul 2>&1
    echo ✅ 已清理 pinda 目录
) else (
    echo ℹ️  pinda 目录不存在
)
echo.

echo 🔄 等待进程完全停止...
timeout /t 3 /nobreak >nul
echo.

echo 🚀 重新启动Vue开发服务器...
echo.
echo 📝 启动命令: npm run dev
echo 📝 如果启动失败，请手动运行: npx vue-cli-service serve
echo.

npm run dev

echo.
echo ========================================
echo 🎯 重启完成！
echo ========================================
echo.
echo 📋 下一步操作:
echo 1. 等待Vue开发服务器启动完成
echo 2. 在浏览器中访问: http://localhost:8081
echo 3. 强制刷新页面: Ctrl+F5
echo 4. 使用调试工具检查: debug-env-vars.html
echo.
pause
