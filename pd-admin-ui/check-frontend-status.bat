@echo off
title 检查前端服务状态
color 0E

echo ========================================
echo       检查前端服务状态
echo ========================================
echo.

echo 🔍 检查前端服务状态...
echo.

echo 检查前端端口8080:
netstat -ano | findstr :8080
if %errorlevel% equ 0 (
    echo ✅ 前端服务正在运行 (端口8080)
    echo.
    echo 📋 前端访问地址:
    echo   - 主页面: http://localhost:8080
    echo   - 代理测试: http://localhost:8080/api/test/health
    echo   - CORS测试: http://localhost:8080/test-cors-fixed.html
    echo.
    echo 🔧 如果代理仍然失败，请检查:
    echo   1. 前端控制台是否有错误
    echo   2. 网络请求状态
    echo   3. 代理配置是否正确
    echo.
) else (
    echo ❌ 前端服务未启动 (端口8080)
    echo.
    echo 🚀 请启动前端服务:
    echo   cd pd-admin-ui
    echo   start-frontend-fixed.bat
    echo.
)

echo.
echo 🔍 检查后端服务状态...
netstat -ano | findstr :8191
if %errorlevel% equ 0 (
    echo ✅ 后端服务正在运行 (端口8191)
) else (
    echo ❌ 后端服务未启动 (端口8191)
)

echo.
echo 🔍 检查数据库服务状态...
netstat -ano | findstr :3306
if %errorlevel% equ 0 (
    echo ✅ MySQL服务正在运行 (端口3306)
) else (
    echo ❌ MySQL服务未启动 (端口3306)
)

echo.
echo 🔍 检查Redis服务状态...
netstat -ano | findstr :6379
if %errorlevel% equ 0 (
    echo ✅ Redis服务正在运行 (端口6379)
) else (
    echo ❌ Redis服务未启动 (端口6379)
)

echo.
echo ========================================
echo       诊断完成
echo ========================================
echo.

pause
