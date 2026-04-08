package com.itheima.pinda.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.dto.PartnerCreateDTO;
import com.itheima.pinda.dto.PartnerQueryDTO;
import com.itheima.pinda.dto.PartnerUpdateDTO;
import com.itheima.pinda.entity.Partner;
import com.itheima.pinda.enums.PartnerStatus;
import com.itheima.pinda.vo.PartnerDetailVO;
import com.itheima.pinda.vo.PartnerStatisticsVO;
import com.itheima.pinda.vo.PartnerVO;

import java.util.List;

/**
 * 合作伙伴服务接口
 *
 * @author itheima
 * @since 2025-01-14
 */
public interface PartnerService extends IService<Partner> {

    /**
     * 分页查询合作伙伴列表
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    IPage<PartnerVO> getPartnerPage(PartnerQueryDTO queryDTO);

    /**
     * 获取合作伙伴详情
     *
     * @param partnerId 合作伙伴ID
     * @return 合作伙伴详情
     */
    PartnerDetailVO getPartnerDetail(Long partnerId);

    /**
     * 创建合作伙伴
     *
     * @param createDTO 创建参数
     * @return 合作伙伴ID
     */
    Long createPartner(PartnerCreateDTO createDTO);

    /**
     * 更新合作伙伴信息
     *
     * @param partnerId 合作伙伴ID
     * @param updateDTO 更新参数
     * @return 是否成功
     */
    Boolean updatePartner(Long partnerId, PartnerUpdateDTO updateDTO);

    /**
     * 删除合作伙伴
     *
     * @param partnerId 合作伙伴ID
     * @return 是否成功
     */
    Boolean deletePartner(Long partnerId);

    /**
     * 更新合作伙伴状态
     *
     * @param partnerId 合作伙伴ID
     * @param status    新状态
     * @param reason    变更原因
     * @return 是否成功
     */
    Boolean updatePartnerStatus(Long partnerId, PartnerStatus status, String reason);

    /**
     * 批量更新合作伙伴状态
     *
     * @param partnerIds 合作伙伴ID列表
     * @param status     新状态
     * @param reason     变更原因
     * @return 是否成功
     */
    Boolean batchUpdatePartnerStatus(List<Long> partnerIds, PartnerStatus status, String reason);

    /**
     * 生成合作伙伴编码
     *
     * @param partnerType 合作伙伴类型
     * @return 合作伙伴编码
     */
    String generatePartnerCode(String partnerType);

    /**
     * 检查合作伙伴名称是否存在
     *
     * @param partnerName 合作伙伴名称
     * @param excludeId   排除的ID
     * @return 是否存在
     */
    Boolean checkPartnerNameExists(String partnerName, Long excludeId);

    /**
     * 检查联系电话是否存在
     *
     * @param contactPhone 联系电话
     * @param excludeId    排除的ID
     * @return 是否存在
     */
    Boolean checkContactPhoneExists(String contactPhone, Long excludeId);

    /**
     * 获取合作伙伴统计信息
     *
     * @return 统计信息
     */
    PartnerStatisticsVO getPartnerStatistics();

    /**
     * 根据类型获取合作伙伴列表
     *
     * @param partnerType 合作伙伴类型
     * @param status      状态（可选）
     * @return 合作伙伴列表
     */
    List<PartnerVO> getPartnersByType(String partnerType, String status);

    /**
     * 搜索合作伙伴
     *
     * @param keyword 关键词
     * @param limit   限制数量
     * @return 合作伙伴列表
     */
    List<PartnerVO> searchPartners(String keyword, Integer limit);
}
