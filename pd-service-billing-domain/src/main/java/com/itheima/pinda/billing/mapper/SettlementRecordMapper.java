package com.itheima.pinda.billing.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.billing.entity.SettlementRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 结算记录Mapper接口
 * 
 * @author itheima
 * @since 2024-01-01
 */
@Mapper
public interface SettlementRecordMapper extends BaseMapper<SettlementRecord> {

    /**
     * 根据客户ID查询结算记录
     * 
     * @param customerId 客户ID
     * @return 结算记录列表
     */
    List<SettlementRecord> selectByCustomerId(@Param("customerId") String customerId);

    /**
     * 根据状态查询结算记录
     * 
     * @param status 状态
     * @return 结算记录列表
     */
    List<SettlementRecord> selectByStatus(@Param("status") String status);

    /**
     * 根据客户ID和状态查询结算记录
     * 
     * @param customerId 客户ID
     * @param status     状态
     * @return 结算记录列表
     */
    List<SettlementRecord> selectByCustomerIdAndStatus(@Param("customerId") String customerId, 
                                                       @Param("status") String status);

    /**
     * 更新结算记录状态
     * 
     * @param id     记录ID
     * @param status 状态
     * @return 更新的记录数
     */
    int updateStatus(@Param("id") Long id, @Param("status") String status);
}


