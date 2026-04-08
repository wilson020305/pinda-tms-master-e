@echo off
chcp 65001 >nul
echo ========================================
echo 品达TMS前端启动脚本 - Vue CLI 4.x 修复版
echo ========================================
echo.

echo 正在检查Node.js环境...
node --version >nul 2>&1
if errorlevel 1 (
    echo [错误] 未检测到Node.js，请先安装Node.js
    pause
    exit /b 1
)

echo 正在检查npm环境...
npm --version >nul 2>&1
if errorlevel 1 (
    echo [错误] 未检测到npm，请先安装npm
    pause
    exit /b 1
)

echo 正在检查Vue CLI版本...
vue --version >nul 2>&1
if errorlevel 1 (
    echo [警告] 未检测到Vue CLI，正在安装...
    npm install -g @vue/cli@4.5.19
)

echo.
echo 正在清理缓存...
npm cache clean --force

echo 正在重新安装依赖...
if exist node_modules (
    rmdir /s /q node_modules
)
if exist package-lock.json (
    del package-lock.json
)

echo 正在安装依赖包...
npm install

echo.
echo 正在启动开发服务器...
echo 前端地址: http://localhost:8081
echo 代理配置: /api -> http://localhost:8191/tms-api
echo.

npm run dev

pause
