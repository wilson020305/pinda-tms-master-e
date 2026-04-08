package com.itheima.pinda.signature.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.signature.entity.Signature;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 电子签收Mapper接口
 */
@Mapper
public interface SignatureMapper extends BaseMapper<Signature> {

    /**
     * 分页查询签收记录
     */
    IPage<Signature> selectPage(Page<Signature> page, @Param("signature") Signature signature);

    /**
     * 根据任务ID查询签收记录
     */
    List<Signature> selectByTaskId(@Param("taskId") Long taskId);

    /**
     * 根据签收单号查询签收记录
     */
    Signature selectBySignatureCode(@Param("signatureCode") String signatureCode);

    /**
     * 根据司机ID查询签收记录
     */
    List<Signature> selectByDriverId(@Param("driverId") Long driverId);

    /**
     * 根据客户ID查询签收记录
     */
    List<Signature> selectByCustomerId(@Param("customerId") Long customerId);

    /**
     * 根据签收状态查询签收记录
     */
    List<Signature> selectBySignatureStatus(@Param("signatureStatus") String signatureStatus);

    /**
     * 根据审核状态查询签收记录
     */
    List<Signature> selectByAuditStatus(@Param("auditStatus") String auditStatus);

    /**
     * 根据时间范围查询签收记录
     */
    List<Signature> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                     @Param("endTime") LocalDateTime endTime);

    /**
     * 查询待审核的签收记录
     */
    List<Signature> selectPendingAudit();

    /**
     * 查询未上传云端的签收记录
     */
    List<Signature> selectNotUploadedToCloud();

    /**
     * 统计签收数量
     */
    Long countBySignatureStatus(@Param("signatureStatus") String signatureStatus);

    /**
     * 统计审核数量
     */
    Long countByAuditStatus(@Param("auditStatus") String auditStatus);
}
