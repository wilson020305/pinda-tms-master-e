@echo off
set LOG_DIR=d:\pinda-tms-master-e\pinda-tms-master-e\logs\microservices
if not exist "%LOG_DIR%" mkdir "%LOG_DIR%"

echo Starting pd-base...
start "pd-base" cmd /c "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-base && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true > \"%LOG_DIR%\pd-base.log\" 2>&1"

echo Starting pd-oms...
start "pd-oms" cmd /c "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-oms && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true > \"%LOG_DIR%\pd-oms.log\" 2>&1"

echo Starting pd-user...
start "pd-user" cmd /c "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-user && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true > \"%LOG_DIR%\pd-user.log\" 2>&1"

echo Starting pd-work...
start "pd-work" cmd /c "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-work && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true > \"%LOG_DIR%\pd-work.log\" 2>&1"

echo Starting pd-dispatch...
start "pd-dispatch" cmd /c "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-dispatch && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true > \"%LOG_DIR%\pd-dispatch.log\" 2>&1"

echo All requested services have been started in new windows.
