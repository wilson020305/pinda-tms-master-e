package com.itheima.pinda.algorithm;

import java.util.List;
import java.util.Map;

public class AlgorithmInput {

    private List<Long> orderIds;
    private List<Long> vehicleIds;
    private List<Long> driverIds;
    private Map<String, Object> optimizationObjectives;
    private Map<String, Object> constraintsConfig;
    private Integer maxExecutionTime;
    private List<OrderData> orders;
    private List<VehicleData> vehicles;
    private List<DriverData> drivers;
    private Map<String, Object> locationData;
    private Map<String, Object> trafficData;

    public List<Long> getOrderIds() {
        return orderIds;
    }

    public void setOrderIds(List<Long> orderIds) {
        this.orderIds = orderIds;
    }

    public List<Long> getVehicleIds() {
        return vehicleIds;
    }

    public void setVehicleIds(List<Long> vehicleIds) {
        this.vehicleIds = vehicleIds;
    }

    public List<Long> getDriverIds() {
        return driverIds;
    }

    public void setDriverIds(List<Long> driverIds) {
        this.driverIds = driverIds;
    }

    public Map<String, Object> getOptimizationObjectives() {
        return optimizationObjectives;
    }

    public void setOptimizationObjectives(Map<String, Object> optimizationObjectives) {
        this.optimizationObjectives = optimizationObjectives;
    }

    public Map<String, Object> getConstraintsConfig() {
        return constraintsConfig;
    }

    public void setConstraintsConfig(Map<String, Object> constraintsConfig) {
        this.constraintsConfig = constraintsConfig;
    }

    public Integer getMaxExecutionTime() {
        return maxExecutionTime;
    }

    public void setMaxExecutionTime(Integer maxExecutionTime) {
        this.maxExecutionTime = maxExecutionTime;
    }

    public List<OrderData> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderData> orders) {
        this.orders = orders;
    }

    public List<VehicleData> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<VehicleData> vehicles) {
        this.vehicles = vehicles;
    }

    public List<DriverData> getDrivers() {
        return drivers;
    }

    public void setDrivers(List<DriverData> drivers) {
        this.drivers = drivers;
    }

    public Map<String, Object> getLocationData() {
        return locationData;
    }

    public void setLocationData(Map<String, Object> locationData) {
        this.locationData = locationData;
    }

    public Map<String, Object> getTrafficData() {
        return trafficData;
    }

    public void setTrafficData(Map<String, Object> trafficData) {
        this.trafficData = trafficData;
    }
}
