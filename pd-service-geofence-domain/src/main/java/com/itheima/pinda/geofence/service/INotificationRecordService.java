package com.itheima.pinda.geofence.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.geofence.entity.NotificationRecord;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 通知记录Service接口
 */
public interface INotificationRecordService extends IService<NotificationRecord> {

    /**
     * 分页查询通知记录列表
     */
    IPage<NotificationRecord> getNotificationPage(Integer page, Integer size, String notificationType,
                                                 String notificationMethod, String receiverType,
                                                 String status, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 创建通知记录
     */
    NotificationRecord createNotification(NotificationRecord notification);

    /**
     * 发送通知
     */
    boolean sendNotification(Long notificationId);

    /**
     * 批量发送通知
     */
    boolean sendBatchNotifications(List<Long> notificationIds);

    /**
     * 重试发送失败的通知
     */
    boolean retryFailedNotification(Long notificationId);

    /**
     * 根据事件ID查询通知记录
     */
    List<NotificationRecord> getNotificationsByEventId(Long eventId);

    /**
     * 根据接收人ID查询通知记录
     */
    List<NotificationRecord> getNotificationsByReceiverId(Long receiverId);

    /**
     * 根据接收人手机号查询通知记录
     */
    List<NotificationRecord> getNotificationsByReceiverPhone(String receiverPhone);

    /**
     * 根据接收人邮箱查询通知记录
     */
    List<NotificationRecord> getNotificationsByReceiverEmail(String receiverEmail);

    /**
     * 查询待发送的通知
     */
    List<NotificationRecord> getPendingNotifications();

    /**
     * 查询发送失败的通知
     */
    List<NotificationRecord> getFailedNotifications();

    /**
     * 查询需要重试的通知
     */
    List<NotificationRecord> getRetryNotifications();

    /**
     * 统计通知发送情况
     */
    int countNotifications(String notificationType, String status, LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 批量更新通知状态
     */
    boolean updateBatchStatus(List<Long> ids, String status);

    /**
     * 生成通知编码
     */
    String generateNotificationCode();

    /**
     * 发送短信通知
     */
    boolean sendSmsNotification(String phone, String content);

    /**
     * 发送邮件通知
     */
    boolean sendEmailNotification(String email, String subject, String content);

    /**
     * 发送APP推送通知
     */
    boolean sendPushNotification(Long userId, String title, String content);
}
