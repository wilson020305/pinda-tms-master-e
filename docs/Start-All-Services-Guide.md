# 品达TMS 本地一键启动与联调指南（小白可用）

## 1. 环境准备
- JDK 1.8（JAVA_HOME 配置正确）
- Maven 3.6+
- Node.js 14/16（已带 npm）
- MySQL（本地：jdbc:mysql://localhost:3306/pinda_tms，root/123456）
- Redis（本地：localhost:6379）

## 2. 统一构建（跳过测试）
在仓库根目录执行：
- Windows PowerShell
  mvn -q -DskipTests -pl pd-user,pd-base,pd-aggregation,pd-cargo,pd-authority/pd-apps/pd-gateway -am clean package

## 3. 启动顺序（推荐）
1) 基础服务：
   - pd-base → 8185 /base-api
   - pd-user → 8186 /user-api
2) 聚合与业务：
   - pd-aggregation → 8191 /tms-api
   - pd-cargo → 8195 /cargo-api
3) 网关：
   - pd-gateway → 8760 /api/gate
4) 前端：
   - pd-admin-ui → 默认 8082

## 4. 启动命令（示例）
- 在根目录 PowerShell：
  Start-Process -NoNewWindow java -ArgumentList '-jar','pd-base/target/pd-base.jar'
  Start-Process -NoNewWindow java -ArgumentList '-jar','pd-user/target/pd-user.jar'
  Start-Process -NoNewWindow java -ArgumentList '-jar','pd-aggregation/target/pd-aggregation.jar'
  Start-Process -NoNewWindow java -ArgumentList '-jar','pd-cargo/target/pd-cargo.jar'
  Start-Process -NoNewWindow java -ArgumentList '-jar','pd-authority/pd-apps/pd-gateway/target/pd-gateway.jar'

- 前端（在 pd-admin-ui 目录）：
  npm run dev

## 5. 健康检查
- 直连
  - http://localhost:8185/base-api/actuator/health
  - http://localhost:8186/user-api/actuator/health
  - http://localhost:8191/tms-api/api-info
  - http://localhost:8195/cargo-api/v2/api-docs
- 经网关
  - http://localhost:8760/api/gate/base/actuator/health
  - http://localhost:8760/api/gate/user/actuator/health
  - http://localhost:8760/api/gate/tms/api-info
  - http://localhost:8760/api/gate/cargo/v2/api-docs
- Swagger 聚合
  - http://localhost:8760/api/gate/doc.html

## 6. 前端代理与网关映射（已内置）
- 前端开发代理：/api → http://localhost:8760/api/gate/tms
- 网关路由（示例）：
  - /user/** → 8186 /user-api
  - /base/** → 8185 /base-api
  - /tms/** → 8191 /tms-api
  - /cargo/** → 8195 /cargo-api

## 7. 常见问题与解决
- Nacos 连接告警：已在本地禁用服务发现与配置，不影响运行
- 401/鉴权失败（本地联调）：dev 环境已绕过鉴权过滤与 token 校验
- 404（前端接口）：确认前端代理到 8760，且网关路由存在对应微服务
- 502/超时：确认目标微服务已启动，端口/上下文是否一致

## 8. 示例验证
- 仪表盘数据（经网关→聚合服务）：
  - http://localhost:8760/api/gate/tms/anno/dashboard/data
- 货物分页（经网关→cargo）：
  - http://localhost:8760/api/gate/cargo/cargo/page?current=1&size=10
- 新增货物（POST，经网关→cargo）：
  - URL: http://localhost:8760/api/gate/cargo/cargo
  - Body:
    {
      "name": "测试货物A",
      "category": "NORMAL",
      "type": "PACKAGE",
      "length": 30,
      "width": 20,
      "height": 10,
      "weight": 1.5
    }

## 9. 端口与上下文一览
- pd-base: 8185 /base-api
- pd-user: 8186 /user-api
- pd-aggregation: 8191 /tms-api
- pd-cargo: 8195 /cargo-api
- pd-gateway: 8760 /api/gate
- 前端：8082

如需完整批量启动脚本，可在确认本机端口不冲突后继续完善。
