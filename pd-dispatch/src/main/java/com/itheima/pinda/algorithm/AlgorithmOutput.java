package com.itheima.pinda.algorithm;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class AlgorithmOutput {

    private boolean success;
    private String errorMessage;
    private long executionTime;
    private BigDecimal totalDistance;
    private BigDecimal totalCost;
    private BigDecimal optimizationScore;
    private List<RouteInfo> routes;
    private Map<Long, List<Long>> vehicleAssignments;
    private Map<Long, List<Long>> driverAssignments;
    private String algorithmUsed;
    private Map<String, Object> optimizationDetails;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }

    public BigDecimal getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(BigDecimal totalDistance) {
        this.totalDistance = totalDistance;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public BigDecimal getOptimizationScore() {
        return optimizationScore;
    }

    public void setOptimizationScore(BigDecimal optimizationScore) {
        this.optimizationScore = optimizationScore;
    }

    public List<RouteInfo> getRoutes() {
        return routes;
    }

    public void setRoutes(List<RouteInfo> routes) {
        this.routes = routes;
    }

    public Map<Long, List<Long>> getVehicleAssignments() {
        return vehicleAssignments;
    }

    public void setVehicleAssignments(Map<Long, List<Long>> vehicleAssignments) {
        this.vehicleAssignments = vehicleAssignments;
    }

    public Map<Long, List<Long>> getDriverAssignments() {
        return driverAssignments;
    }

    public void setDriverAssignments(Map<Long, List<Long>> driverAssignments) {
        this.driverAssignments = driverAssignments;
    }

    public String getAlgorithmUsed() {
        return algorithmUsed;
    }

    public void setAlgorithmUsed(String algorithmUsed) {
        this.algorithmUsed = algorithmUsed;
    }

    public Map<String, Object> getOptimizationDetails() {
        return optimizationDetails;
    }

    public void setOptimizationDetails(Map<String, Object> optimizationDetails) {
        this.optimizationDetails = optimizationDetails;
    }
}
