@echo off
chcp 65001 >nul 2>&1

echo Starting Payable Services
echo.

set root=D:\pinda-tms-master-e\pinda-tms-master-e

echo Please ensure MySQL, Redis, and Nacos are running
echo.
echo This script will start:
echo   1) pd-base
echo   2) build payable dependencies
echo   3) pd-payable (8213)
echo   4) pd-admin-ui (3000)
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Starting services...
echo.

echo [0/4] Checking payable tables...
for /f %%c in ('mysql --default-character-set^=utf8mb4 -uroot -p123456 -N -e "SELECT COUNT(1) FROM information_schema.tables WHERE table_schema='pinda_tms' AND table_name IN ('pd_payable_record','pd_payment_approval');" 2^>nul') do set payable_table_count=%%c
if "%payable_table_count%" neq "2" (
  echo payable tables are missing. Initializing from database\payable-init.sql ...
  mysql --default-character-set=utf8mb4 -uroot -p123456 -D pinda_tms -e "source %root:\=/%/database/payable-init.sql"
  if errorlevel 1 (
    echo payable table init failed. Please run database\payable-init.sql manually.
    pause
    exit /b 1
  )
)

echo [1/4] Starting pd-base...
start "pd-base" cmd /k "cd /d %root%\pd-base && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"
timeout /t 10 >nul 2>&1

echo [2/4] Building payable dependencies...
call cmd /c "cd /d %root% && mvn -pl pd-payable -am -DskipTests compile"
if errorlevel 1 (
  echo payable dependency build failed.
  pause
  exit /b 1
)

echo [3/4] Starting pd-payable...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=8213; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
set payable_port_busy_count=0
for /f %%c in ('powershell -NoProfile -ExecutionPolicy Bypass -Command "(Get-NetTCPConnection -LocalPort 8213 -State Listen -ErrorAction SilentlyContinue | Measure-Object).Count"') do set payable_port_busy_count=%%c
if not "%payable_port_busy_count%"=="0" (
  echo Port 8213 is still in use, pd-payable start canceled.
  pause
  exit /b 1
)
start "pd-payable" cmd /k "cd /d %root%\pd-payable && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dspring-boot.run.main-class=com.itheima.pinda.PayableApplication -Dmaven.test.skip=true -e"
timeout /t 10 >nul 2>&1

echo [4/4] Starting pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run dev"

echo.
echo All payable services started!
echo.
echo Payable page: http://localhost:3000/#/billing/payable
echo Payable approval page: http://localhost:3000/#/billing/payable-approval
echo Payable API health: http://localhost:8213/payable-api/actuator/health
echo.
pause
