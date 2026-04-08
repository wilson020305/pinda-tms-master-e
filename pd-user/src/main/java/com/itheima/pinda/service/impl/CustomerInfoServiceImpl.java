package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.CustomerInfo;
import com.itheima.pinda.mapper.CustomerInfoMapper;
import com.itheima.pinda.service.ICustomerInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
public class CustomerInfoServiceImpl extends ServiceImpl<CustomerInfoMapper, CustomerInfo> implements ICustomerInfoService {

    @Override
    public boolean bindCustomerUser(Long customerId, Long userId) {
        if (customerId == null || userId == null) {
            return false;
        }
        
        // 检查是否已存在绑定
        LambdaQueryWrapper<CustomerInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CustomerInfo::getUserId, userId)
               .eq(CustomerInfo::getIsDeleted, 0);
        CustomerInfo existing = this.getOne(wrapper);
        
        if (existing != null) {
            if (existing.getCustomerId().equals(customerId)) {
                return true; // 已经绑定
            } else {
                // 用户已绑定其他客户，更新绑定（或者抛出异常，视业务而定）
                existing.setCustomerId(customerId);
                existing.setUpdateTime(LocalDateTime.now());
                return this.updateById(existing);
            }
        }
        
        // 创建新绑定
        CustomerInfo info = new CustomerInfo();
        info.setCustomerId(customerId);
        info.setUserId(userId);
        info.setCreateTime(LocalDateTime.now());
        info.setUpdateTime(LocalDateTime.now());
        info.setIsDeleted(0);
        return this.save(info);
    }

    @Override
    public Long getCustomerIdByUserId(Long userId) {
        if (userId == null) {
            return null;
        }
        CustomerInfo info = baseMapper.selectByUserId(userId);
        return info != null ? info.getCustomerId() : null;
    }
}
