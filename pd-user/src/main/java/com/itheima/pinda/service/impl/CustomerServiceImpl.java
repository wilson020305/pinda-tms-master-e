package com.itheima.pinda.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.entity.Customer;
import com.itheima.pinda.mapper.CustomerMapper;
import com.itheima.pinda.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 客户信息服务实现类
 * 
 * @author TMS开发团队
 * @since 2025-01-14
 */
@Service
@Transactional(readOnly = true)
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {
    private static final Logger log = LoggerFactory.getLogger(CustomerServiceImpl.class);

    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public IPage<Customer> selectCustomerPage(Page<Customer> page, String customerName, String customerType, 
                                            String customerLevel, String status, String industry) {
        return customerMapper.selectCustomerPage(page, customerName, customerType, customerLevel, status, industry);
    }

    @Override
    public Customer selectByCustomerCode(String customerCode) {
        return customerMapper.selectByCustomerCode(customerCode);
    }

    @Override
    public Customer selectByContactPhone(String contactPhone) {
        return customerMapper.selectByContactPhone(contactPhone);
    }

    @Override
    public Customer selectByContactEmail(String contactEmail) {
        return customerMapper.selectByContactEmail(contactEmail);
    }

    @Override
    public boolean checkCustomerCodeExists(String customerCode) {
        return customerMapper.checkCustomerCodeExists(customerCode) > 0;
    }

    @Override
    public boolean checkContactPhoneExists(String contactPhone) {
        return customerMapper.checkContactPhoneExists(contactPhone) > 0;
    }

    @Override
    public boolean checkContactEmailExists(String contactEmail) {
        return customerMapper.checkContactEmailExists(contactEmail) > 0;
    }

    @Override
    @Transactional
    public Customer createCustomer(Customer customer) {
        // 设置创建时间
        customer.setCreateTime(LocalDateTime.now());
        customer.setUpdateTime(LocalDateTime.now());
        customer.setIsDeleted(0);
        
        // 如果没有设置客户编码，自动生成
        if (customer.getCustomerCode() == null || customer.getCustomerCode().isEmpty()) {
            customer.setCustomerCode("CUS" + System.currentTimeMillis());
        }
        
        // 如果没有设置状态，默认为激活
        if (customer.getStatus() == null || customer.getStatus().isEmpty()) {
            customer.setStatus("active");
        }
        
        // 如果没有设置客户等级，默认为普通
        if (customer.getCustomerLevel() == null || customer.getCustomerLevel().isEmpty()) {
            customer.setCustomerLevel("normal");
        }
        
        // 如果没有设置客户类型，默认为企业
        if (customer.getCustomerType() == null || customer.getCustomerType().isEmpty()) {
            customer.setCustomerType("enterprise");
        }
        
        customerMapper.insert(customer);
        log.info("创建客户成功，客户ID：{}，客户名称：{}", customer.getId(), customer.getCustomerName());
        return customer;
    }

    @Override
    @Transactional
    public Customer updateCustomer(Customer customer) {
        customer.setUpdateTime(LocalDateTime.now());
        customerMapper.updateById(customer);
        log.info("更新客户成功，客户ID：{}，客户名称：{}", customer.getId(), customer.getCustomerName());
        return customer;
    }

    @Override
    @Transactional
    public boolean deleteCustomer(Long id) {
        Customer customer = new Customer();
        customer.setId(id);
        customer.setIsDeleted(1);
        customer.setUpdateTime(LocalDateTime.now());
        int result = customerMapper.updateById(customer);
        log.info("删除客户，客户ID：{}，结果：{}", id, result > 0 ? "成功" : "失败");
        return result > 0;
    }

    @Override
    @Transactional
    public boolean batchDeleteCustomer(List<Long> ids) {
        for (Long id : ids) {
            deleteCustomer(id);
        }
        log.info("批量删除客户，数量：{}", ids.size());
        return true;
    }

    @Override
    public List<Map<String, Object>> countByCustomerType() {
        return customerMapper.countByCustomerType();
    }

    @Override
    public List<Map<String, Object>> countByCustomerLevel() {
        return customerMapper.countByCustomerLevel();
    }

    @Override
    public List<Map<String, Object>> countByStatus() {
        return customerMapper.countByStatus();
    }

    @Override
    public List<Map<String, Object>> countByIndustry() {
        return customerMapper.countByIndustry();
    }

    @Override
    @Transactional
    public boolean updateStatus(Long id, String status) {
        int result = customerMapper.updateStatus(id, status);
        log.info("更新客户状态，客户ID：{}，新状态：{}，结果：{}", id, status, result > 0 ? "成功" : "失败");
        return result > 0;
    }

    @Override
    @Transactional
    public boolean updateCustomerLevel(Long id, String customerLevel) {
        int result = customerMapper.updateCustomerLevel(id, customerLevel);
        log.info("更新客户等级，客户ID：{}，新等级：{}，结果：{}", id, customerLevel, result > 0 ? "成功" : "失败");
        return result > 0;
    }
}
