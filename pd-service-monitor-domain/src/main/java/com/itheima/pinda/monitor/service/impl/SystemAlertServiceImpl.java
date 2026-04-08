package com.itheima.pinda.monitor.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.monitor.entity.SystemAlert;
import com.itheima.pinda.monitor.mapper.SystemAlertMapper;
import com.itheima.pinda.monitor.service.ISystemAlertService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

/**
 * 系统告警服务实现类
 *
 * @author itheima
 * @since 2024-01-01
 */
@Service
public class SystemAlertServiceImpl extends ServiceImpl<SystemAlertMapper, SystemAlert> implements ISystemAlertService {

    @Override
    public Map<String, Object> page(Map<String, Object> params) {
        // 模拟分页数据
        Map<String, Object> result = new HashMap<>();
        result.put("total", 0);
        result.put("records", new ArrayList<>());
        result.put("current", 1);
        result.put("size", 10);
        return result;
    }

    @Override
    public List<SystemAlert> listByAlertType(String alertType) {
        QueryWrapper<SystemAlert> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("alert_type", alertType);
        return list(queryWrapper);
    }

    @Override
    public List<SystemAlert> listByAlertLevel(Integer alertLevel) {
        QueryWrapper<SystemAlert> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("alert_level", alertLevel);
        return list(queryWrapper);
    }

    @Override
    public List<SystemAlert> listByStatus(Integer status) {
        QueryWrapper<SystemAlert> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", status);
        return list(queryWrapper);
    }

    @Override
    public List<SystemAlert> listByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        QueryWrapper<SystemAlert> queryWrapper = new QueryWrapper<>();
        queryWrapper.between("create_time", startTime, endTime);
        return list(queryWrapper);
    }

    @Override
    public Map<String, Object> countAlerts(LocalDateTime startTime, LocalDateTime endTime) {
        Map<String, Object> result = new HashMap<>();
        result.put("total", 0);
        result.put("critical", 0);
        result.put("warning", 0);
        result.put("info", 0);
        return result;
    }

    @Override
    public List<SystemAlert> listUnhandledAlerts() {
        QueryWrapper<SystemAlert> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 0); // 0表示未处理
        return list(queryWrapper);
    }

    @Override
    public void handleAlert(Long id, String handler, String handleResult) {
        SystemAlert alert = getById(id);
        if (alert != null) {
            alert.setStatus(1); // 1表示已处理
            alert.setHandler(handler);
            alert.setHandleResult(handleResult);
            alert.setHandleTime(LocalDateTime.now());
            updateById(alert);
        }
    }

    @Override
    public void ignoreAlert(Long id, String handler) {
        SystemAlert alert = getById(id);
        if (alert != null) {
            alert.setStatus(2); // 2表示已忽略
            alert.setHandler(handler);
            alert.setHandleTime(LocalDateTime.now());
            updateById(alert);
        }
    }

    @Override
    public void batchHandleAlerts(List<Long> ids, String handler, String handleResult) {
        for (Long id : ids) {
            handleAlert(id, handler, handleResult);
        }
    }

    @Override
    public void sendAlertNotification(SystemAlert alert) {
        // 发送告警通知的逻辑
        // 可以通过邮件、短信、钉钉等方式发送
    }

    @Override
    public void createAlert(String alertCode, String alertName, String alertType,
                           Integer alertLevel, String alertSource, String alertContent,
                           String alertDetail) {
        SystemAlert alert = new SystemAlert();
        alert.setAlertCode(alertCode);
        alert.setAlertName(alertName);
        alert.setAlertType(alertType);
        alert.setAlertLevel(alertLevel);
        alert.setAlertSource(alertSource);
        alert.setAlertContent(alertContent);
        alert.setAlertDetail(alertDetail);
        alert.setStatus(0); // 未处理
        alert.setCreateTime(LocalDateTime.now());
        save(alert);
    }

    @Override
    public void cleanExpiredAlerts() {
        // 清理30天前的告警记录
        LocalDateTime expiredTime = LocalDateTime.now().minusDays(30);
        QueryWrapper<SystemAlert> queryWrapper = new QueryWrapper<>();
        queryWrapper.lt("create_time", expiredTime);
        remove(queryWrapper);
    }
}
