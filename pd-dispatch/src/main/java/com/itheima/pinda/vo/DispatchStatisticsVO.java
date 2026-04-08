package com.itheima.pinda.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DispatchStatisticsVO {

    private Long totalTasks;
    private Long successTasks;
    private Long failedTasks;
    private BigDecimal successRate;
    private Long avgExecutionTime;
    private BigDecimal avgOptimizationScore;
    private LocalDateTime lastUpdateTime;

    public Long getTotalTasks() {
        return totalTasks;
    }

    public void setTotalTasks(Long totalTasks) {
        this.totalTasks = totalTasks;
    }

    public Long getSuccessTasks() {
        return successTasks;
    }

    public void setSuccessTasks(Long successTasks) {
        this.successTasks = successTasks;
    }

    public Long getFailedTasks() {
        return failedTasks;
    }

    public void setFailedTasks(Long failedTasks) {
        this.failedTasks = failedTasks;
    }

    public BigDecimal getSuccessRate() {
        return successRate;
    }

    public void setSuccessRate(BigDecimal successRate) {
        this.successRate = successRate;
    }

    public Long getAvgExecutionTime() {
        return avgExecutionTime;
    }

    public void setAvgExecutionTime(Long avgExecutionTime) {
        this.avgExecutionTime = avgExecutionTime;
    }

    public BigDecimal getAvgOptimizationScore() {
        return avgOptimizationScore;
    }

    public void setAvgOptimizationScore(BigDecimal avgOptimizationScore) {
        this.avgOptimizationScore = avgOptimizationScore;
    }

    public LocalDateTime getLastUpdateTime() {
        return lastUpdateTime;
    }

    public void setLastUpdateTime(LocalDateTime lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }
}
