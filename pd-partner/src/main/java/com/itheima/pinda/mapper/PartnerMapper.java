package com.itheima.pinda.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.dto.PartnerQueryDTO;
import com.itheima.pinda.entity.Partner;
import com.itheima.pinda.vo.PartnerVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 合作伙伴Mapper接口
 *
 * @author itheima
 * @since 2025-01-14
 */
@Mapper
public interface PartnerMapper extends BaseMapper<Partner> {

    /**
     * 分页查询合作伙伴列表
     *
     * @param page     分页参数
     * @param queryDTO 查询条件
     * @return 合作伙伴列表
     */
    IPage<PartnerVO> selectPartnerPage(Page<PartnerVO> page, @Param("query") PartnerQueryDTO queryDTO);

    /**
     * 根据类型获取下一个编码序号
     *
     * @param partnerType 合作伙伴类型
     * @return 下一个序号
     */
    @Select("SELECT COALESCE(MAX(CAST(SUBSTRING(partner_code, #{prefixLength} + 1) AS UNSIGNED)), 0) + 1 " +
            "FROM pd_partner " +
            "WHERE partner_code LIKE CONCAT(#{prefix}, '%') " +
            "AND is_deleted = 0")
    Integer getNextCodeNumber(@Param("prefix") String prefix, @Param("prefixLength") int prefixLength);

    /**
     * 检查合作伙伴名称是否存在
     *
     * @param partnerName 合作伙伴名称
     * @param excludeId   排除的ID（用于更新时检查）
     * @return 存在数量
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM pd_partner " +
            "WHERE partner_name = #{partnerName} " +
            "AND is_deleted = 0 " +
            "<if test='excludeId != null'>" +
            "AND id != #{excludeId} " +
            "</if>" +
            "</script>")
    Integer checkPartnerNameExists(@Param("partnerName") String partnerName, @Param("excludeId") Long excludeId);

    /**
     * 检查联系电话是否存在
     *
     * @param contactPhone 联系电话
     * @param excludeId    排除的ID（用于更新时检查）
     * @return 存在数量
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM pd_partner " +
            "WHERE contact_phone = #{contactPhone} " +
            "AND is_deleted = 0 " +
            "<if test='excludeId != null'>" +
            "AND id != #{excludeId} " +
            "</if>" +
            "</script>")
    Integer checkContactPhoneExists(@Param("contactPhone") String contactPhone, @Param("excludeId") Long excludeId);

    /**
     * 获取合作伙伴统计信息
     *
     * @return 统计信息
     */
    @Select("SELECT " +
            "COUNT(*) as totalCount, " +
            "SUM(CASE WHEN status = 'ACTIVE' THEN 1 ELSE 0 END) as activeCount, " +
            "SUM(CASE WHEN status = 'SUSPENDED' THEN 1 ELSE 0 END) as suspendedCount, " +
            "SUM(CASE WHEN status = 'BLACKLIST' THEN 1 ELSE 0 END) as blacklistCount, " +
            "SUM(CASE WHEN partner_type = 'CUSTOMER' THEN 1 ELSE 0 END) as customerCount, " +
            "SUM(CASE WHEN partner_type = 'CARRIER' THEN 1 ELSE 0 END) as carrierCount, " +
            "SUM(CASE WHEN partner_type = 'SUPPLIER' THEN 1 ELSE 0 END) as supplierCount " +
            "FROM pd_partner " +
            "WHERE is_deleted = 0")
    Map<String, Object> getPartnerStatistics();

    /**
     * 获取月度新增统计
     *
     * @param year  年份
     * @param month 月份
     * @return 新增数量
     */
    @Select("SELECT COUNT(*) FROM pd_partner " +
            "WHERE YEAR(create_time) = #{year} " +
            "AND MONTH(create_time) = #{month} " +
            "AND is_deleted = 0")
    Integer getMonthlyGrowth(@Param("year") int year, @Param("month") int month);

    /**
     * 批量更新合作伙伴状态
     *
     * @param partnerIds 合作伙伴ID列表
     * @param status     新状态
     * @param updateUserId 更新人ID
     * @return 更新数量
     */
    Integer batchUpdateStatus(@Param("partnerIds") List<Long> partnerIds, 
                             @Param("status") String status, 
                             @Param("updateUserId") Long updateUserId);
}
