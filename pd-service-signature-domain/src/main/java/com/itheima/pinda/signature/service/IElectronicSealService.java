package com.itheima.pinda.signature.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.signature.entity.ElectronicSeal;

import java.util.List;

/**
 * 电子印章Service接口
 */
public interface IElectronicSealService extends IService<ElectronicSeal> {

    /**
     * 分页查询电子印章
     */
    IPage<ElectronicSeal> page(Page<ElectronicSeal> page, ElectronicSeal seal);

    /**
     * 创建电子印章
     */
    ElectronicSeal createSeal(ElectronicSeal seal);

    /**
     * 更新电子印章
     */
    ElectronicSeal updateSeal(ElectronicSeal seal);

    /**
     * 删除电子印章
     */
    boolean deleteSeal(Long id);

    /**
     * 根据印章编号查询
     */
    ElectronicSeal getBySealCode(String sealCode);

    /**
     * 根据印章类型查询
     */
    List<ElectronicSeal> getBySealType(String sealType);

    /**
     * 根据公司ID查询
     */
    List<ElectronicSeal> getByCompanyId(Long companyId);

    /**
     * 根据部门ID查询
     */
    List<ElectronicSeal> getByDepartmentId(Long departmentId);

    /**
     * 根据创建人ID查询
     */
    List<ElectronicSeal> getByCreatorId(Long creatorId);

    /**
     * 根据印章状态查询
     */
    List<ElectronicSeal> getBySealStatus(String sealStatus);

    /**
     * 根据使用权限查询
     */
    List<ElectronicSeal> getByUsagePermission(String usagePermission);

    /**
     * 查询用户可用的印章
     */
    List<ElectronicSeal> getAvailableByUserId(Long userId);

    /**
     * 查询部门可用的印章
     */
    List<ElectronicSeal> getAvailableByDepartmentId(Long departmentId);

    /**
     * 查询启用的印章
     */
    List<ElectronicSeal> getEnabled();

    /**
     * 启用印章
     */
    ElectronicSeal enableSeal(Long id);

    /**
     * 禁用印章
     */
    ElectronicSeal disableSeal(Long id, String disableReason);

    /**
     * 生成印章编号
     */
    String generateSealCode();

    /**
     * 统计印章类型数量
     */
    Long countBySealType(String sealType);

    /**
     * 统计印章状态数量
     */
    Long countBySealStatus(String sealStatus);
}
