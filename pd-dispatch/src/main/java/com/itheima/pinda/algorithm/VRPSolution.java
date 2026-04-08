package com.itheima.pinda.algorithm;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VRPSolution implements Cloneable {

    private final Map<Long, List<Long>> vehicleOrderAssignments = new HashMap<>();
    private final Map<Long, List<Long>> vehicleRoutes = new HashMap<>();
    private final Map<Long, BigDecimal> routeCosts = new HashMap<>();
    private BigDecimal totalCost = BigDecimal.ZERO;
    private BigDecimal totalDistance = BigDecimal.ZERO;
    private double fitness;

    public void assignOrderToVehicle(Long orderId, Long vehicleId) {
        vehicleOrderAssignments.computeIfAbsent(vehicleId, key -> new ArrayList<>()).add(orderId);
    }

    public Map<Long, List<Long>> getVehicleOrderAssignments() {
        return vehicleOrderAssignments;
    }

    public void setVehicleOrders(Long vehicleId, List<Long> orders) {
        vehicleOrderAssignments.put(vehicleId, orders);
    }

    public void setVehicleRoute(Long vehicleId, List<Long> route) {
        vehicleRoutes.put(vehicleId, route);
    }

    public void setRouteCost(Long vehicleId, BigDecimal cost) {
        routeCosts.put(vehicleId, cost);
        recalculateTotals();
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public BigDecimal getTotalDistance() {
        return totalDistance;
    }

    public double getFitness() {
        return fitness;
    }

    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    private void recalculateTotals() {
        BigDecimal costSum = BigDecimal.ZERO;
        for (BigDecimal cost : routeCosts.values()) {
            if (cost != null) {
                costSum = costSum.add(cost);
            }
        }
        this.totalCost = costSum;
        this.totalDistance = costSum;
    }

    @Override
    public VRPSolution clone() {
        VRPSolution copy = new VRPSolution();
        for (Map.Entry<Long, List<Long>> entry : vehicleOrderAssignments.entrySet()) {
            copy.vehicleOrderAssignments.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        for (Map.Entry<Long, List<Long>> entry : vehicleRoutes.entrySet()) {
            copy.vehicleRoutes.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
        copy.routeCosts.putAll(routeCosts);
        copy.totalCost = totalCost;
        copy.totalDistance = totalDistance;
        copy.fitness = fitness;
        return copy;
    }
}
