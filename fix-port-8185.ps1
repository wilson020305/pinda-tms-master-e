# ===============================================
# 修复端口 8185 被占用的问题
# ===============================================

Write-Host "===============================================" -ForegroundColor Cyan
Write-Host "  修复端口 8185 被占用的问题" -ForegroundColor Cyan
Write-Host "===============================================" -ForegroundColor Cyan
Write-Host ""

# 检查端口占用情况
Write-Host "[检查] 检查端口 8185 的占用情况..." -ForegroundColor Yellow
$portInfo = netstat -ano | findstr ":8185"

if ($portInfo) {
    Write-Host "[发现] 端口 8185 被占用:" -ForegroundColor Red
    Write-Host $portInfo -ForegroundColor Gray
    Write-Host ""
    
    # 提取 PID
    $pid = $portInfo -split '\s+' | Select-Object -Last 1
    Write-Host "[信息] 占用进程 PID: $pid" -ForegroundColor Yellow
    Write-Host ""
    
    Write-Host "选择解决方案:" -ForegroundColor Cyan
    Write-Host "  1. 杀死占用进程 (PID: $pid)" -ForegroundColor Gray
    Write-Host "  2. 修改 pd-base 端口为 8186" -ForegroundColor Gray
    Write-Host "  3. 修改 pd-base 端口为 8187" -ForegroundColor Gray
    Write-Host ""
    
    $choice = Read-Host "请选择 (1/2/3)"
    
    switch ($choice) {
        "1" {
            Write-Host ""
            Write-Host "[执行] 杀死进程 $pid..." -ForegroundColor Yellow
            taskkill /PID $pid /F
            
            if ($LASTEXITCODE -eq 0) {
                Write-Host "[成功] 进程已杀死，端口 8185 已释放" -ForegroundColor Green
            } else {
                Write-Host "[失败] 杀死进程失败，请以管理员身份运行此脚本" -ForegroundColor Red
            }
        }
        "2" {
            Write-Host ""
            Write-Host "[执行] 修改 pd-base 端口为 8186..." -ForegroundColor Yellow
            $configFile = "D:\pinda-tms-master-e\pinda-tms-master-e\pd-base\src\main\resources\application.yml"
            
            if (Test-Path $configFile) {
                $content = Get-Content $configFile -Raw
                $newContent = $content -replace "port: 8185", "port: 8186"
                Set-Content $configFile $newContent -Encoding UTF8
                Write-Host "[成功] pd-base 端口已修改为 8186" -ForegroundColor Green
                Write-Host "[提示] 请重新启动 pd-base 服务" -ForegroundColor Yellow
            } else {
                Write-Host "[失败] 配置文件不存在: $configFile" -ForegroundColor Red
            }
        }
        "3" {
            Write-Host ""
            Write-Host "[执行] 修改 pd-base 端口为 8187..." -ForegroundColor Yellow
            $configFile = "D:\pinda-tms-master-e\pinda-tms-master-e\pd-base\src\main\resources\application.yml"
            
            if (Test-Path $configFile) {
                $content = Get-Content $configFile -Raw
                $newContent = $content -replace "port: 8185", "port: 8187"
                Set-Content $configFile $newContent -Encoding UTF8
                Write-Host "[成功] pd-base 端口已修改为 8187" -ForegroundColor Green
                Write-Host "[提示] 请重新启动 pd-base 服务" -ForegroundColor Yellow
            } else {
                Write-Host "[失败] 配置文件不存在: $configFile" -ForegroundColor Red
            }
        }
        default {
            Write-Host "[取消] 未选择任何操作" -ForegroundColor Yellow
        }
    }
} else {
    Write-Host "[信息] 端口 8185 未被占用" -ForegroundColor Green
}

Write-Host ""
Write-Host "按任意键继续..." -ForegroundColor Yellow
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
