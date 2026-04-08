@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

set "scriptDir=%~dp0"

:menu
cls
echo ==========================================
echo          角色启动总入口脚�?echo ==========================================
echo.
echo  请选择要启动的角色�?echo.
echo   1^) 运力调度专员
echo   2^) 对账结算专员
echo   3^) 客户与伙伴专�?echo   4^) 主数据管理员
echo   5^) 运营分析主管
echo   6^) IAM权限管理�?echo.
echo   0^) 退�?echo.
set /p choice=请输入编号并回车: 

if "%choice%"=="1" call "%scriptDir%start-role-fleet-dispatcher.bat" & goto menu
if "%choice%"=="2" call "%scriptDir%start-role-recon-settlement.bat" & goto menu
if "%choice%"=="3" call "%scriptDir%start-role-customer-partner-ops.bat" & goto menu
if "%choice%"=="4" call "%scriptDir%start-role-masterdata-admin.bat" & goto menu
if "%choice%"=="5" call "%scriptDir%start-role-ops-analyst.bat" & goto menu
if "%choice%"=="6" call "%scriptDir%start-role-iam-admin.bat" & goto menu
if "%choice%"=="0" exit /b 0

echo.
echo 输入无效，请输入 0-6�?timeout /t 2 >nul 2>&1
goto menu
