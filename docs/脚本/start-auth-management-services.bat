@echo off
chcp 65001 >nul 2>&1

echo Starting Auth Management Services
echo.

set root=D:\pinda-tms-master-e\pinda-tms-master-e

echo Please ensure MySQL and Redis are running
echo.
echo This script will start:
echo   1) pd-auth-server (8764, profile=simple)
echo   2) pd-admin-ui (3000)
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Starting services...
echo.

echo [1/2] Starting pd-auth-server...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=8764; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
set auth_port_busy_count=0
for /f %%c in ('powershell -NoProfile -ExecutionPolicy Bypass -Command "(Get-NetTCPConnection -LocalPort 8764 -State Listen -ErrorAction SilentlyContinue | Measure-Object).Count"') do set auth_port_busy_count=%%c
if not "%auth_port_busy_count%"=="0" (
  echo Port 8764 is still in use, pd-auth-server start canceled.
  pause
  exit /b 1
)
start "pd-auth-server" cmd /k "cd /d %root%\pd-authority\pd-apps\pd-auth\pd-auth-server && mvn spring-boot:run -Dspring-boot.run.profiles=simple -Dmaven.test.skip=true"
timeout /t 10 >nul 2>&1

echo [2/2] Starting pd-admin-ui...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=3000; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
set ui_port_busy_count=0
for /f %%c in ('powershell -NoProfile -ExecutionPolicy Bypass -Command "(Get-NetTCPConnection -LocalPort 3000 -State Listen -ErrorAction SilentlyContinue | Measure-Object).Count"') do set ui_port_busy_count=%%c
if not "%ui_port_busy_count%"=="0" (
  echo Port 3000 is still in use, pd-admin-ui start canceled.
  pause
  exit /b 1
)
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run dev"

echo.
echo All auth management services started!
echo.
echo Login page: http://localhost:3000/#/login
echo User management: http://localhost:3000/#/system/user
echo Role management: http://localhost:3000/#/system/role
echo Permission management: http://localhost:3000/#/system/permission
echo Auth health: http://localhost:8764/actuator/health
echo.
pause
