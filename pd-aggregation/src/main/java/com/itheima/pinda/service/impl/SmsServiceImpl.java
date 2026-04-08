package com.itheima.pinda.service.impl;

import com.itheima.pinda.service.ISmsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 短信服务实现类
 * 
 * @author TMS开发团队
 * @since 2025-08-17
 */
@Slf4j
@Service
public class SmsServiceImpl implements ISmsService {

    // 短信发送记录缓存（实际应该使用Redis或数据库）
    private final Map<String, LocalDateTime> sendRecords = new ConcurrentHashMap<>();
    
    // 短信发送频率限制（每分钟最多发送次数）
    private static final int MAX_SEND_PER_MINUTE = 5;

    @Override
    public boolean sendSms(String phone, String message) {
        try {
            log.info("发送短信，手机号：{}，内容：{}", phone, message);
            
            // 验证手机号格式
            if (!validatePhoneNumber(phone)) {
                log.warn("手机号格式不正确：{}", phone);
                return false;
            }
            
            // 检查发送频率限制
            if (!checkSendLimit(phone, "general")) {
                log.warn("短信发送频率超限，手机号：{}", phone);
                return false;
            }
            
            // 生成消息ID
            String messageId = UUID.randomUUID().toString();
            
            // 模拟调用短信API
            boolean result = callSmsApi(phone, message, messageId);
            
            // 记录发送日志
            logSmsRecord(phone, message, result, messageId);
            
            if (result) {
                log.info("短信发送成功，手机号：{}，消息ID：{}", phone, messageId);
            } else {
                log.error("短信发送失败，手机号：{}", phone);
            }
            
            return result;
        } catch (Exception e) {
            log.error("发送短信异常", e);
            return false;
        }
    }

