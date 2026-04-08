@echo off
chcp 65001 >nul
setlocal enabledelayedexpansion

echo ===============================================
echo   修复端口 8185 被占用的问题
echo ===============================================
echo.

echo [检查] 检查端口 8185 的占用情况...
netstat -ano | findstr ":8185" >nul 2>&1

if !errorlevel! equ 0 (
    echo [发现] 端口 8185 被占用
    echo.
    netstat -ano | findstr ":8185"
    echo.
    
    echo 选择解决方案:
    echo   1. 杀死占用进程
    echo   2. 修改 pd-base 端口为 8186
    echo   3. 修改 pd-base 端口为 8187
    echo.
    
    set /p choice="请选择 (1/2/3): "
    
    if "!choice!"=="1" (
        echo.
        echo [执行] 杀死占用进程...
        for /f "tokens=5" %%a in ('netstat -ano ^| findstr ":8185"') do (
            taskkill /PID %%a /F
            echo [成功] 进程已杀死，端口 8185 已释放
        )
    ) else if "!choice!"=="2" (
        echo.
        echo [执行] 修改 pd-base 端口为 8186...
        set "configFile=D:\pinda-tms-master-e\pinda-tms-master-e\pd-base\src\main\resources\application.yml"
        
        if exist "!configFile!" (
            powershell -Command "(Get-Content '!configFile!' -Raw) -replace 'port: 8185', 'port: 8186' | Set-Content '!configFile!' -Encoding UTF8"
            echo [成功] pd-base 端口已修改为 8186
            echo [提示] 请重新启动 pd-base 服务
        ) else (
            echo [失败] 配置文件不存在
        )
    ) else if "!choice!"=="3" (
        echo.
        echo [执行] 修改 pd-base 端口为 8187...
        set "configFile=D:\pinda-tms-master-e\pinda-tms-master-e\pd-base\src\main\resources\application.yml"
        
        if exist "!configFile!" (
            powershell -Command "(Get-Content '!configFile!' -Raw) -replace 'port: 8185', 'port: 8187' | Set-Content '!configFile!' -Encoding UTF8"
            echo [成功] pd-base 端口已修改为 8187
            echo [提示] 请重新启动 pd-base 服务
        ) else (
            echo [失败] 配置文件不存在
        )
    ) else (
        echo [取消] 未选择任何操作
    )
) else (
    echo [信息] 端口 8185 未被占用
)

echo.
pause
