package com.itheima.pinda.performance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.performance.entity.ReportRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 报表记录Mapper接口
 */
@Mapper
public interface ReportRecordMapper extends BaseMapper<ReportRecord> {

    /**
     * 分页查询报表记录
     */
    IPage<ReportRecord> selectPage(Page<ReportRecord> page, @Param("params") Map<String, Object> params);

    /**
     * 根据模板编码查询报表记录
     */
    List<ReportRecord> selectByTemplateCode(@Param("templateCode") String templateCode);

    /**
     * 根据报表类型查询报表记录
     */
    List<ReportRecord> selectByReportType(@Param("reportType") String reportType);

    /**
     * 查询过期的报表记录
     */
    List<ReportRecord> selectExpiredRecords(@Param("currentTime") LocalDateTime currentTime);

    /**
     * 统计报表生成情况
     */
    Map<String, Object> selectGenerationStatistics(@Param("startTime") LocalDateTime startTime,
                                                  @Param("endTime") LocalDateTime endTime);
}
