package com.itheima.pinda.service;

import java.util.Map;

/**
 * 短信服务接口
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
public interface ISmsService {

    /**
     * 发送短信
     * 
     * @param phone 手机号
     * @param message 短信内容
     * @return 发送结果
     */
    boolean sendSms(String phone, String message);

    /**
     * 发送验证码
     * 
     * @param phone 手机号
     * @param code 验证码
     * @return 发送结果
     */
    boolean sendVerificationCode(String phone, String code);

    /**
     * 发送下单成功通知
     * 
     * @param phone 手机号
     * @param orderNo 订单号
     * @param amount 金额
     * @return 发送结果
     */
    boolean sendOrderCreatedNotification(String phone, String orderNo, String amount);

    /**
     * 发送发货成功通知
     * 
     * @param phone 手机号
     * @param orderNo 订单号
     * @param trackingNo 快递单号
     * @return 发送结果
     */
    boolean sendShippedNotification(String phone, String orderNo, String trackingNo);

    /**
     * 发送签收成功通知
     * 
     * @param phone 手机号
     * @param orderNo 订单号
     * @param receiverName 收货人姓名
     * @return 发送结果
     */
    boolean sendDeliveredNotification(String phone, String orderNo, String receiverName);

    /**
     * 发送订单状态变更通知
     * 
     * @param phone 手机号
     * @param orderNo 订单号
     * @param status 新状态
     * @param statusDesc 状态描述
     * @return 发送结果
     */
    boolean sendOrderStatusChangeNotification(String phone, String orderNo, Integer status, String statusDesc);

    /**
     * 发送取件通知
     * 
     * @param phone 手机号
     * @param orderNo 订单号
     * @param courierName 快递员姓名
     * @param courierPhone 快递员电话
     * @return 发送结果
     */
    boolean sendPickupNotification(String phone, String orderNo, String courierName, String courierPhone);

    /**
     * 发送派送通知
     * 
     * @param phone 手机号
     * @param orderNo 订单号
     * @param courierName 快递员姓名
     * @param courierPhone 快递员电话
     * @return 发送结果
     */
    boolean sendDeliveryNotification(String phone, String orderNo, String courierName, String courierPhone);

    /**
     * 发送异常通知
     * 
     * @param phone 手机号
     * @param orderNo 订单号
     * @param exceptionType 异常类型
     * @param exceptionDesc 异常描述
     * @return 发送结果
     */
    boolean sendExceptionNotification(String phone, String orderNo, String exceptionType, String exceptionDesc);

    /**
     * 发送模板短信
     * 
     * @param phone 手机号
     * @param templateCode 模板代码
     * @param params 模板参数
     * @return 发送结果
     */
    boolean sendTemplateSms(String phone, String templateCode, Map<String, String> params);

    /**
     * 批量发送短信
     * 
     * @param phones 手机号列表
     * @param message 短信内容
     * @return 发送结果
     */
    Map<String, Boolean> batchSendSms(java.util.List<String> phones, String message);

    /**
     * 查询短信发送状态
     * 
     * @param messageId 消息ID
     * @return 发送状态
     */
    Map<String, Object> querySmsStatus(String messageId);

    /**
     * 获取短信余额
     * 
     * @return 余额信息
     */
    Map<String, Object> getSmsBalance();

    /**
     * 验证手机号格式
     * 
     * @param phone 手机号
     * @return 是否有效
     */
    boolean validatePhoneNumber(String phone);

    /**
     * 检查短信发送频率限制
     * 
     * @param phone 手机号
     * @param type 短信类型
     * @return 是否允许发送
     */
    boolean checkSendLimit(String phone, String type);

    /**
     * 记录短信发送日志
     * 
     * @param phone 手机号
     * @param message 短信内容
     * @param result 发送结果
     * @param messageId 消息ID
     */
    void logSmsRecord(String phone, String message, boolean result, String messageId);
}
