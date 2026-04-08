@echo off
echo ========================================
echo    品达TMS管理系统 - 完整版前端
echo ========================================
echo.
echo 正在启动完整版前端界面...
echo 包含完整的UI设计和功能模块
echo.

REM 检查完整版HTML文件是否存在
if not exist "index-complete.html" (
    echo 错误：找不到 index-complete.html 文件
    pause
    exit /b 1
)

REM 使用默认浏览器打开完整版HTML文件
start "" "index-complete.html"

echo.
echo ✓ 完整版前端页面已启动！
echo.
echo 功能特性：
echo • 完整的侧边栏导航菜单
echo • 现代化的仪表盘界面
echo • 响应式设计，支持移动端
echo • 实时系统状态监控
echo • 美观的统计卡片和表格
echo • 专业的UI组件和图标
echo.
echo 如果浏览器没有自动打开，请手动打开 index-complete.html 文件
echo.
echo 提示：
echo 1. 确保后端服务在 localhost:8191 运行
echo 2. 确保数据库已正确配置
echo 3. 首次加载需要网络连接下载CDN资源
echo.
pause
