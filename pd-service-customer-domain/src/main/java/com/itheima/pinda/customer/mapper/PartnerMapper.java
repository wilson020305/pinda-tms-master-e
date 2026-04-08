package com.itheima.pinda.customer.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.customer.entity.Partner;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 合作伙伴信息Mapper接口
 * 
 * @author TMS开发团队
 * @since 2025-01-14
 */
@Mapper
public interface PartnerMapper extends BaseMapper<Partner> {

    /**
     * 分页查询合作伙伴列表
     * 
     * @param page 分页参数
     * @param partnerName 合作伙伴名称（模糊查询）
     * @param partnerType 合作伙伴类型
     * @param cooperationLevel 合作等级
     * @param status 状态
     * @param creditRating 信用评级
     * @return 分页结果
     */
    IPage<Partner> selectPartnerPage(Page<Partner> page,
                                   @Param("partnerName") String partnerName,
                                   @Param("partnerType") String partnerType,
                                   @Param("cooperationLevel") String cooperationLevel,
                                   @Param("status") String status,
                                   @Param("creditRating") String creditRating);

    /**
     * 根据合作伙伴编码查询合作伙伴信息
     * 
     * @param partnerCode 合作伙伴编码
     * @return 合作伙伴信息
     */
    Partner selectByPartnerCode(@Param("partnerCode") String partnerCode);

    /**
     * 根据合作伙伴名称模糊查询合作伙伴列表
     * 
     * @param partnerName 合作伙伴名称
     * @return 合作伙伴列表
     */
    List<Partner> selectByPartnerName(@Param("partnerName") String partnerName);

    /**
     * 根据合作伙伴类型查询合作伙伴列表
     * 
     * @param partnerType 合作伙伴类型
     * @return 合作伙伴列表
     */
    List<Partner> selectByPartnerType(@Param("partnerType") String partnerType);

    /**
     * 根据合作等级查询合作伙伴列表
     * 
     * @param cooperationLevel 合作等级
     * @return 合作伙伴列表
     */
    List<Partner> selectByCooperationLevel(@Param("cooperationLevel") String cooperationLevel);

    /**
     * 根据状态查询合作伙伴列表
     * 
     * @param status 状态
     * @return 合作伙伴列表
     */
    List<Partner> selectByStatus(@Param("status") String status);

    /**
     * 根据信用评级查询合作伙伴列表
     * 
     * @param creditRating 信用评级
     * @return 合作伙伴列表
     */
    List<Partner> selectByCreditRating(@Param("creditRating") String creditRating);

    /**
     * 根据服务区域查询合作伙伴列表
     * 
     * @param serviceArea 服务区域
     * @return 合作伙伴列表
     */
    List<Partner> selectByServiceArea(@Param("serviceArea") String serviceArea);

    /**
     * 统计各合作伙伴类型的数量
     * 
     * @return 合作伙伴类型统计结果
     */
    List<Object> countByPartnerType();

    /**
     * 统计各合作等级的数量
     * 
     * @return 合作等级统计结果
     */
    List<Object> countByCooperationLevel();

    /**
     * 统计各状态的数量
     * 
     * @return 状态统计结果
     */
    List<Object> countByStatus();

    /**
     * 统计各信用评级的数量
     * 
     * @return 信用评级统计结果
     */
    List<Object> countByCreditRating();

    /**
     * 更新合作伙伴状态
     * 
     * @param id 合作伙伴ID
     * @param status 新状态
     * @return 更新行数
     */
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    /**
     * 更新合作等级
     * 
     * @param id 合作伙伴ID
     * @param cooperationLevel 新合作等级
     * @return 更新行数
     */
    int updateCooperationLevel(@Param("id") Long id, @Param("cooperationLevel") String cooperationLevel);

    /**
     * 更新信用评级
     * 
     * @param id 合作伙伴ID
     * @param creditRating 新信用评级
     * @return 更新行数
     */
    int updateCreditRating(@Param("id") Long id, @Param("creditRating") String creditRating);
}
