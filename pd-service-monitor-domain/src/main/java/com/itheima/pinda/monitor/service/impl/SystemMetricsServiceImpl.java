package com.itheima.pinda.monitor.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.monitor.entity.SystemMetrics;
import com.itheima.pinda.monitor.mapper.SystemMetricsMapper;
import com.itheima.pinda.monitor.service.ISystemMetricsService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 系统指标服务实现类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Service
public class SystemMetricsServiceImpl extends ServiceImpl<SystemMetricsMapper, SystemMetrics> implements ISystemMetricsService {
    
    @Override
    public List<SystemMetrics> getSystemMetrics(String type, String serviceName, String startTime, String endTime) {
        QueryWrapper<SystemMetrics> queryWrapper = new QueryWrapper<>();
        if (type != null && !type.isEmpty()) {
            queryWrapper.eq("type", type);
        }
        if (serviceName != null && !serviceName.isEmpty()) {
            queryWrapper.eq("service_name", serviceName);
        }
        if (startTime != null && !startTime.isEmpty()) {
            queryWrapper.ge("create_time", startTime);
        }
        if (endTime != null && !endTime.isEmpty()) {
            queryWrapper.le("create_time", endTime);
        }
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }
    
    @Override
    public Map<String, Object> getSystemStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("status", "RUNNING");
        status.put("timestamp", System.currentTimeMillis());
        status.put("version", "1.0.0");
        return status;
    }
}
