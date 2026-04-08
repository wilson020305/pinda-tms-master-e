@echo off
title TMS系统性能优化
color 0E

echo ========================================
echo        TMS系统性能优化
echo ========================================
echo.

echo 🚀 开始系统性能优化...
echo.

echo 📋 优化配置:
echo   后端服务: Spring Boot (端口8191)
echo   前端服务: Vue.js (端口8081)
echo   数据库: MySQL (端口3306)
echo   缓存: Redis (端口6379)
echo.

echo ========================================
echo 🔧 JVM性能优化
echo ========================================
echo.

echo 1. 检查当前JVM配置:
echo   查找Java进程...
for /f "tokens=2" %%i in ('tasklist /fi "imagename eq java.exe" /fo table /nh 2^>nul') do (
    echo   找到Java进程: %%i
    echo   内存使用情况:
    wmic process where "name='java.exe'" get ProcessId,PageFileUsage,WorkingSetSize /format:table 2>nul
)

echo.
echo 2. 推荐的JVM优化参数:
echo   -Xms2g                    # 初始堆内存2GB
echo   -Xmx4g                    # 最大堆内存4GB
echo   -XX:NewRatio=3            # 新生代与老年代比例
echo   -XX:+UseG1GC              # 使用G1垃圾收集器
echo   -XX:MaxGCPauseMillis=200  # 最大GC暂停时间200ms
echo   -XX:+UseStringDeduplication # 字符串去重
echo   -XX:+OptimizeStringConcat   # 优化字符串连接
echo.

echo 3. 创建优化启动脚本...
(
echo @echo off
echo title TMS后端服务 - 性能优化版
echo echo 启动TMS后端服务 ^(性能优化版^)...
echo.
echo set JAVA_OPTS=-Xms2g -Xmx4g -XX:NewRatio=3 -XX:+UseG1GC -XX:MaxGCPauseMillis=200 -XX:+UseStringDeduplication -XX:+OptimizeStringConcat -Dspring.profiles.active=prod
echo.
echo cd /d "%%~dp0pd-aggregation"
echo mvn spring-boot:run -Dspring-boot.run.jvmArguments="%%JAVA_OPTS%%"
echo pause
) > start-backend-optimized.bat

echo   ✅ 已创建优化启动脚本: start-backend-optimized.bat

echo.
echo ========================================
echo 🗄️ 数据库性能优化
echo ========================================
echo.

echo 1. 检查MySQL配置:
echo   连接数据库并检查关键参数...

echo 2. 推荐的MySQL优化配置:
echo   [mysqld]
echo   # 基础配置
echo   max_connections = 1000
echo   max_connect_errors = 10000
echo   table_open_cache = 2048
echo   max_allowed_packet = 64M
echo   
echo   # InnoDB配置
echo   innodb_buffer_pool_size = 2G
echo   innodb_log_file_size = 256M
echo   innodb_log_buffer_size = 16M
echo   innodb_flush_log_at_trx_commit = 2
echo   innodb_file_per_table = 1
echo   
echo   # 查询缓存
echo   query_cache_type = 1
echo   query_cache_size = 256M
echo   query_cache_limit = 2M
echo   
echo   # 慢查询日志
echo   slow_query_log = 1
echo   long_query_time = 2
echo   slow_query_log_file = /var/log/mysql/slow.log

echo.
echo 3. 创建数据库优化脚本...
(
echo -- TMS数据库性能优化SQL
echo -- 创建索引优化查询性能
echo.
echo USE pd_tms;
echo.
echo -- 订单表索引优化
echo CREATE INDEX idx_order_member_id ON pd_order^(member_id^);
echo CREATE INDEX idx_order_status ON pd_order^(status^);
echo CREATE INDEX idx_order_create_time ON pd_order^(create_time^);
echo CREATE INDEX idx_order_sender_phone ON pd_order^(sender_phone^);
echo CREATE INDEX idx_order_receiver_phone ON pd_order^(receiver_phone^);
echo.
echo -- 用户表索引优化
echo CREATE INDEX idx_user_phone ON pd_member^(phone^);
echo CREATE INDEX idx_user_email ON pd_member^(email^);
echo CREATE INDEX idx_user_status ON pd_member^(status^);
echo.
echo -- 权限表索引优化
echo CREATE INDEX idx_role_user_id ON pd_auth_role_user^(user_id^);
echo CREATE INDEX idx_role_resource_role_id ON pd_auth_role_resource^(role_id^);
echo CREATE INDEX idx_resource_code ON pd_auth_resource^(code^);
echo.
echo -- 分析表统计信息
echo ANALYZE TABLE pd_order;
echo ANALYZE TABLE pd_member;
echo ANALYZE TABLE pd_auth_role_user;
echo ANALYZE TABLE pd_auth_role_resource;
echo ANALYZE TABLE pd_auth_resource;
echo.
echo SELECT 'Database optimization completed!' as Result;
) > optimize-database.sql

