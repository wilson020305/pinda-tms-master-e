package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.entity.Customer;

import java.util.List;
import java.util.Map;

/**
 * 客户信息服务接口
 * 
 * @author TMS开发团队
 * @since 2025-01-14
 */
public interface CustomerService extends IService<Customer> {

    /**
     * 分页查询客户列表
     */
    IPage<Customer> selectCustomerPage(Page<Customer> page,
                                     String customerName,
                                     String customerType,
                                     String customerLevel,
                                     String status,
                                     String industry);

    /**
     * 根据客户编码查询客户信息
     */
    Customer selectByCustomerCode(String customerCode);

    /**
     * 根据联系电话查询客户信息
     */
    Customer selectByContactPhone(String contactPhone);

    /**
     * 根据联系邮箱查询客户信息
     */
    Customer selectByContactEmail(String contactEmail);

    /**
     * 检查客户编码是否存在
     */
    boolean checkCustomerCodeExists(String customerCode);

    /**
     * 检查联系电话是否存在
     */
    boolean checkContactPhoneExists(String contactPhone);

    /**
     * 检查联系邮箱是否存在
     */
    boolean checkContactEmailExists(String contactEmail);

    /**
     * 创建客户
     */
    Customer createCustomer(Customer customer);

    /**
     * 更新客户
     */
    Customer updateCustomer(Customer customer);

    /**
     * 删除客户
     */
    boolean deleteCustomer(Long id);

    /**
     * 批量删除客户
     */
    boolean batchDeleteCustomer(List<Long> ids);

    /**
     * 统计各客户类型的数量
     */
    List<Map<String, Object>> countByCustomerType();

    /**
     * 统计各客户等级的数量
     */
    List<Map<String, Object>> countByCustomerLevel();

    /**
     * 统计各状态的数量
     */
    List<Map<String, Object>> countByStatus();

    /**
     * 统计各行业的数量
     */
    List<Map<String, Object>> countByIndustry();

    /**
     * 更新客户状态
     */
    boolean updateStatus(Long id, String status);

    /**
     * 更新客户等级
     */
    boolean updateCustomerLevel(Long id, String customerLevel);
}
