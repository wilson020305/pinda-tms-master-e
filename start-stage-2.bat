@echo off
echo Starting Auth Server...
start "Auth" java -Xms128m -Xmx256m -jar pd-authority/pd-apps/pd-auth/pd-auth-server/target/pd-auth-server.jar
timeout /t 15

echo Starting User Server...
start "User" java -Xms128m -Xmx256m -jar pd-user/target/pd-user.jar

echo Starting Base Server...
start "Base" java -Xms128m -Xmx256m -jar pd-base/target/pd-base.jar

echo Starting Gateway Server...
start "Gateway" java -Xms128m -Xmx256m -jar pd-authority/pd-apps/pd-gateway/target/pd-gateway.jar

echo Starting Aggregation Server...
start "Agg" java -Xms256m -Xmx512m -jar pd-aggregation/target/pd-aggregation.jar

echo Starting OMS Server...
start "OMS" java -Xms128m -Xmx256m -jar pd-oms/target/pd-oms.jar

echo All Services Started.
