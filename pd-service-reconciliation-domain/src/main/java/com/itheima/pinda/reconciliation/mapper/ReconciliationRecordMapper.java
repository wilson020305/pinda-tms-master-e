package com.itheima.pinda.reconciliation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.pinda.reconciliation.entity.ReconciliationRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 对账记录Mapper
 */
@Mapper
public interface ReconciliationRecordMapper extends BaseMapper<ReconciliationRecord> {
}