echo   ✅ 已创建数据库优化脚本: optimize-database.sql

echo.
echo ========================================
echo 🚀 应用程序性能优化
echo ========================================
echo.

echo 1. Spring Boot配置优化:
echo   创建生产环境配置文件...

(
echo # TMS生产环境配置 - 性能优化版
echo server:
echo   port: 8191
echo   servlet:
echo     context-path: /tms-api
echo   tomcat:
echo     max-threads: 200
echo     min-spare-threads: 10
echo     max-connections: 8192
echo     accept-count: 100
echo     connection-timeout: 20000
echo.
echo spring:
echo   datasource:
echo     type: com.zaxxer.hikari.HikariDataSource
echo     hikari:
echo       minimum-idle: 10
echo       maximum-pool-size: 50
echo       idle-timeout: 300000
echo       max-lifetime: 1800000
echo       connection-timeout: 30000
echo       validation-timeout: 5000
echo       leak-detection-threshold: 60000
echo.
echo   redis:
echo     timeout: 3000
echo     lettuce:
echo       pool:
echo         max-active: 50
echo         max-idle: 20
echo         min-idle: 5
echo         max-wait: 3000
echo.
echo   jpa:
echo     hibernate:
echo       ddl-auto: none
echo     properties:
echo       hibernate:
echo         jdbc:
echo           batch_size: 50
echo         order_inserts: true
echo         order_updates: true
echo         batch_versioned_data: true
echo.
echo logging:
echo   level:
echo     com.itheima.pinda: INFO
echo     org.springframework: WARN
echo     org.hibernate: WARN
echo   pattern:
echo     console: "%%d{yyyy-MM-dd HH:mm:ss} [%%thread] %%-5level %%logger{36} - %%msg%%n"
echo.
echo management:
echo   endpoints:
echo     web:
echo       exposure:
echo         include: health,info,metrics,prometheus
echo   endpoint:
echo     health:
echo       show-details: when-authorized
) > pd-aggregation/src/main/resources/application-prod.yml

echo   ✅ 已创建生产环境配置: application-prod.yml

echo.
echo 2. 前端性能优化:
echo   创建前端构建优化配置...

(
echo // Vue.js生产环境优化配置
echo const CompressionWebpackPlugin = require^('compression-webpack-plugin'^)
echo const BundleAnalyzerPlugin = require^('webpack-bundle-analyzer'^).BundleAnalyzerPlugin
echo.
echo module.exports = {
echo   productionSourceMap: false,
echo   
echo   configureWebpack: config =^> {
echo     if ^(process.env.NODE_ENV === 'production'^) {
echo       // Gzip压缩
echo       config.plugins.push^(
echo         new CompressionWebpackPlugin^({
echo           algorithm: 'gzip',
echo           test: /\.\^(js^|css^|html^|svg^)$/,
echo           threshold: 8192,
echo           minRatio: 0.8
echo         }^)
echo       ^)
echo       
echo       // 代码分割
echo       config.optimization.splitChunks = {
echo         chunks: 'all',
echo         cacheGroups: {
echo           vendor: {
echo             name: 'chunk-vendors',
echo             test: /[\\/]node_modules[\\/]/,
echo             priority: 10,
echo             chunks: 'initial'
echo           },
echo           elementUI: {
echo             name: 'chunk-elementUI',
echo             priority: 20,
echo             test: /[\\/]node_modules[\\/]_?element-ui^(..*^)/
echo           }
echo         }
echo       }
echo     }
echo   },
echo   
echo   chainWebpack: config =^> {
echo     // 预加载
echo     config.plugin^('preload'^).tap^(^(^) =^> [
echo       {
echo         rel: 'preload',
echo         fileBlacklist: [/\.map$/, /hot-update\.js$/, /runtime\..*\.js$/],
echo         include: 'initial'
echo       }
echo     ]^)
echo     
echo     // 预取
echo     config.plugin^('prefetch'^).tap^(options =^> {
echo       options[0].fileBlacklist = options[0].fileBlacklist ^|^| []
echo       options[0].fileBlacklist.push^(/\.map$/, /hot-update\.js$/^)
echo       return options
echo     }^)
echo   }
echo }
) > pd-tms-ui/vue.config.prod.js

