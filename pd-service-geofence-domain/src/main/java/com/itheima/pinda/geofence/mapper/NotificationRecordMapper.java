package com.itheima.pinda.geofence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.geofence.entity.NotificationRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 通知记录Mapper接口
 */
@Mapper
public interface NotificationRecordMapper extends BaseMapper<NotificationRecord> {

    /**
     * 分页查询通知记录列表
     */
    IPage<NotificationRecord> selectNotificationPage(Page<NotificationRecord> page, @Param("notificationType") String notificationType,
                                                    @Param("notificationMethod") String notificationMethod,
                                                    @Param("receiverType") String receiverType, @Param("status") String status,
                                                    @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 根据通知编码查询
     */
    NotificationRecord selectByNotificationCode(@Param("notificationCode") String notificationCode);

    /**
     * 根据事件ID查询通知记录
     */
    List<NotificationRecord> selectByEventId(@Param("eventId") Long eventId);

    /**
     * 根据接收人ID查询通知记录
     */
    List<NotificationRecord> selectByReceiverId(@Param("receiverId") Long receiverId);

    /**
     * 根据接收人手机号查询通知记录
     */
    List<NotificationRecord> selectByReceiverPhone(@Param("receiverPhone") String receiverPhone);

    /**
     * 根据接收人邮箱查询通知记录
     */
    List<NotificationRecord> selectByReceiverEmail(@Param("receiverEmail") String receiverEmail);

    /**
     * 查询待发送的通知
     */
    List<NotificationRecord> selectPendingNotifications();

    /**
     * 查询发送失败的通知
     */
    List<NotificationRecord> selectFailedNotifications();

    /**
     * 查询需要重试的通知
     */
    List<NotificationRecord> selectRetryNotifications(@Param("currentTime") LocalDateTime currentTime);

    /**
     * 统计通知发送情况
     */
    int countNotifications(@Param("notificationType") String notificationType, @Param("status") String status,
                          @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    /**
     * 批量更新通知状态
     */
    int updateBatchStatus(@Param("ids") List<Long> ids, @Param("status") String status);

    /**
     * 更新通知为已发送
     */
    int updateToSent(@Param("id") Long id, @Param("sendTime") LocalDateTime sendTime,
                    @Param("externalNotificationId") String externalNotificationId);

    /**
     * 更新通知为发送失败
     */
    int updateToFailed(@Param("id") Long id, @Param("failReason") String failReason,
                      @Param("retryCount") Integer retryCount, @Param("nextRetryTime") LocalDateTime nextRetryTime);
}
