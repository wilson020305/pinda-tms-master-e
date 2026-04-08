package com.itheima.pinda.monitor.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.monitor.entity.SystemAlert;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 系统告警服务接口
 */
public interface ISystemAlertService extends IService<SystemAlert> {

    /**
     * 分页查询告警
     */
    Map<String, Object> page(Map<String, Object> params);

    /**
     * 根据告警类型查询告警列表
     */
    List<SystemAlert> listByAlertType(String alertType);

    /**
     * 根据告警级别查询告警列表
     */
    List<SystemAlert> listByAlertLevel(Integer alertLevel);

    /**
     * 根据状态查询告警列表
     */
    List<SystemAlert> listByStatus(Integer status);

    /**
     * 根据时间范围查询告警列表
     */
    List<SystemAlert> listByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 统计告警数量
     */
    Map<String, Object> countAlerts(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 查询未处理的告警
     */
    List<SystemAlert> listUnhandledAlerts();

    /**
     * 处理告警
     */
    void handleAlert(Long id, String handler, String handleResult);

    /**
     * 忽略告警
     */
    void ignoreAlert(Long id, String handler);

    /**
     * 批量处理告警
     */
    void batchHandleAlerts(List<Long> ids, String handler, String handleResult);

    /**
     * 发送告警通知
     */
    void sendAlertNotification(SystemAlert alert);

    /**
     * 创建告警
     */
    void createAlert(String alertCode, String alertName, String alertType, 
                    Integer alertLevel, String alertSource, String alertContent, 
                    String alertDetail);

    /**
     * 清理过期告警
     */
    void cleanExpiredAlerts();
}
