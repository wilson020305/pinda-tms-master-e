package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单Mapper接口
 * @author pinda
 * @since 2025-08-12
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 根据订单编号查询订单
     */
    Order selectByOrderNo(@Param("orderNo") String orderNo);

    /**
     * 根据客户ID查询订单列表
     */
    List<Order> selectByMemberId(@Param("memberId") String memberId);

    Order selectOrderById(@Param("id") String id);

    /**
     * 分页查询订单列表
     */
    IPage<Order> selectPage(Page<Order> page, @Param("query") Object query);

    /**
     * 自定义分页查询（与pd-oms的XML selectOrderPage对齐）
     */
    IPage<Order> selectOrderPage(Page<Order> page, @Param("params") java.util.Map<String, Object> params);

    /**
     * 自定义插入（避免实体未标注@TableName导致的表名推断问题）
     */
    int insertOrder(Order order);

    /**
     * 根据状态查询订单列表
     */
    List<Order> selectByStatus(@Param("status") Integer status);

    /**
     * 根据发货人信息查询订单
     */
    List<Order> selectBySender(@Param("senderName") String senderName, @Param("senderPhone") String senderPhone);

    /**
     * 根据收货人信息查询订单
     */
    List<Order> selectByReceiver(@Param("receiverName") String receiverName, @Param("receiverPhone") String receiverPhone);

    /**
     * 根据时间范围查询订单
     */
    List<Order> selectByTimeRange(@Param("startTime") String startTime, @Param("endTime") String endTime);

    /**
     * 统计客户订单数量
     */
    long countByMemberId(@Param("memberId") String memberId);

    /**
     * 统计各状态订单数量
     */
    List<Object> countByStatus();
}