    @Override
    public boolean sendVerificationCode(String phone, String code) {
        String message = String.format("您的验证码是：%s，5分钟内有效，请勿泄露给他人。【TMS物流】", code);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendOrderCreatedNotification(String phone, String orderNo, String amount) {
        String message = String.format("您的订单已创建成功！订单号：%s，预计费用：%s元。我们将尽快为您安排取件。【TMS物流】", 
            orderNo, amount);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendShippedNotification(String phone, String orderNo, String trackingNo) {
        String message = String.format("您的包裹已发货！订单号：%s，快递单号：%s。您可以通过快递单号查询物流信息。【TMS物流】", 
            orderNo, trackingNo);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendDeliveredNotification(String phone, String orderNo, String receiverName) {
        String message = String.format("您的包裹已成功签收！订单号：%s，签收人：%s。感谢您使用TMS物流服务。【TMS物流】", 
            orderNo, receiverName);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendOrderStatusChangeNotification(String phone, String orderNo, Integer status, String statusDesc) {
        String message = String.format("您的订单状态已更新！订单号：%s，当前状态：%s。【TMS物流】", 
            orderNo, statusDesc);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendPickupNotification(String phone, String orderNo, String courierName, String courierPhone) {
        String message = String.format("快递员即将上门取件！订单号：%s，快递员：%s，联系电话：%s。请准备好包裹。【TMS物流】", 
            orderNo, courierName, courierPhone);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendDeliveryNotification(String phone, String orderNo, String courierName, String courierPhone) {
        String message = String.format("您的包裹正在派送中！订单号：%s，派送员：%s，联系电话：%s。请保持电话畅通。【TMS物流】", 
            orderNo, courierName, courierPhone);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendExceptionNotification(String phone, String orderNo, String exceptionType, String exceptionDesc) {
        String message = String.format("您的订单出现异常！订单号：%s，异常类型：%s，详情：%s。我们将尽快处理。【TMS物流】", 
            orderNo, exceptionType, exceptionDesc);
        return sendSms(phone, message);
    }

    @Override
    public boolean sendTemplateSms(String phone, String templateCode, Map<String, String> params) {
        try {
            log.info("发送模板短信，手机号：{}，模板：{}，参数：{}", phone, templateCode, params);
            
            // 根据模板代码构建短信内容
            String message = buildTemplateMessage(templateCode, params);
            
            return sendSms(phone, message);
        } catch (Exception e) {
            log.error("发送模板短信异常", e);
            return false;
        }
    }

    @Override
    public Map<String, Boolean> batchSendSms(List<String> phones, String message) {
        Map<String, Boolean> results = new HashMap<>();
        
        if (phones == null || phones.isEmpty()) {
            return results;
        }
        
        for (String phone : phones) {
            boolean result = sendSms(phone, message);
            results.put(phone, result);
        }
        
        return results;
    }

    @Override
    public Map<String, Object> querySmsStatus(String messageId) {
        Map<String, Object> status = new HashMap<>();
        
        // 模拟查询短信状态
        status.put("messageId", messageId);
        status.put("status", "delivered");
        status.put("deliveryTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        status.put("errorCode", null);
        status.put("errorMessage", null);
        
        return status;
    }

    @Override
    public Map<String, Object> getSmsBalance() {
        Map<String, Object> balance = new HashMap<>();
        
        // 模拟查询短信余额
        balance.put("balance", 10000);
        balance.put("unit", "条");
        balance.put("lastUpdateTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        return balance;
    }

    @Override
    public boolean validatePhoneNumber(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        
        // 验证中国大陆手机号格式
        return phone.matches("^1[3-9]\\d{9}$");
    }

    @Override
    public boolean checkSendLimit(String phone, String type) {
        String key = phone + "_" + type;
        LocalDateTime lastSendTime = sendRecords.get(key);
        
        if (lastSendTime == null) {
            sendRecords.put(key, LocalDateTime.now());
            return true;
        }
        
        // 检查是否在1分钟内
        LocalDateTime now = LocalDateTime.now();
        if (lastSendTime.plusMinutes(1).isAfter(now)) {
            // 在1分钟内，检查发送次数
            // 这里简化处理，实际应该记录详细的发送次数
            return false;
        }
        
        // 更新最后发送时间
        sendRecords.put(key, now);
        return true;
    }

    @Override
    public void logSmsRecord(String phone, String message, boolean result, String messageId) {
        try {
            // 记录短信发送日志
            log.info("短信发送记录 - 手机号：{}，消息ID：{}，结果：{}，时间：{}", 
                phone, messageId, result ? "成功" : "失败", 
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            
            // 实际应该保存到数据库
            // smsLogService.saveSmsLog(phone, message, result, messageId);
        } catch (Exception e) {
            log.error("记录短信发送日志失败", e);
        }
    }

    /**
     * 模拟调用短信API
     */
    private boolean callSmsApi(String phone, String message, String messageId) {
        try {
            // 这里应该调用真实的短信API
            // 例如：阿里云短信、腾讯云短信、华为云短信等
            
            log.info("调用短信API - 手机号：{}，消息ID：{}，内容长度：{}", phone, messageId, message.length());
            
            // 模拟API调用延迟
            Thread.sleep(100);
            
            // 模拟成功率（95%成功率）
            return Math.random() > 0.05;
        } catch (Exception e) {
            log.error("调用短信API异常", e);
            return false;
        }
    }

    /**
     * 构建模板短信内容
     */
    private String buildTemplateMessage(String templateCode, Map<String, String> params) {
        switch (templateCode) {
            case "ORDER_CREATED":
                return String.format("您的订单已创建成功！订单号：%s，预计费用：%s元。【TMS物流】", 
                    params.get("orderNo"), params.get("amount"));
            case "ORDER_SHIPPED":
                return String.format("您的包裹已发货！订单号：%s，快递单号：%s。【TMS物流】", 
                    params.get("orderNo"), params.get("trackingNo"));
            case "ORDER_DELIVERED":
                return String.format("您的包裹已签收！订单号：%s，签收人：%s。【TMS物流】", 
                    params.get("orderNo"), params.get("receiverName"));
            case "VERIFICATION_CODE":
                return String.format("您的验证码是：%s，5分钟内有效。【TMS物流】", 
                    params.get("code"));
            default:
                return "TMS物流系统通知。【TMS物流】";
        }
    }
}
