@echo off
echo ===============================================
echo        启动 TMS 所有服务
echo ===============================================

REM 设置编码
chcp 65001

echo [INFO] 按顺序启动TMS系统所有服务...
echo [INFO] 1. pd-aggregation (端口: 8191)
echo [INFO] 2. pd-web-manager (端口: 8161)
echo [INFO] 3. pd-admin-ui (端口: 8080)
echo.

echo [WARNING] 请确保以下服务已启动:
echo [WARNING] - MySQL (端口: 3306)
echo [WARNING] - Redis (端口: 6379) 
echo.

set /p choice="是否继续启动服务? (Y/N): "
if /i "%choice%" neq "Y" (
    echo [INFO] 取消启动
    pause
    exit /b 0
)

echo.
echo [INFO] 启动 pd-aggregation 服务...
start "pd-aggregation" cmd /c "start-aggregation.bat"

echo [INFO] 等待5秒让聚合服务启动...
timeout /t 5 /nobreak >nul

echo [INFO] 启动 pd-web-manager 服务...
start "pd-web-manager" cmd /c "start-web-manager.bat"

echo [INFO] 等待5秒让管理服务启动...
timeout /t 5 /nobreak >nul

echo [INFO] 启动前端服务...
cd pd-admin-ui
start "pd-admin-ui" cmd /c "npm run serve"

echo.
echo [INFO] 所有服务启动中...
echo [INFO] 请等待服务完全启动后访问:
echo [INFO] - 前端界面: http://localhost:8080
echo [INFO] - 管理后台: http://localhost:8161
echo [INFO] - 聚合服务: http://localhost:8191
echo [INFO] - 健康检查: http://localhost:8161/test/health
echo.

pause
