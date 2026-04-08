package com.itheima.pinda.customer.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.customer.entity.Customer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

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
     * 
     * @param page 分页参数
     * @param customerName 客户名称（模糊查询）
     * @param customerType 客户类型
     * @param customerLevel 客户等级
     * @param status 状态
     * @param industry 所属行业
     * @return 分页结果
     */
    IPage<Customer> selectCustomerPage(Page<Customer> page,
                                     @Param("customerName") String customerName,
                                     @Param("customerType") String customerType,
                                     @Param("customerLevel") String customerLevel,
                                     @Param("status") String status,
                                     @Param("industry") String industry);

    /**
     * 根据客户编码查询客户信息
     * 
     * @param customerCode 客户编码
     * @return 客户信息
     */
    Customer selectByCustomerCode(@Param("customerCode") String customerCode);

    /**
     * 根据客户名称模糊查询客户列表
     * 
     * @param customerName 客户名称
     * @return 客户列表
     */
    List<Customer> selectByCustomerName(@Param("customerName") String customerName);

    /**
     * 根据客户类型查询客户列表
     * 
     * @param customerType 客户类型
     * @return 客户列表
     */
    List<Customer> selectByCustomerType(@Param("customerType") String customerType);

    /**
     * 根据客户等级查询客户列表
     * 
     * @param customerLevel 客户等级
     * @return 客户列表
     */
    List<Customer> selectByCustomerLevel(@Param("customerLevel") String customerLevel);

    /**
     * 根据状态查询客户列表
     * 
     * @param status 状态
     * @return 客户列表
     */
    List<Customer> selectByStatus(@Param("status") String status);

    /**
     * 根据所属行业查询客户列表
     * 
     * @param industry 所属行业
     * @return 客户列表
     */
    List<Customer> selectByIndustry(@Param("industry") String industry);

    /**
     * 统计各客户类型的数量
     * 
     * @return 客户类型统计结果
     */
    List<Object> countByCustomerType();

    /**
     * 统计各客户等级的数量
     * 
     * @return 客户等级统计结果
     */
    List<Object> countByCustomerLevel();

    /**
     * 统计各状态的数量
     * 
     * @return 状态统计结果
     */
    List<Object> countByStatus();

    /**
     * 统计各行业的数量
     * 
     * @return 行业统计结果
     */
    List<Object> countByIndustry();

    /**
     * 更新客户状态
     * 
     * @param id 客户ID
     * @param status 新状态
     * @return 更新行数
     */
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    /**
     * 更新客户等级
     * 
     * @param id 客户ID
     * @param customerLevel 新等级
     * @return 更新行数
     */
    int updateCustomerLevel(@Param("id") Long id, @Param("customerLevel") String customerLevel);

    /**
     * 更新信用额度
     * 
     * @param id 客户ID
     * @param creditLimit 新信用额度
     * @return 更新行数
     */
    int updateCreditLimit(@Param("id") Long id, @Param("creditLimit") java.math.BigDecimal creditLimit);
}
