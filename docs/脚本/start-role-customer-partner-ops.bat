@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul 2>&1

set "root=D:\pinda-tms-master-e\pinda-tms-master-e"
set "roleName=瀹㈡埛涓庝紮浼翠笓鍛?
set "username=customer_partner_ops"
set "password=123456"

echo ==============================
echo  瑙掕壊鍚姩鑴氭�?- %roleName%
echo ==============================
echo.
echo [璇存槑] 鏈剼鏈細鍚姩锛?echo   1) pd-auth-server (8764, profile=simple)
echo   2) pd-admin-ui (3000)
echo.
echo [鐧诲綍淇℃伅]
echo   瑙掕壊锛?roleName%
echo   鐢ㄦ埛鍚嶏細%username%
echo   瀵嗙爜锛?password%
echo.
echo [涓枃鎻愮ず涓嶅奖鍝嶅惎鍔紝浠呯敤浜庤鏄�?echo.

set /p go="鏄惁缁х画鍚姩? (Y/N): "
if /i "%go%" neq "Y" exit /b 0

echo.
echo [1/2] 鍚�?pd-auth-server...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=8764; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
start "pd-auth-server" cmd /k "cd /d %root%\pd-authority\pd-apps\pd-auth\pd-auth-server && mvn spring-boot:run -Dspring-boot.run.profiles=simple -Dmaven.test.skip=true"
timeout /t 10 >nul 2>&1

echo [2/2] 鍚�?pd-admin-ui...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$port=3000; $pids=Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue | Select-Object -ExpandProperty OwningProcess -Unique; foreach($p in $pids){ Write-Host ('Stopping existing process on port ' + $port + ', PID=' + $p + ' ...'); Stop-Process -Id $p -Force -ErrorAction SilentlyContinue }; Start-Sleep -Seconds 2"
start "pd-admin-ui" cmd /k "cd /d %root%\pd-admin-ui && npm run dev"

echo.
echo 鍚姩鍛戒护宸插彂閫侊紝璇峰湪鐧诲綍椤电偣鍑汇€屽鎴蜂笌浼欎即涓撳憳涓€閿～鍏呫€嶃�?echo 鐧诲綍椤碉細http://localhost:3000/#/login
echo.
start "" "http://localhost:3000/#/login"
pause
