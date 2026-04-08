package com.itheima.pinda.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.CustomerInfo;

public interface ICustomerInfoService extends IService<CustomerInfo> {
    
    /**
     * 绑定客户与用户
     * @param customerId 客户ID
     * @param userId 用户ID
     * @return 绑定结果
     */
    boolean bindCustomerUser(Long customerId, Long userId);
    
    /**
     * 获取用户关联的客户ID
     * @param userId 用户ID
     * @return 客户ID
     */
    Long getCustomerIdByUserId(Long userId);
}
