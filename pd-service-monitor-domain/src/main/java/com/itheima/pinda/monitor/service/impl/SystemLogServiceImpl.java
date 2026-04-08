package com.itheima.pinda.monitor.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.monitor.entity.SystemLog;
import com.itheima.pinda.monitor.mapper.SystemLogMapper;
import com.itheima.pinda.monitor.service.ISystemLogService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统日志服务实现类
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Service
public class SystemLogServiceImpl extends ServiceImpl<SystemLogMapper, SystemLog> implements ISystemLogService {
    
    @Override
    public List<SystemLog> getSystemLogs(String level, String serviceName, String startTime, String endTime) {
        QueryWrapper<SystemLog> queryWrapper = new QueryWrapper<>();
        if (level != null && !level.isEmpty()) {
            queryWrapper.eq("level", level);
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
    public void cleanSystemLogs(Integer keepDays) {
        // 清理指定天数之前的日志
        // 这里可以实现具体的清理逻辑
    }
}
