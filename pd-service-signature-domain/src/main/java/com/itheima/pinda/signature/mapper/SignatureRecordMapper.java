package com.itheima.pinda.signature.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.signature.entity.SignatureRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 签收记录Mapper接口
 */
@Mapper
public interface SignatureRecordMapper extends BaseMapper<SignatureRecord> {

    /**
     * 分页查询签收记录
     */
    IPage<SignatureRecord> selectPage(Page<SignatureRecord> page, @Param("record") SignatureRecord record);

    /**
     * 根据签收ID查询记录
     */
    List<SignatureRecord> selectBySignatureId(@Param("signatureId") Long signatureId);

    /**
     * 根据签收单号查询记录
     */
    List<SignatureRecord> selectBySignatureCode(@Param("signatureCode") String signatureCode);

    /**
     * 根据操作类型查询记录
     */
    List<SignatureRecord> selectByOperationType(@Param("operationType") String operationType);

    /**
     * 根据操作人ID查询记录
     */
    List<SignatureRecord> selectByOperatorId(@Param("operatorId") Long operatorId);

    /**
     * 根据时间范围查询记录
     */
    List<SignatureRecord> selectByTimeRange(@Param("startTime") LocalDateTime startTime, 
                                           @Param("endTime") LocalDateTime endTime);

    /**
     * 根据操作结果查询记录
     */
    List<SignatureRecord> selectByOperationResult(@Param("operationResult") String operationResult);

    /**
     * 查询失败的记录
     */
    List<SignatureRecord> selectFailedRecords();

    /**
     * 统计操作类型数量
     */
    Long countByOperationType(@Param("operationType") String operationType);

    /**
     * 统计操作结果数量
     */
    Long countByOperationResult(@Param("operationResult") String operationResult);
}
