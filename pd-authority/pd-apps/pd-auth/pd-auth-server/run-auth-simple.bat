@echo off
setlocal

REM Change to this script directory
cd /d "%~dp0"

set "JAR=target\pd-auth-server.jar"
if not exist "%JAR%" (
  echo [run-auth-simple] Jar not found: %JAR%
  echo Build it first: mvn -DskipTests clean package
  exit /b 1
)

REM Disable Nacos/bootstrap and file logging to force console/file run.out
set "JAVA_OPTS=-Dspring.cloud.bootstrap.enabled=false -Dspring.cloud.nacos.config.enabled=false -Dspring.cloud.nacos.discovery.enabled=false -Dlogging.file.path= -Dlogging.file.name="

REM Spring args: simple profile, web mode, debug
set "SPRING_ARGS=--spring.profiles.active=simple --spring.main.web-application-type=servlet --debug"

echo [run-auth-simple] Starting pd-auth-server with console logging redirected to run.out ...

REM Redirect all output to run.out for diagnosis
java %JAVA_OPTS% -jar "%JAR%" %SPRING_ARGS% %* > run.out 2>&1
set "EXITCODE=%ERRORLEVEL%"

echo [run-auth-simple] Exit code: %EXITCODE%
if not exist run.out (
  echo [run-auth-simple] No run.out generated.
  exit /b %EXITCODE%
)

REM Show last lines of run.out for quick diagnostics
powershell -NoProfile -Command "Write-Host '==== tail run.out (last 200 lines) ===='; Get-Content -Path 'run.out' -Tail 200"

exit /b %EXITCODE%

