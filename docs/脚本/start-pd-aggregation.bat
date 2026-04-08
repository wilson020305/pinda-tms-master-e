@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo Starting pd-aggregation Service
echo.

set "scriptDir=%~dp0"
for %%i in ("%scriptDir%..\..") do set "root=%%~fi"
set "serviceDir=%root%\pd-aggregation"
set "port=8191"
set "mvnCmd="

if not exist "%serviceDir%\pom.xml" (
  echo pd-aggregation project not found: %serviceDir%
  pause
  exit /b 1
)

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

echo Project: %serviceDir%
echo Maven: %mvnCmd%
echo Please ensure MySQL, Redis, and Nacos are running
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Checking port %port%...
for /f "tokens=5" %%p in ('netstat -ano ^| findstr /R /C:":%port% .*LISTENING"') do (
  echo Stopping existing process on port %port%, PID=%%p ...
  taskkill /F /PID %%p >nul 2>&1
)
timeout /t 2 /nobreak >nul 2>&1

set "port_busy=0"
for /f %%c in ('netstat -ano ^| findstr /R /C:":%port% .*LISTENING" ^| find /c ":"') do set "port_busy=%%c"
if not "%port_busy%"=="0" (
  echo Port %port% is still in use, pd-aggregation start canceled.
  pause
  exit /b 1
)

echo Starting pd-aggregation...
start "pd-aggregation" cmd /k "cd /d ""%serviceDir%"" && %mvnCmd% clean spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"

echo.
echo pd-aggregation start command sent.
echo Access: http://localhost:8191/tms-api/actuator/health
echo.
pause
