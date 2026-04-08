@echo off
title TMS系统Docker服务管理器
color 0B

:menu
cls
echo ========================================
echo         TMS系统Docker服务管理器
echo ========================================
echo.
echo 请选择操作：
echo.
echo 1. 启动所有服务
echo 2. 停止所有服务
echo 3. 重启所有服务
echo 4. 查看服务状态
echo 5. 查看服务日志
echo 6. 查看资源使用
echo 7. 清理容器和镜像
echo 8. 重新构建服务
echo 9. 启动数据库管理工具
echo 0. 退出
echo.
echo ========================================
set /p choice=请输入选择 (0-9): 

if "%choice%"=="1" goto start
if "%choice%"=="2" goto stop
if "%choice%"=="3" goto restart
if "%choice%"=="4" goto status
if "%choice%"=="5" goto logs
if "%choice%"=="6" goto stats
if "%choice%"=="7" goto clean
if "%choice%"=="8" goto rebuild
if "%choice%"=="9" goto adminer
if "%choice%"=="0" goto exit
goto menu

:start
echo.
echo 正在启动所有服务...
docker-compose up -d
echo.
echo 服务启动完成！
pause
goto menu

:stop
echo.
echo 正在停止所有服务...
docker-compose down
echo.
echo 服务已停止！
pause
goto menu

:restart
echo.
echo 正在重启所有服务...
docker-compose restart
echo.
echo 服务重启完成！
pause
goto menu

:status
echo.
echo 当前服务状态：
echo ========================================
docker-compose ps
echo.
echo 按任意键返回菜单...
pause >nul
goto menu

:logs
echo.
echo 请选择要查看日志的服务：
echo 1. MySQL
echo 2. Redis
echo 3. 后端服务
echo 4. 前端服务
echo 5. 所有服务
echo 6. 返回菜单
echo.
set /p logchoice=请选择 (1-6): 

if "%logchoice%"=="1" (
    echo 正在显示MySQL日志...
    docker-compose logs -f mysql
) else if "%logchoice%"=="2" (
    echo 正在显示Redis日志...
    docker-compose logs -f redis
) else if "%logchoice%"=="3" (
    echo 正在显示后端服务日志...
    docker-compose logs -f backend
) else if "%logchoice%"=="4" (
    echo 正在显示前端服务日志...
    docker-compose logs -f frontend
) else if "%logchoice%"=="5" (
    echo 正在显示所有服务日志...
    docker-compose logs -f
) else if "%logchoice%"=="6" (
    goto menu
) else (
    echo 无效选择！
    pause
    goto logs
)

:stats
echo.
echo 当前资源使用情况：
echo ========================================
docker stats --no-stream
echo.
echo 按任意键返回菜单...
pause >nul
goto menu

:clean
echo.
echo 警告：这将删除所有容器和镜像！
echo 确定要继续吗？(y/n)
set /p confirm=
if /i "%confirm%"=="y" (
    echo 正在清理容器和镜像...
    docker-compose down --rmi all --volumes --remove-orphans
    docker system prune -f
    echo 清理完成！
) else (
    echo 操作已取消！
)
pause
goto menu

:rebuild
echo.
echo 正在重新构建服务...
docker-compose up --build -d
echo.
echo 重新构建完成！
pause
goto menu

:adminer
echo.
echo 正在启动数据库管理工具...
docker-compose --profile tools up -d adminer
echo.
echo 数据库管理工具启动成功！
echo 访问地址: http://localhost:8080
echo 服务器: mysql
echo 用户名: tms_user
echo 密码: tms123456
echo.
pause
goto menu

:exit
echo.
echo 感谢使用TMS系统Docker服务管理器！
echo.
exit /b 0
