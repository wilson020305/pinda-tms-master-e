package com.itheima.pinda.monitor.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.monitor.entity.SystemLog;

import java.util.List;

/**
 * 系统日志服务接口
 * 
 * @author itheima
 * @since 2024-01-01
 */
public interface ISystemLogService extends IService<SystemLog> {
    
    /**
     * 获取系统日志列表
     * 
     * @param level 日志级别
     * @param serviceName 服务名称
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 日志列表
     */
    List<SystemLog> getSystemLogs(String level, String serviceName, String startTime, String endTime);
    
    /**
     * 清理系统日志
     * 
     * @param keepDays 保留天数
     */
    void cleanSystemLogs(Integer keepDays);
}
