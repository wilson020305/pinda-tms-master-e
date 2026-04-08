@echo off
title TMS前端服务启动 (端口8080)
color 0A

echo ========================================
echo        TMS前端服务启动 (端口8080)
echo ========================================
echo.

echo 📋 当前配置:
echo   前端端口: 8080
echo   后端地址: http://localhost:8191
echo   API代理: /api -> /tms-api
echo.

echo 🔧 检查端口占用情况...
netstat -ano | findstr :8080
if %errorlevel% equ 0 (
    echo ❌ 端口8080已被占用，请先停止占用该端口的服务
    pause
    exit /b 1
) else (
    echo ✅ 端口8080可用
)

echo.
echo 🔧 检查后端服务状态...
netstat -ano | findstr :8191
if %errorlevel% equ 0 (
    echo ✅ 后端服务运行正常 (端口8191)
) else (
    echo ⚠️  后端服务未启动 (端口8191)
    echo    前端可以启动，但API调用会失败
)

echo.
echo 🚀 启动前端服务 (端口8080)...
echo.

cd /d "%~dp0"

echo 📁 当前目录: %CD%
echo 🔧 使用配置文件: vue.config.js
echo 🌐 前端地址: http://localhost:8080
echo 🔗 API代理: /api -> http://localhost:8191/tms-api
echo.

echo 正在启动前端服务...
npm run dev

pause
