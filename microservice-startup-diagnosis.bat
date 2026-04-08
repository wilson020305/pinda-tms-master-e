@echo off
title TMS微服务启动诊断和修复工具
color 0A

echo ========================================
echo     TMS微服务启动诊断和修复工具
echo ========================================
echo.

echo 🔍 开始TMS微服务系统诊断...
echo.

echo 1. 分析微服务架构...
echo.
echo 📋 TMS微服务架构分析:
echo   核心微服务模块:
echo   ├── pd-aggregation (聚合服务) - 端口: 8191 ✅ Bean注入已修复
echo   ├── pd-base (基础服务) - 端口: 8185 🔍 待修复
echo   ├── pd-user (用户服务) - 端口: 8189 🔍 待检查
echo   ├── pd-oms (订单服务) - 端口: 8186 🔍 待检查
echo   ├── pd-work (工作服务) - 端口: 8187 🔍 待检查
echo   ├── pd-dispatch (调度服务) - 端口: 8190 🔍 待检查
echo   ├── pd-netty (Netty服务) - 端口: 8192 🔍 待检查
echo   └── pd-druid (Druid服务) - 端口: 8193 🔍 待检查
echo.

echo 2. 检查端口占用情况...
echo.
echo 🔍 检查关键端口占用:
netstat -ano | findstr ":8185 :8186 :8187 :8189 :8190 :8191 :8192 :8193" > nul
if %errorlevel% equ 0 (
    echo ⚠️  发现端口占用，显示详情:
    netstat -ano | findstr ":8185 :8186 :8187 :8189 :8190 :8191 :8192 :8193"
) else (
    echo ✅ 所有微服务端口都可用
)
echo.

echo 3. 检查MySQL数据库连接...
echo.
netstat -ano | findstr ":3306" > nul
if %errorlevel% equ 0 (
    echo ✅ MySQL服务正在运行
) else (
    echo ❌ MySQL服务未启动，请先启动MySQL
    pause
    exit /b 1
)
echo.

echo 4. 检查Redis服务...
echo.
netstat -ano | findstr ":6379" > nul
if %errorlevel% equ 0 (
    echo ✅ Redis服务正在运行
) else (
    echo ⚠️  Redis服务未启动，将使用内存缓存
)
echo.

echo 5. 开始微服务启动诊断...
echo.

echo ========================================
echo 🚀 微服务启动策略
echo ========================================
echo.

echo 策略1: 简化配置启动
echo   - 禁用外部依赖 (Nacos, Seata)
echo   - 使用内存数据库或禁用数据库
echo   - 最小化配置，优先启动成功
echo.

echo 策略2: 渐进式启动
echo   - 先启动基础服务 (pd-base)
echo   - 再启动核心服务 (pd-user, pd-oms)
echo   - 最后启动聚合服务 (pd-aggregation)
echo.

echo 策略3: 问题隔离
echo   - 单独测试每个服务
echo   - 记录具体错误信息
echo   - 针对性修复问题
echo.

echo ========================================
echo 📝 已知问题和解决方案
echo ========================================
echo.

echo 问题1: 数据库连接失败
echo   错误: Access denied for user 'root'@'localhost'
echo   解决: 修改数据库配置或禁用数据库自动配置
echo.

echo 问题2: Nacos配置中心连接失败
echo   错误: Unable to connect to Nacos server
echo   解决: 禁用Nacos配置，使用本地配置文件
echo.

echo 问题3: Bean注入失败
echo   错误: No qualifying bean of type found
echo   解决: 已修复pd-aggregation的Bean注入问题
echo.

echo 问题4: 端口冲突
echo   错误: Port already in use
echo   解决: 检查并终止占用端口的进程
echo.

echo ========================================
echo 🔧 修复操作建议
echo ========================================
echo.

echo 1. 为每个微服务创建简化的local配置
echo 2. 禁用外部依赖 (Nacos, 数据库, Redis)
echo 3. 使用内存数据库或Mock服务
echo 4. 逐个启动并测试微服务
echo 5. 记录和修复发现的问题
echo.

echo ========================================
echo 📋 下一步操作
echo ========================================
echo.

echo 选择操作:
echo   1. 创建所有微服务的简化配置
echo   2. 逐个启动微服务并诊断问题
echo   3. 修复pd-base服务启动问题
echo   4. 测试pd-aggregation服务状态
echo   5. 生成完整的诊断报告
echo.

set /p choice="请选择操作 (1-5): "

if "%choice%"=="1" (
    echo.
    echo 🔧 开始创建简化配置...
    echo 将为所有微服务创建local配置文件
    echo 禁用外部依赖，使用最小化配置
    echo.
    echo 请运行: create-local-configs.bat
) else if "%choice%"=="2" (
    echo.
    echo 🚀 开始逐个启动微服务...
    echo 将按依赖顺序启动每个服务
    echo 记录启动过程中的问题
    echo.
    echo 请运行: start-microservices-sequential.bat
) else if "%choice%"=="3" (
    echo.
    echo 🔧 修复pd-base服务...
    echo 将专门解决基础服务的启动问题
    echo.
    echo 请运行: fix-pd-base-service.bat
) else if "%choice%"=="4" (
    echo.
    echo ✅ 测试pd-aggregation服务...
    echo 验证已修复的聚合服务状态
    echo.
    echo 请运行: test-pd-aggregation-service.bat
) else if "%choice%"=="5" (
    echo.
    echo 📊 生成诊断报告...
    echo 将创建完整的系统诊断报告
    echo.
    echo 请运行: generate-diagnosis-report.bat
) else (
    echo.
    echo ❌ 无效选择，请重新运行脚本
)

echo.
echo ========================================
echo TMS微服务启动诊断完成
echo ========================================

pause
