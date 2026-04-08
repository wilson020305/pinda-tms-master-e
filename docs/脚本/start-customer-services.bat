@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo Starting Customer Services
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
echo   1) build pd-user dependencies
echo   2) pd-base (8185)
echo   3) pd-user (8186)
echo   4) pd-aggregation (8191)
echo   5) pd-admin-ui (3000)
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Starting services...
echo.
set "failedServices="
set "JAVA_TOOL_OPTIONS=-Xms64m -Xmx256m"
set "MAVEN_OPTS=-Xms64m -Xmx256m"

echo [1/5] Building pd-user dependencies...
call cmd /c "cd /d %root% && %mvnCmd% -f pd-user/pom.xml -am -DskipTests compile"
if errorlevel 1 (
  echo pd-user dependency build failed, continue.
  set "failedServices=!failedServices! pd-user-deps"
)

call :start_service "pd-base" "%root%\pd-base" 8185 "spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-base start failed, continue.
  set "failedServices=!failedServices! pd-base"
)
timeout /t 8 >nul 2>&1

call :start_service "pd-user" "%root%\pd-user" 8186 "spring-boot:run -Dspring-boot.run.profiles=local -Dspring.cloud.nacos.config.enabled=false -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-user start failed, continue.
  set "failedServices=!failedServices! pd-user"
)
timeout /t 8 >nul 2>&1

call :start_service "pd-aggregation" "%root%\pd-aggregation" 8191 "clean spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-aggregation start failed, continue.
  set "failedServices=!failedServices! pd-aggregation"
)
timeout /t 8 >nul 2>&1

echo [5/5] Starting pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run dev"

echo.
echo Customer services started!
echo.
echo Customer list page: http://localhost:3000/#/customer/list
echo Base health: http://localhost:8185/base-api/actuator/health
echo User health: http://localhost:8186/user-api/actuator/health
echo Aggregation health: http://localhost:8191/tms-api/actuator/health
if not "%failedServices%"=="" (
  echo.
  echo Some services failed to start:%failedServices%
  pause
  exit /b 1
)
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
set "port_busy=0"
for /f %%c in ('netstat -ano ^| findstr /R /C:":%svcPort% .*LISTENING" ^| find /c ":"') do set "port_busy=%%c"
if not "!port_busy!"=="0" (
  echo [%svcName%] port %svcPort% is already in use, skip start.
  exit /b 0
)

echo [%svcName%] starting...
start "%svcName%" cmd /k "cd /d ""%svcDir%"" && %mvnCmd% %svcRunArgs%"
exit /b 0
