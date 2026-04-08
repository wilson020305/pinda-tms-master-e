package com.itheima.pinda.monitor.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.monitor.entity.SystemLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 系统日志Mapper接口
 */
@Mapper
public interface SystemLogMapper extends BaseMapper<SystemLog> {

    /**
     * 根据日志类型查询日志列表
     */
    List<SystemLog> selectByLogType(@Param("logType") String logType);

    /**
     * 根据日志级别查询日志列表
     */
    List<SystemLog> selectByLogLevel(@Param("logLevel") String logLevel);

    /**
     * 根据操作用户查询日志列表
     */
    List<SystemLog> selectByOperator(@Param("operator") String operator);

    /**
     * 根据时间范围查询日志列表
     */
    List<SystemLog> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                     @Param("endTime") LocalDateTime endTime);

    /**
     * 根据模块名称查询日志列表
     */
    List<SystemLog> selectByModuleName(@Param("moduleName") String moduleName);

    /**
     * 统计日志数量
     */
    Map<String, Object> countLogs(@Param("startTime") LocalDateTime startTime, 
                                 @Param("endTime") LocalDateTime endTime);

    /**
     * 查询错误日志
     */
    List<SystemLog> selectErrorLogs(@Param("startTime") LocalDateTime startTime, 
                                   @Param("endTime") LocalDateTime endTime);

    /**
     * 清理过期日志
     */
    int cleanExpiredLogs(@Param("expireTime") LocalDateTime expireTime);
}
