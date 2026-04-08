@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

echo Starting Waybill Services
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
echo   1) pd-base (8185)
echo   2) pd-resource (8202)
echo   3) pd-oms (8187)
echo   4) pd-dispatch (8194)
echo   5) pd-work (8192)
echo   6) pd-aggregation (8191)
echo   7) pd-web-manager (8161)
echo   8) pd-admin-ui (3000)
echo.

set /p go="Continue? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo Starting services...
echo.
set "failedServices="

call :start_service "pd-base" "%root%\pd-base" 8185 "spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-base start failed, continue.
  set "failedServices=!failedServices! pd-base"
)
timeout /t 8 >nul 2>&1

call :start_service "pd-resource" "%root%\pd-resource" 8202 "spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-resource start failed, continue.
  set "failedServices=!failedServices! pd-resource"
)
timeout /t 8 >nul 2>&1

call :start_service "pd-oms" "%root%\pd-oms" 8187 "spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-oms start failed, continue.
  set "failedServices=!failedServices! pd-oms"
)
timeout /t 8 >nul 2>&1

call :start_service "pd-dispatch" "%root%\pd-dispatch" 8194 "clean spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-dispatch start failed, continue.
  set "failedServices=!failedServices! pd-dispatch"
)
timeout /t 8 >nul 2>&1

call :start_service "pd-work" "%root%\pd-work" 8192 "spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-work start failed, continue.
  set "failedServices=!failedServices! pd-work"
)
timeout /t 8 >nul 2>&1

call :start_service "pd-aggregation" "%root%\pd-aggregation" 8191 "clean spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-aggregation start failed, continue.
  set "failedServices=!failedServices! pd-aggregation"
)
timeout /t 8 >nul 2>&1

echo [7/8] Building web-manager dependencies...
call cmd /c "cd /d %root% && %mvnCmd% -pl pd-web/pd-web-manager -am -DskipTests compile"
if errorlevel 1 (
  echo pd-web-manager dependency build failed, continue.
  set "failedServices=!failedServices! pd-web-manager-deps"
)

call :start_service "pd-web-manager" "%root%\pd-web\pd-web-manager" 8161 "spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true -e"
if errorlevel 1 (
  echo pd-web-manager start failed, continue.
  set "failedServices=!failedServices! pd-web-manager"
)
timeout /t 8 >nul 2>&1

echo [8/8] Starting pd-admin-ui...
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run dev"

echo.
echo Waybill services started!
echo.
echo Waybill list page: http://localhost:3000/#/waybill/list
echo Waybill API check: http://localhost:8161/transport-order-manager/page
echo Aggregation health: http://localhost:8191/tms-api/actuator/health
echo Resource health: http://localhost:8202/actuator/health
echo Oms health: http://localhost:8187/oms-api/actuator/health
echo Dispatch health: http://localhost:8194/actuator/health
echo Work health: http://localhost:8192/work-api/actuator/health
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
