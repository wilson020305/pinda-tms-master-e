@echo off
chcp 65001 >nul 2>&1

echo Starting Frontend Service
echo.

set root=D:\pinda-tms-master-e\pinda-tms-master-e
set uiDir=%root%\pd-admin-ui
set uiPort=3000

if not exist "%uiDir%\package.json" (
  echo pd-admin-ui project not found: %uiDir%
  pause
  exit /b 1
)

where npm >nul 2>&1
if errorlevel 1 (
  echo npm not found. Please install Node.js and add npm to PATH.
  pause
  exit /b 1
)

echo This script will start:
echo   1) pd-admin-ui (3000)
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Checking port %uiPort%...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=%uiPort%; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
set ui_port_busy_count=0
for /f %%c in ('powershell -NoProfile -ExecutionPolicy Bypass -Command "(Get-NetTCPConnection -LocalPort %uiPort% -State Listen -ErrorAction SilentlyContinue | Measure-Object).Count"') do set ui_port_busy_count=%%c
if not "%ui_port_busy_count%"=="0" (
  echo Port %uiPort% is still in use, pd-admin-ui start canceled.
  pause
  exit /b 1
)

echo Starting pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %uiDir% && npm run dev"

echo.
echo Frontend service started!
echo.
echo Home: http://localhost:3000/
echo Login: http://localhost:3000/#/login
echo.
pause
