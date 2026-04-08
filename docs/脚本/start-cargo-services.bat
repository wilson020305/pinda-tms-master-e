@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo Starting Cargo Services
echo.

set root=D:\pinda-tms-master-e\pinda-tms-master-e
set "mvnCmd="

where mvn.cmd >nul 2>&1
if %errorlevel%==0 (
  set "mvnCmd=mvn.cmd"
) else (
  where mvn >nul 2>&1
  if %errorlevel%==0 (
    set "mvnCmd=mvn"
  )
)

if "%mvnCmd%"=="" (
  echo Maven not found. Please install Maven and add it to PATH.
  pause
  exit /b 1
)

echo Please ensure MySQL, Redis, and Nacos are running
echo.
echo This script will start:
echo   1) build cargo dependencies
echo   2) pd-cargo (8201)
echo   3) pd-admin-ui (3000)
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Starting services...
echo.

echo [1/3] Building cargo dependencies...
call cmd /c "cd /d %root% && %mvnCmd% -f pd-cargo/pom.xml -am -DskipTests compile"
if errorlevel 1 (
  echo cargo dependency build failed.
  pause
  exit /b 1
)

call :start_service "pd-cargo" "%root%" 8201 "-f pd-cargo/pom.xml -am spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-cargo start failed.
  pause
  exit /b 1
)
timeout /t 10 >nul 2>&1

echo [3/3] Starting pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run dev"

echo.
echo Cargo services started!
echo.
echo Cargo list page: http://localhost:3000/#/cargo/list
echo Cargo API health: http://localhost:8201/cargo-api/actuator/health
echo.
pause
exit /b 0

:start_service
set "svcName=%~1"
set "svcDir=%~2"
set "svcPort=%~3"
set "svcRunArgs=%~4"

if not exist "%svcDir%\pom.xml" (
  echo [%svcName%] project not found: %svcDir%
  exit /b 1
)

echo [%svcName%] checking port %svcPort%...
for /f "tokens=5" %%p in ('netstat -ano ^| findstr /R /C:":%svcPort% .*LISTENING"') do (
  echo [%svcName%] stopping existing process on port %svcPort%, PID=%%p ...
  taskkill /F /PID %%p >nul 2>&1
)
timeout /t 2 /nobreak >nul 2>&1

set "port_busy=0"
for /f %%c in ('netstat -ano ^| findstr /R /C:":%svcPort% .*LISTENING" ^| find /c ":"') do set "port_busy=%%c"
if not "!port_busy!"=="0" (
  echo [%svcName%] port %svcPort% is still in use, start canceled.
  exit /b 1
)

echo [%svcName%] starting...
start "%svcName%" cmd /k "cd /d ""%svcDir%"" && %mvnCmd% %svcRunArgs%"
exit /b 0
