package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Customer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 客户信息Mapper接口
 * 
 * @author TMS开发团队
 * @since 2025-01-14
 */
@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {

    /**
     * 分页查询客户列表
     */
    IPage<Customer> selectCustomerPage(Page<Customer> page,
                                     @Param("customerName") String customerName,
                                     @Param("customerType") String customerType,
                                     @Param("customerLevel") String customerLevel,
                                     @Param("status") String status,
                                     @Param("industry") String industry);

    /**
     * 根据客户编码查询客户信息
     */
    Customer selectByCustomerCode(@Param("customerCode") String customerCode);

    /**
     * 根据联系电话查询客户信息
     */
    Customer selectByContactPhone(@Param("contactPhone") String contactPhone);

    /**
     * 根据联系邮箱查询客户信息
     */
    Customer selectByContactEmail(@Param("contactEmail") String contactEmail);

    /**
     * 检查客户编码是否存在
     */
    int checkCustomerCodeExists(@Param("customerCode") String customerCode);

    /**
     * 检查联系电话是否存在
     */
    int checkContactPhoneExists(@Param("contactPhone") String contactPhone);

    /**
     * 检查联系邮箱是否存在
     */
    int checkContactEmailExists(@Param("contactEmail") String contactEmail);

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
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    /**
     * 更新客户等级
     */
    int updateCustomerLevel(@Param("id") Long id, @Param("customerLevel") String customerLevel);
}
