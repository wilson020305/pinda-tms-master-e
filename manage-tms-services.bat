@echo off
title TMS系统服务管理
color 0E

:menu
cls
echo ========================================
echo        TMS系统服务管理
echo ========================================
echo.
echo 请选择操作:
echo.
echo 1. 启动所有服务
echo 2. 停止所有服务
echo 3. 重启所有服务
echo 4. 查看服务状态
echo 5. 查看服务日志
echo 6. 清理Docker资源
echo 7. 一键部署（完整流程）
echo 8. 退出
echo.
set /p choice=请输入选择 (1-8): 

if "%choice%"=="1" goto start_services
if "%choice%"=="2" goto stop_services
if "%choice%"=="3" goto restart_services
if "%choice%"=="4" goto show_status
if "%choice%"=="5" goto show_logs
if "%choice%"=="6" goto cleanup
if "%choice%"=="7" goto full_deploy
if "%choice%"=="8" goto exit
goto invalid_choice

:start_services
echo.
echo 🚀 正在启动所有服务...
docker-compose up -d
echo.
echo ✅ 服务启动完成！
echo.
echo 正在检查服务状态...
docker-compose ps
echo.
pause
goto menu

:stop_services
echo.
echo 🛑 正在停止所有服务...
docker-compose down
echo.
echo ✅ 服务停止完成！
echo.
pause
goto menu

:restart_services
echo.
echo 🔄 正在重启所有服务...
docker-compose restart
echo.
echo ✅ 服务重启完成！
echo.
echo 正在检查服务状态...
docker-compose ps
echo.
pause
goto menu

:show_status
echo.
echo 📊 当前服务状态:
echo.
docker-compose ps
echo.
pause
goto menu

:show_logs
echo.
echo 📋 选择要查看日志的服务:
echo 1. 所有服务
echo 2. 后端服务
echo 3. 前端服务
echo 4. MySQL服务
echo 5. Redis服务
echo 6. 返回主菜单
echo.
set /p log_choice=请选择 (1-6): 

if "%log_choice%"=="1" (
    echo 显示所有服务日志（按Ctrl+C退出）...
    docker-compose logs -f
) else if "%log_choice%"=="2" (
    echo 显示后端服务日志（按Ctrl+C退出）...
    docker-compose logs -f backend
) else if "%log_choice%"=="3" (
    echo 显示前端服务日志（按Ctrl+C退出）...
    docker-compose logs -f frontend
) else if "%log_choice%"=="4" (
    echo 显示MySQL服务日志（按Ctrl+C退出）...
    docker-compose logs -f mysql
) else if "%log_choice%"=="5" (
    echo 显示Redis服务日志（按Ctrl+C退出）...
    docker-compose logs -f redis
) else if "%log_choice%"=="6" (
    goto menu
) else (
    echo ❌ 无效选择
    pause
    goto show_logs
)
goto menu

:cleanup
echo.
echo 🧹 正在清理Docker资源...
echo 这将删除未使用的容器、镜像和网络
echo.
set /p confirm=确认清理？(y/N): 
if /i "%confirm%"=="y" (
    docker system prune -f
    echo ✅ 清理完成！
) else (
    echo 取消清理操作
)
echo.
pause
goto menu

:full_deploy
echo.
echo 🚀 开始完整部署流程...
echo.
call deploy-tms-docker.bat
echo.
pause
goto menu

:invalid_choice
echo.
echo ❌ 无效选择，请输入1-8之间的数字
pause
goto menu

:exit
echo.
echo 感谢使用TMS系统服务管理工具！
echo.
timeout /t 2 /nobreak >nul
exit /b 0
