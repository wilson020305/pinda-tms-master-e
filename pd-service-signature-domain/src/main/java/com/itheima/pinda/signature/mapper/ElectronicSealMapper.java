package com.itheima.pinda.signature.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.signature.entity.ElectronicSeal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 电子印章Mapper接口
 */
@Mapper
public interface ElectronicSealMapper extends BaseMapper<ElectronicSeal> {

    /**
     * 分页查询电子印章
     */
    IPage<ElectronicSeal> selectPage(Page<ElectronicSeal> page, @Param("seal") ElectronicSeal seal);

    /**
     * 根据印章编号查询
     */
    ElectronicSeal selectBySealCode(@Param("sealCode") String sealCode);

    /**
     * 根据印章类型查询
     */
    List<ElectronicSeal> selectBySealType(@Param("sealType") String sealType);

    /**
     * 根据公司ID查询
     */
    List<ElectronicSeal> selectByCompanyId(@Param("companyId") Long companyId);

    /**
     * 根据部门ID查询
     */
    List<ElectronicSeal> selectByDepartmentId(@Param("departmentId") Long departmentId);

    /**
     * 根据创建人ID查询
     */
    List<ElectronicSeal> selectByCreatorId(@Param("creatorId") Long creatorId);

    /**
     * 根据印章状态查询
     */
    List<ElectronicSeal> selectBySealStatus(@Param("sealStatus") String sealStatus);

    /**
     * 根据使用权限查询
     */
    List<ElectronicSeal> selectByUsagePermission(@Param("usagePermission") String usagePermission);

    /**
     * 查询用户可用的印章
     */
    List<ElectronicSeal> selectAvailableByUserId(@Param("userId") Long userId);

    /**
     * 查询部门可用的印章
     */
    List<ElectronicSeal> selectAvailableByDepartmentId(@Param("departmentId") Long departmentId);

    /**
     * 查询启用的印章
     */
    List<ElectronicSeal> selectEnabled();

    /**
     * 统计印章类型数量
     */
    Long countBySealType(@Param("sealType") String sealType);

    /**
     * 统计印章状态数量
     */
    Long countBySealStatus(@Param("sealStatus") String sealStatus);
}
