package com.itheima.pinda.algorithm;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.*;

/**
 * 遗传算法求解车辆路径问题策略
 *
 * @author itheima
 * @since 2025-01-14
 */
@Slf4j
public class GeneticVRPStrategy implements AlgorithmStrategy {

    private static final int POPULATION_SIZE = 100;
    private static final double MUTATION_RATE = 0.1;
    private static final double CROSSOVER_RATE = 0.8;
    private static final int MAX_GENERATIONS = 1000;
    private static final int ELITE_SIZE = 10;

    @Override
    public AlgorithmOutput execute(AlgorithmInput input) {
        log.info("开始执行遗传算法VRP求解，订单数量：{}", input.getOrders().size());
        
        long startTime = System.currentTimeMillis();
        
        try {
            // 1. 初始化种群
            Population population = initializePopulation(input);
            
            VRPSolution bestSolution = null;
            double bestFitness = Double.MAX_VALUE;
            
            // 2. 进化过程
            for (int generation = 0; generation < MAX_GENERATIONS; generation++) {
                // 评估适应度
                evaluateFitness(population, input);
                
                // 记录最佳解
                VRPSolution currentBest = population.getBestSolution();
                double currentFitness = currentBest.getFitness();
                
                if (currentFitness < bestFitness) {
                    bestFitness = currentFitness;
                    bestSolution = currentBest.clone();
                    log.debug("第{}代找到更好解，适应度：{}", generation, bestFitness);
                }
                
                // 检查收敛条件
                if (hasConverged(population) || 
                    System.currentTimeMillis() - startTime > input.getMaxExecutionTime() * 1000) {
                    log.info("算法在第{}代收敛或超时", generation);
                    break;
                }
                
                // 选择、交叉、变异
                population = evolvePopulation(population, input);
            }
            
            long executionTime = System.currentTimeMillis() - startTime;
            
            // 3. 构建输出结果
            return buildAlgorithmOutput(bestSolution, executionTime, input);
            
        } catch (Exception e) {
            log.error("遗传算法执行失败", e);
            return createFailureOutput(e.getMessage());
        }
    }

    /**
     * 初始化种群
     */
    private Population initializePopulation(AlgorithmInput input) {
        Population population = new Population(POPULATION_SIZE);
        
        for (int i = 0; i < POPULATION_SIZE; i++) {
            VRPSolution solution = createRandomSolution(input);
            population.addSolution(solution);
        }
        
        return population;
    }

    /**
     * 创建随机解
     */
    private VRPSolution createRandomSolution(AlgorithmInput input) {
        VRPSolution solution = new VRPSolution();
        List<OrderData> orders = new ArrayList<>(input.getOrders());
        List<VehicleData> vehicles = input.getVehicles();
        
        // 随机打乱订单顺序
        Collections.shuffle(orders);
        
        // 为每个车辆分配订单
        int vehicleIndex = 0;
        for (OrderData order : orders) {
            if (vehicleIndex >= vehicles.size()) {
                vehicleIndex = 0;
            }
            
            VehicleData vehicle = vehicles.get(vehicleIndex);
            solution.assignOrderToVehicle(order.getId(), vehicle.getId());
            
            vehicleIndex++;
        }
        
        // 计算路径
        calculateRoutes(solution, input);
        
        return solution;
    }

    /**
     * 计算路径
     */
    private void calculateRoutes(VRPSolution solution, AlgorithmInput input) {
        Map<Long, List<Long>> vehicleOrders = solution.getVehicleOrderAssignments();
        
        for (Map.Entry<Long, List<Long>> entry : vehicleOrders.entrySet()) {
            Long vehicleId = entry.getKey();
            List<Long> orderIds = entry.getValue();
            
            // 使用最近邻算法优化路径顺序
            List<Long> optimizedRoute = optimizeRouteOrder(orderIds, input);
            solution.setVehicleRoute(vehicleId, optimizedRoute);
            
            // 计算路径成本
            BigDecimal routeCost = calculateRouteCost(optimizedRoute, input);
            solution.setRouteCost(vehicleId, routeCost);
        }
    }

    /**
     * 使用最近邻算法优化路径顺序
     */
    private List<Long> optimizeRouteOrder(List<Long> orderIds, AlgorithmInput input) {
        if (orderIds.size() <= 1) {
            return new ArrayList<>(orderIds);
        }
        
        List<Long> optimizedRoute = new ArrayList<>();
        Set<Long> unvisited = new HashSet<>(orderIds);
        
        // 从第一个订单开始
        Long current = orderIds.get(0);
        optimizedRoute.add(current);
        unvisited.remove(current);
        
        // 贪心选择最近的下一个订单
        while (!unvisited.isEmpty()) {
            Long nearest = findNearestOrder(current, unvisited, input);
            optimizedRoute.add(nearest);
            unvisited.remove(nearest);
            current = nearest;
        }
        
        return optimizedRoute;
    }

