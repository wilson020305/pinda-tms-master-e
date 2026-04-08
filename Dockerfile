# 使用更新的OpenJDK镜像
FROM openjdk:8-jre-alpine

# 设置维护者信息
LABEL maintainer="TMS开发团队 <tms@pinda.com>"
LABEL version="1.0.0"
LABEL description="品达TMS物流管理系统"

# 设置环境变量
ENV JAVA_OPTS="-Xmx512m -Xms256m -XX:+UseG1GC -XX:+PrintGCDetails -XX:+PrintGCTimeStamps -XX:+PrintGCApplicationStoppedTime -XX:+PrintHeapAtGC -XX:+UseGCLogFileRotation -XX:NumberOfGCLogFiles=5 -XX:GCLogFileSize=30m"
ENV TZ=Asia/Shanghai
ENV LANG=C.UTF-8

# 安装必要的工具
RUN apk add --no-cache \
    curl \
    bash \
    tzdata \
    && ln -snf /usr/share/zoneinfo/$TZ /etc/localtime \
    && echo $TZ > /etc/timezone

# 创建应用目录和用户
RUN addgroup -g 1000 tms && \
    adduser -D -s /bin/bash -u 1000 -G tms tms

# 设置工作目录
WORKDIR /app

# 复制应用文件
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# 创建日志目录
RUN mkdir -p /app/logs && \
    chown -R tms:tms /app

# 切换到非root用户
USER tms

# 健康检查
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# 暴露端口
EXPOSE 8080

# 启动应用
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar app.jar"]