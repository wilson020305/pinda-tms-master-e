package com.itheima.pinda.rate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.pinda.rate.entity.PriceCalculationRecord;
import com.itheima.pinda.rate.mapper.PriceCalculationRecordMapper;
import com.itheima.pinda.rate.service.IPriceCalculationRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 价格计算记录服务实现类
 * 
 * @author TMS系统
 * @since 2025-01-14
 */
@Slf4j
@Service
public class PriceCalculationRecordServiceImpl extends ServiceImpl<PriceCalculationRecordMapper, PriceCalculationRecord> 
        implements IPriceCalculationRecordService {

    @Override
    public IPage<PriceCalculationRecord> pageQuery(IPage<PriceCalculationRecord> page, String orderCode, 
                                                  String calculationStatus, LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<PriceCalculationRecord> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(orderCode)) {
            wrapper.like(PriceCalculationRecord::getOrderCode, orderCode);
        }
        
        if (StringUtils.hasText(calculationStatus)) {
            wrapper.eq(PriceCalculationRecord::getCalculationStatus, calculationStatus);
        }
        
        if (startTime != null) {
            wrapper.ge(PriceCalculationRecord::getCalculationTime, startTime);
        }
        
        if (endTime != null) {
            wrapper.le(PriceCalculationRecord::getCalculationTime, endTime);
        }
        
        wrapper.orderByDesc(PriceCalculationRecord::getCalculationTime);
        
        return this.page(page, wrapper);
    }

    @Override
    public List<PriceCalculationRecord> getByOrderCode(String orderCode) {
        if (!StringUtils.hasText(orderCode)) {
            return new ArrayList<>();
        }
        
        LambdaQueryWrapper<PriceCalculationRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PriceCalculationRecord::getOrderCode, orderCode);
        wrapper.orderByDesc(PriceCalculationRecord::getCalculationTime);
        
        return this.list(wrapper);
    }

    @Override
    public List<PriceCalculationRecord> getByStatus(String calculationStatus) {
        if (!StringUtils.hasText(calculationStatus)) {
            return new ArrayList<>();
        }
        
        LambdaQueryWrapper<PriceCalculationRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PriceCalculationRecord::getCalculationStatus, calculationStatus);
        wrapper.orderByDesc(PriceCalculationRecord::getCalculationTime);
        
        return this.list(wrapper);
    }

    @Override
    public List<PriceCalculationRecord> getByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<PriceCalculationRecord> wrapper = new LambdaQueryWrapper<>();
        
        if (startTime != null) {
            wrapper.ge(PriceCalculationRecord::getCalculationTime, startTime);
        }
        
        if (endTime != null) {
            wrapper.le(PriceCalculationRecord::getCalculationTime, endTime);
        }
        
        wrapper.orderByDesc(PriceCalculationRecord::getCalculationTime);
        
        return this.list(wrapper);
    }

    @Override
    public Long countSuccessCalculations(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<PriceCalculationRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PriceCalculationRecord::getCalculationStatus, "SUCCESS");
        
        if (startTime != null) {
            wrapper.ge(PriceCalculationRecord::getCalculationTime, startTime);
        }
        
        if (endTime != null) {
            wrapper.le(PriceCalculationRecord::getCalculationTime, endTime);
        }
        
        return this.count(wrapper);
    }

    @Override
    public Long countFailedCalculations(LocalDateTime startTime, LocalDateTime endTime) {
        LambdaQueryWrapper<PriceCalculationRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PriceCalculationRecord::getCalculationStatus, "FAILED");
        
        if (startTime != null) {
            wrapper.ge(PriceCalculationRecord::getCalculationTime, startTime);
        }
        
        if (endTime != null) {
            wrapper.le(PriceCalculationRecord::getCalculationTime, endTime);
        }
        
        return this.count(wrapper);
    }

    @Override
    public Double getSuccessRate(LocalDateTime startTime, LocalDateTime endTime) {
        Long totalCount = this.count(new LambdaQueryWrapper<PriceCalculationRecord>()
                .ge(startTime != null, PriceCalculationRecord::getCalculationTime, startTime)
                .le(endTime != null, PriceCalculationRecord::getCalculationTime, endTime));
        
        if (totalCount == 0) {
            return 0.0;
        }
        
        Long successCount = countSuccessCalculations(startTime, endTime);
        return (double) successCount / totalCount * 100;
    }

    @Override
    public Map<String, Object> getCalculationDurationStats(LocalDateTime startTime, LocalDateTime endTime) {
        List<PriceCalculationRecord> records = getByTimeRange(startTime, endTime);
        
        if (records.isEmpty()) {
            return Map.of(
                "avgDuration", 0L,
                "minDuration", 0L,
                "maxDuration", 0L,
                "totalCount", 0L
            );
        }
        
        List<Long> durations = records.stream()
                .map(PriceCalculationRecord::getCalculationDuration)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        
        if (durations.isEmpty()) {
            return Map.of(
                "avgDuration", 0L,
                "minDuration", 0L,
                "maxDuration", 0L,
                "totalCount", records.size()
            );
        }
        
        Long avgDuration = durations.stream().mapToLong(Long::longValue).sum() / durations.size();
        Long minDuration = durations.stream().mapToLong(Long::longValue).min().orElse(0L);
        Long maxDuration = durations.stream().mapToLong(Long::longValue).max().orElse(0L);
        
        return Map.of(
            "avgDuration", avgDuration,
            "minDuration", minDuration,
            "maxDuration", maxDuration,
            "totalCount", records.size()
        );
    }

    @Override
    public Map<String, Object> getCalculationFeeStats(LocalDateTime startTime, LocalDateTime endTime) {
        List<PriceCalculationRecord> records = getByTimeRange(startTime, endTime);
        
        if (records.isEmpty()) {
            return Map.of(
                "totalAmount", BigDecimal.ZERO,
                "avgAmount", BigDecimal.ZERO,
                "minAmount", BigDecimal.ZERO,
                "maxAmount", BigDecimal.ZERO,
                "totalCount", 0L
            );
        }
        
        List<BigDecimal> amounts = records.stream()
                .map(PriceCalculationRecord::getTotalAmount)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        
        if (amounts.isEmpty()) {
            return Map.of(
                "totalAmount", BigDecimal.ZERO,
                "avgAmount", BigDecimal.ZERO,
                "minAmount", BigDecimal.ZERO,
                "maxAmount", BigDecimal.ZERO,
                "totalCount", records.size()
            );
        }
        
        BigDecimal totalAmount = amounts.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal avgAmount = totalAmount.divide(BigDecimal.valueOf(amounts.size()), 2, RoundingMode.HALF_UP);
        BigDecimal minAmount = amounts.stream().min(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        BigDecimal maxAmount = amounts.stream().max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        
        return Map.of(
            "totalAmount", totalAmount,
            "avgAmount", avgAmount,
            "minAmount", minAmount,
            "maxAmount", maxAmount,
            "totalCount", records.size()
        );
    }

    @Override
    public int cleanupExpiredRecords(int daysToKeep) {
        LocalDateTime cutoffTime = LocalDateTime.now().minusDays(daysToKeep);
        
        LambdaQueryWrapper<PriceCalculationRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.lt(PriceCalculationRecord::getCalculationTime, cutoffTime);
        
        int deleteCount = this.baseMapper.delete(wrapper);
        log.info("清理过期计算记录完成，删除记录数：{}，保留天数：{}", deleteCount, daysToKeep);
        
        return deleteCount;
    }

    @Override
    public byte[] exportReport(LocalDateTime startTime, LocalDateTime endTime, String format) {
        List<PriceCalculationRecord> records = getByTimeRange(startTime, endTime);
        
        if ("CSV".equalsIgnoreCase(format)) {
            return generateCsvReport(records);
        } else if ("EXCEL".equalsIgnoreCase(format)) {
            return generateExcelReport(records);
        } else {
            log.warn("不支持的导出格式：{}", format);
            return new byte[0];
        }
    }

    @Override
    public List<Map<String, Object>> getCalculationTrend(LocalDateTime startTime, LocalDateTime endTime, String interval) {
        List<PriceCalculationRecord> records = getByTimeRange(startTime, endTime);
        
        if (records.isEmpty()) {
            return new ArrayList<>();
        }
        
        Map<String, List<PriceCalculationRecord>> groupedRecords = records.stream()
                .collect(Collectors.groupingBy(record -> formatTimeKey(record.getCalculationTime(), interval)));
        
        return groupedRecords.entrySet().stream()
                .map(entry -> {
                    Map<String, Object> trend = new HashMap<>();
                    trend.put("timeKey", entry.getKey());
                    trend.put("count", entry.getValue().size());
                    trend.put("successCount", entry.getValue().stream()
                            .filter(r -> "SUCCESS".equals(r.getCalculationStatus()))
                            .count());
                    trend.put("totalAmount", entry.getValue().stream()
                            .map(PriceCalculationRecord::getTotalAmount)
                            .filter(Objects::nonNull)
                            .reduce(BigDecimal.ZERO, BigDecimal::add));
                    return trend;
                })
                .sorted(Comparator.comparing(trend -> (String) trend.get("timeKey")))
                .collect(Collectors.toList());
    }

    /**
     * 生成CSV格式报告
     */
    private byte[] generateCsvReport(List<PriceCalculationRecord> records) {
        StringBuilder csv = new StringBuilder();
        csv.append("计算编码,订单编码,计算状态,总费用,计算时间,计算耗时(ms)\n");
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        for (PriceCalculationRecord record : records) {
            csv.append(String.format("%s,%s,%s,%s,%s,%s\n",
                    record.getCalculationCode(),
                    record.getOrderCode(),
                    record.getCalculationStatus(),
                    record.getTotalAmount(),
                    record.getCalculationTime().format(formatter),
                    record.getCalculationDuration()));
        }
        
        return csv.toString().getBytes();
    }

    /**
     * 生成Excel格式报告
     */
    private byte[] generateExcelReport(List<PriceCalculationRecord> records) {
        // TODO: 实现Excel报告生成逻辑
        // 这里可以使用Apache POI或其他Excel库
        log.info("生成Excel报告，记录数：{}", records.size());
        return new byte[0];
    }

    /**
     * 格式化时间键
     */
    private String formatTimeKey(LocalDateTime dateTime, String interval) {
        switch (interval.toUpperCase()) {
            case "DAY":
                return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            case "WEEK":
                return dateTime.format(DateTimeFormatter.ofPattern("yyyy-'W'ww"));
            case "MONTH":
                return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM"));
            default:
                return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
    }
}
