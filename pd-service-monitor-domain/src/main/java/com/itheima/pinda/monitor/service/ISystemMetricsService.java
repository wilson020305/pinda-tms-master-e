package com.itheima.pinda.monitor.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.monitor.entity.SystemMetrics;

import java.util.List;
import java.util.Map;

/**
 * 系统指标服务接口
 * 
 * @author itheima
 * @since 2024-01-01
 */
public interface ISystemMetricsService extends IService<SystemMetrics> {
    
    /**
     * 获取系统指标列表
     * 
     * @param type 指标类型
     * @param serviceName 服务名称
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 指标列表
     */
    List<SystemMetrics> getSystemMetrics(String type, String serviceName, String startTime, String endTime);
    
    /**
     * 获取系统状态
     * 
     * @return 系统状态信息
     */
    Map<String, Object> getSystemStatus();
}