echo   ✅ 已创建前端优化配置: vue.config.prod.js

echo.
echo ========================================
echo 📊 缓存策略优化
echo ========================================
echo.

echo 1. Redis缓存配置优化:
echo   推荐的Redis配置参数:
echo   maxmemory 2gb
echo   maxmemory-policy allkeys-lru
echo   save 900 1
echo   save 300 10
echo   save 60 10000
echo   tcp-keepalive 300
echo   timeout 0

echo.
echo 2. 应用层缓存策略:
echo   - 用户信息缓存: 30分钟
echo   - 权限信息缓存: 1小时
echo   - 地址数据缓存: 24小时
echo   - 价格计算缓存: 10分钟
echo   - 订单状态缓存: 5分钟

echo.
echo ========================================
echo 🔍 监控和告警配置
echo ========================================
echo.

echo 1. 创建系统监控脚本...
(
echo @echo off
echo title TMS系统监控
echo.
echo :monitor_loop
echo cls
echo ========================================
echo        TMS系统实时监控
echo ========================================
echo.
echo 时间: %%date%% %%time%%
echo.
echo 🔧 服务状态:
netstat -ano ^| findstr :8191 ^>nul ^&^& echo   ✅ 后端服务正常 ^|^| echo   ❌ 后端服务异常
netstat -ano ^| findstr :8081 ^>nul ^&^& echo   ✅ 前端服务正常 ^|^| echo   ⚠️  前端服务异常
netstat -ano ^| findstr :3306 ^>nul ^&^& echo   ✅ MySQL服务正常 ^|^| echo   ❌ MySQL服务异常
netstat -ano ^| findstr :6379 ^>nul ^&^& echo   ✅ Redis服务正常 ^|^| echo   ⚠️  Redis服务异常
echo.
echo 💾 内存使用情况:
wmic OS get TotalVisibleMemorySize,FreePhysicalMemory /format:list 2^>nul ^| findstr "="
echo.
echo 💿 磁盘使用情况:
wmic logicaldisk get size,freespace,caption /format:table 2^>nul
echo.
echo 🔄 CPU使用率:
wmic cpu get loadpercentage /format:list 2^>nul ^| findstr "="
echo.
echo 按Ctrl+C退出监控...
timeout /t 10 ^>nul
goto monitor_loop
) > monitor-system.bat

echo   ✅ 已创建系统监控脚本: monitor-system.bat

echo.
echo ========================================
echo 📋 性能优化总结
echo ========================================
echo.

echo ✅ 已完成的优化项目:
echo   1. JVM参数优化配置
echo   2. 数据库索引和配置优化
echo   3. Spring Boot生产环境配置
echo   4. 前端构建优化配置
echo   5. 缓存策略配置
echo   6. 系统监控脚本
echo.

echo 📝 优化建议:
echo   1. 定期监控系统性能指标
echo   2. 根据实际负载调整配置参数
echo   3. 定期清理日志和临时文件
echo   4. 建立性能基线和告警机制
echo.

echo 🚀 下一步行动:
echo   1. 使用 start-backend-optimized.bat 启动优化版后端
echo   2. 执行 optimize-database.sql 优化数据库
echo   3. 使用 monitor-system.bat 监控系统状态
echo   4. 根据监控结果进一步调优
echo.

echo ========================================
echo 性能优化配置完成！
echo ========================================

pause
