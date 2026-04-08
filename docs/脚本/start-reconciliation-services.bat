@echo off
chcp 65001 >nul 2>&1

echo Starting Reconciliation Services
echo.

set root=D:\pinda-tms-master-e\pinda-tms-master-e

echo Please ensure MySQL, Redis, and Nacos are running
echo.
echo This script will start:
echo   1) pd-base
echo   2) pd-service-reconciliation-domain install
echo   3) pd-reconciliation (8208)
echo   4) pd-aggregation (8191)
echo   5) pd-admin-ui (3000)
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Starting services...
echo.

echo [1/5] Starting pd-base...
start "pd-base" cmd /k "cd /d %root%\pd-base && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 10 >nul 2>&1

echo [2/5] Installing pd-service-reconciliation-domain...
call cmd /c "cd /d %root%\pd-service-reconciliation-domain && mvn -DskipTests install"
if errorlevel 1 (
  echo pd-service-reconciliation-domain install failed.
  pause
  exit /b 1
)

echo [3/5] Starting pd-reconciliation...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=8208; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
set recon_port_busy_count=0
for /f %%c in ('powershell -NoProfile -ExecutionPolicy Bypass -Command "(Get-NetTCPConnection -LocalPort 8208 -State Listen -ErrorAction SilentlyContinue | Measure-Object).Count"') do set recon_port_busy_count=%%c
if not "%recon_port_busy_count%"=="0" (
  echo Port 8208 is still in use, pd-reconciliation start canceled.
  pause
  exit /b 1
)
start "pd-reconciliation" cmd /k "cd /d %root%\pd-reconciliation && mvn clean spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
timeout /t 10 >nul 2>&1

echo [4/5] Starting pd-aggregation...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=8191; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
set agg_port_busy_count=0
for /f %%c in ('powershell -NoProfile -ExecutionPolicy Bypass -Command "(Get-NetTCPConnection -LocalPort 8191 -State Listen -ErrorAction SilentlyContinue | Measure-Object).Count"') do set agg_port_busy_count=%%c
if not "%agg_port_busy_count%"=="0" (
  echo Port 8191 is still in use, pd-aggregation start canceled.
  pause
  exit /b 1
)
start "pd-aggregation" cmd /k "cd /d %root%\pd-aggregation && mvn clean spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
timeout /t 10 >nul 2>&1

echo [5/5] Starting pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run dev"

echo.
echo All reconciliation services started!
echo.
echo Reconciliation page: http://localhost:3000/#/billing/reconciliation
echo Reconciliation API health: http://localhost:8208/reconciliation-api/actuator/health
echo Aggregation health: http://localhost:8191/tms-api/actuator/health
echo.
pause
