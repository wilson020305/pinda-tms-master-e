@echo off
chcp 65001 >nul 2>&1

echo Starting Base Driver/Vehicle Services
echo.

set root=D:\pinda-tms-master-e\pinda-tms-master-e

echo Please ensure MySQL, Redis, and Nacos are running
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Starting services...
echo.

echo [1/4] Starting pd-base...
start "pd-base" cmd /k "cd /d %root%\pd-base && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 10

echo [2/4] Starting pd-resource...
start "pd-resource" cmd /k "cd /d %root%\pd-resource && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 10

echo [3/4] Starting pd-aggregation...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=8191; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
set port_busy_count=0
for /f %%c in ('powershell -NoProfile -ExecutionPolicy Bypass -Command "(Get-NetTCPConnection -LocalPort 8191 -State Listen -ErrorAction SilentlyContinue | Measure-Object).Count"') do set port_busy_count=%%c
if not "%port_busy_count%"=="0" (
  echo Port 8191 is still in use, pd-aggregation start canceled.
  pause
  exit /b 1
)
start "pd-aggregation" cmd /k "cd /d %root%\pd-aggregation && mvn clean spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
timeout /t 10

echo [4/4] Starting pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run serve"

echo.
echo All services started!
echo.
echo Access: http://localhost:3000/#/base/driver
echo Access: http://localhost:3000/#/base/vehicle
echo.
pause
