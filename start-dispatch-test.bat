@echo off
set LOG_DIR=d:\pinda-tms-master-e\pinda-tms-master-e\logs\microservices
if not exist "%LOG_DIR%" mkdir "%LOG_DIR%"

echo Starting pd-resource...
start "pd-resource" cmd /k "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-resource && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"

echo Starting pd-dispatch...
start "pd-dispatch" cmd /k "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-dispatch && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"

echo Starting pd-aggregation...
start "pd-aggregation" cmd /k "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-aggregation && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"

echo Starting pd-web-manager...
start "pd-web-manager" cmd /k "cd /d d:\pinda-tms-master-e\pinda-tms-master-e\pd-web\pd-web-manager && mvn spring-boot:run -Dspring-boot.run.profiles=local -Dmaven.test.skip=true"

echo All requested services have been started in new windows.
