@echo off
echo.
echo [信息] 使用简化配置启动前端开发服务器...
echo.

%~d0
cd %~dp0

echo [信息] 当前目录: %CD%

echo [信息] 备份原配置文件...
if exist "vue.config.js" (
    copy "vue.config.js" "vue.config.js.backup"
    echo [信息] 原配置文件已备份为 vue.config.js.backup
)

echo [信息] 使用简化配置文件...
copy "vue.config-simple.js" "vue.config.js"
echo [信息] 已切换到简化配置

echo [信息] 启动开发服务器...
echo [信息] 前端地址: http://localhost:3000
echo [信息] 后端代理: http://localhost:8191
echo.
echo [提示] 按 Ctrl+C 停止服务器
echo.

npm run dev

echo.
echo [信息] 服务器已停止，正在恢复原配置...
copy "vue.config.js.backup" "vue.config.js"
echo [信息] 原配置文件已恢复

pause