    /**
     * 找到最近的订单
     */
    private Long findNearestOrder(Long currentOrderId, Set<Long> candidates, AlgorithmInput input) {
        OrderData currentOrder = findOrderById(currentOrderId, input.getOrders());
        
        Long nearest = null;
        double minDistance = Double.MAX_VALUE;
        
        for (Long candidateId : candidates) {
            OrderData candidate = findOrderById(candidateId, input.getOrders());
            double distance = calculateDistance(
                currentOrder.getDeliveryLocation(), 
                candidate.getPickupLocation()
            );
            
            if (distance < minDistance) {
                minDistance = distance;
                nearest = candidateId;
            }
        }
        
        return nearest;
    }

    /**
     * 计算路径成本
     */
    private BigDecimal calculateRouteCost(List<Long> route, AlgorithmInput input) {
        if (route.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        double totalDistance = 0.0;
        String lastLocation = (String) input.getLocationData().get("depot");
        
        for (Long orderId : route) {
            OrderData order = findOrderById(orderId, input.getOrders());
            
            // 到取货点的距离
            totalDistance += calculateDistance(lastLocation, order.getPickupLocation());
            
            // 从取货点到送货点的距离
            totalDistance += calculateDistance(order.getPickupLocation(), order.getDeliveryLocation());
            
            lastLocation = order.getDeliveryLocation();
        }
        
        // 回到仓库的距离
        totalDistance += calculateDistance(lastLocation, (String) input.getLocationData().get("depot"));
        
        return BigDecimal.valueOf(totalDistance * 2.5); // 假设每公里成本2.5元
    }

    /**
     * 评估种群适应度
     */
    private void evaluateFitness(Population population, AlgorithmInput input) {
        for (VRPSolution solution : population.getSolutions()) {
            double fitness = calculateFitness(solution, input);
            solution.setFitness(fitness);
        }
        
        population.sortByFitness();
    }

    /**
     * 计算适应度（多目标优化）
     */
    private double calculateFitness(VRPSolution solution, AlgorithmInput input) {
        double totalCost = solution.getTotalCost().doubleValue();
        double totalDistance = solution.getTotalDistance().doubleValue();
        double vehicleUtilization = calculateVehicleUtilization(solution, input);
        double timeWindowViolation = calculateTimeWindowViolation(solution, input);
        double capacityViolation = calculateCapacityViolation(solution, input);
        
        // 多目标加权评分
        double costWeight = 0.4;
        double distanceWeight = 0.3;
        double utilizationWeight = 0.2;
        double penaltyWeight = 0.1;
        
        return costWeight * totalCost +
               distanceWeight * totalDistance +
               utilizationWeight * (1.0 - vehicleUtilization) +
               penaltyWeight * (timeWindowViolation + capacityViolation) * 1000;
    }

    /**
     * 进化种群
     */
    private Population evolvePopulation(Population population, AlgorithmInput input) {
        Population newPopulation = new Population(POPULATION_SIZE);
        
        // 保留精英个体
        for (int i = 0; i < ELITE_SIZE; i++) {
            newPopulation.addSolution(population.getSolution(i).clone());
        }
        
        // 生成新个体
        while (newPopulation.size() < POPULATION_SIZE) {
            // 选择父代
            VRPSolution parent1 = tournamentSelection(population);
            VRPSolution parent2 = tournamentSelection(population);
            
            // 交叉
            VRPSolution offspring = crossover(parent1, parent2, input);
            
            // 变异
            if (Math.random() < MUTATION_RATE) {
                mutate(offspring, input);
            }
            
            newPopulation.addSolution(offspring);
        }
        
        return newPopulation;
    }

    /**
     * 锦标赛选择
     */
    private VRPSolution tournamentSelection(Population population) {
        int tournamentSize = 5;
        VRPSolution best = null;
        
        for (int i = 0; i < tournamentSize; i++) {
            int randomIndex = (int) (Math.random() * population.size());
            VRPSolution candidate = population.getSolution(randomIndex);
            
            if (best == null || candidate.getFitness() < best.getFitness()) {
                best = candidate;
            }
        }
        
        return best;
    }

    /**
     * 交叉操作
     */
    private VRPSolution crossover(VRPSolution parent1, VRPSolution parent2, AlgorithmInput input) {
        if (Math.random() > CROSSOVER_RATE) {
            return parent1.clone();
        }
        
        // 实现订单交换交叉
        VRPSolution offspring = parent1.clone();
        Map<Long, List<Long>> p1Assignments = parent1.getVehicleOrderAssignments();
        Map<Long, List<Long>> p2Assignments = parent2.getVehicleOrderAssignments();
        
        // 随机选择一些订单从parent2复制到offspring
        for (Map.Entry<Long, List<Long>> entry : p2Assignments.entrySet()) {
            if (Math.random() < 0.3) { // 30%概率交换
                Long vehicleId = entry.getKey();
                List<Long> orders = entry.getValue();
                offspring.setVehicleOrders(vehicleId, new ArrayList<>(orders));
            }
        }
        
        // 重新计算路径
        calculateRoutes(offspring, input);
        
        return offspring;
    }

    /**
     * 变异操作
     */
    private void mutate(VRPSolution solution, AlgorithmInput input) {
        Map<Long, List<Long>> assignments = solution.getVehicleOrderAssignments();
        List<Long> vehicles = new ArrayList<>(assignments.keySet());
        
        if (vehicles.size() < 2) return;
        
        // 随机选择两个车辆
        Long vehicle1 = vehicles.get((int) (Math.random() * vehicles.size()));
        Long vehicle2 = vehicles.get((int) (Math.random() * vehicles.size()));
        
        if (vehicle1.equals(vehicle2)) return;
        
        List<Long> orders1 = assignments.get(vehicle1);
        List<Long> orders2 = assignments.get(vehicle2);
        
        if (!orders1.isEmpty() && !orders2.isEmpty()) {
            // 交换一个订单
            Long order1 = orders1.get((int) (Math.random() * orders1.size()));
            Long order2 = orders2.get((int) (Math.random() * orders2.size()));
            
            orders1.remove(order1);
            orders2.remove(order2);
            orders1.add(order2);
            orders2.add(order1);
            
            // 重新计算路径
            calculateRoutes(solution, input);
        }
    }

    /**
     * 构建算法输出
     */
    private AlgorithmOutput buildAlgorithmOutput(VRPSolution solution, long executionTime, AlgorithmInput input) {
        AlgorithmOutput output = new AlgorithmOutput();
        
        output.setSuccess(true);
        output.setAlgorithmUsed("Genetic VRP");
        output.setExecutionTime(executionTime);
        output.setTotalDistance(solution.getTotalDistance());
        output.setTotalCost(solution.getTotalCost());
        output.setOptimizationScore(BigDecimal.valueOf(100.0 - solution.getFitness() / 100.0));
        
        // 设置路径信息
        output.setRoutes(convertToRouteInfo(solution, input));
        output.setVehicleAssignments(solution.getVehicleOrderAssignments());
        
        // 设置优化详情
        Map<String, Object> details = new HashMap<>();
        details.put("generations", MAX_GENERATIONS);
        details.put("populationSize", POPULATION_SIZE);
        details.put("finalFitness", solution.getFitness());
        output.setOptimizationDetails(details);
        
        return output;
    }

    // 辅助方法实现...
    private boolean hasConverged(Population population) {
        return false; // 简化实现
    }
    
    private double calculateVehicleUtilization(VRPSolution solution, AlgorithmInput input) {
        return 0.8; // 简化实现
    }
    
    private double calculateTimeWindowViolation(VRPSolution solution, AlgorithmInput input) {
        return 0.0; // 简化实现
    }
    
    private double calculateCapacityViolation(VRPSolution solution, AlgorithmInput input) {
        return 0.0; // 简化实现
    }
    
    private List<RouteInfo> convertToRouteInfo(VRPSolution solution, AlgorithmInput input) {
        return new ArrayList<>(); // 简化实现
    }
    
    private OrderData findOrderById(Long orderId, List<OrderData> orders) {
        return orders.stream()
            .filter(order -> order.getId().equals(orderId))
            .findFirst()
            .orElse(null);
    }
    
    private double calculateDistance(String location1, String location2) {
        // 简化的距离计算
        return Math.random() * 10 + 1;
    }
    
    private AlgorithmOutput createFailureOutput(String errorMessage) {
        AlgorithmOutput output = new AlgorithmOutput();
        output.setSuccess(false);
        output.setErrorMessage(errorMessage);
        return output;
    }

    @Override
    public String getAlgorithmName() {
        return "Genetic VRP";
    }

    @Override
    public String getDescription() {
        return "遗传算法求解车辆路径问题，适用于中等规模的调度任务";
    }

    @Override
    public boolean isApplicable(AlgorithmInput input) {
        int orderCount = input.getOrders().size();
        return orderCount >= 20 && orderCount <= 500;
    }

    @Override
    public long getEstimatedExecutionTime(AlgorithmInput input) {
        int orderCount = input.getOrders().size();
        return orderCount * 100L; // 简化的时间估算
    }
}
