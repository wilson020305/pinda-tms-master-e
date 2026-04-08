package com.itheima.pinda.algorithm;

import com.itheima.pinda.DTO.DispatchTaskCreateDTO;
import com.itheima.pinda.vo.DispatchResultVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 智能调度算法引擎
 * 
 * @author itheima
 * @since 2025-01-14
 */
@Slf4j
@Component
public class DispatchAlgorithmEngine {

    private final ThreadPoolExecutor algorithmExecutor;
    private final Map<String, AlgorithmStrategy> algorithmStrategies;

    public DispatchAlgorithmEngine() {
        // 初始化算法执行线程池
        this.algorithmExecutor = new ThreadPoolExecutor(
            4, 8, 60L, TimeUnit.SECONDS,
            new java.util.concurrent.LinkedBlockingQueue<>(100)
        );
        
        // 初始化算法策略
        this.algorithmStrategies = new HashMap<>();
        initializeAlgorithmStrategies();
    }

    /**
     * 执行智能调度算法
     *
     * @param taskCreateDTO 调度任务创建参数
     * @return 调度结果
     */
    public CompletableFuture<DispatchResultVO> executeDispatch(DispatchTaskCreateDTO taskCreateDTO) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                log.info("开始执行智能调度算法，任务：{}", taskCreateDTO.getTaskName());
                
                // 1. 选择合适的算法
                AlgorithmStrategy strategy = selectAlgorithm(taskCreateDTO);
                
                // 2. 准备算法输入数据
                AlgorithmInput input = prepareAlgorithmInput(taskCreateDTO);
                
                // 3. 执行算法
                long startTime = System.currentTimeMillis();
                AlgorithmOutput output = strategy.execute(input);
                long executionTime = System.currentTimeMillis() - startTime;
                
                // 4. 构建调度结果
                DispatchResultVO result = buildDispatchResult(output, executionTime);
                
                log.info("智能调度算法执行完成，耗时：{}ms，优化评分：{}", 
                        executionTime, result.getOptimizationScore());
                
                return result;
                
            } catch (Exception e) {
                log.error("智能调度算法执行失败", e);
                throw new RuntimeException("调度算法执行失败：" + e.getMessage());
            }
        }, algorithmExecutor);
    }

    /**
     * 选择合适的算法策略
     */
    private AlgorithmStrategy selectAlgorithm(DispatchTaskCreateDTO taskCreateDTO) {
        String algorithmType = taskCreateDTO.getAlgorithmType();
        
        // 如果未指定算法类型，根据任务特征自动选择
        if (algorithmType == null || algorithmType.isEmpty()) {
            algorithmType = autoSelectAlgorithm(taskCreateDTO);
        }
        
        AlgorithmStrategy strategy = algorithmStrategies.get(algorithmType);
        if (strategy == null) {
            log.warn("未找到指定的算法策略：{}，使用默认算法", algorithmType);
            strategy = algorithmStrategies.get("Genetic VRP");
        }
        
        return strategy;
    }

    /**
     * 自动选择算法
     */
    private String autoSelectAlgorithm(DispatchTaskCreateDTO taskCreateDTO) {
        int orderCount = taskCreateDTO.getOrderCount();
        
        // 根据订单数量和任务类型选择算法
        if (taskCreateDTO.getTaskType() == com.itheima.pinda.enums.TaskType.EMERGENCY) {
            return "Enhanced A*"; // 紧急任务使用快速路径算法
        } else if (orderCount <= 50) {
            return "Enhanced A*"; // 小规模问题使用精确算法
        } else if (orderCount <= 200) {
            return "Genetic VRP"; // 中等规模使用遗传算法
        } else {
            return "Ant Colony VRP"; // 大规模问题使用蚁群算法
        }
    }

    /**
     * 准备算法输入数据
     */
    private AlgorithmInput prepareAlgorithmInput(DispatchTaskCreateDTO taskCreateDTO) {
        AlgorithmInput input = new AlgorithmInput();
        
        // 设置基本参数
        input.setOrderIds(taskCreateDTO.getOrderIds());
        input.setVehicleIds(taskCreateDTO.getVehicleIds());
        input.setDriverIds(taskCreateDTO.getDriverIds());
        input.setOptimizationObjectives(taskCreateDTO.getOptimizationObjectives());
        input.setConstraintsConfig(taskCreateDTO.getConstraintsConfig());
        input.setMaxExecutionTime(taskCreateDTO.getMaxExecutionTime());
        
        // 加载订单数据（这里应该从数据库加载真实数据）
        input.setOrders(loadOrderData(taskCreateDTO.getOrderIds()));
        
        // 加载车辆数据
        input.setVehicles(loadVehicleData(taskCreateDTO.getVehicleIds()));
        
        // 加载司机数据
        input.setDrivers(loadDriverData(taskCreateDTO.getDriverIds()));
        
        // 加载地理数据和交通数据
        input.setLocationData(loadLocationData());
        input.setTrafficData(loadTrafficData());
        
        return input;
    }

    /**
     * 构建调度结果
     */
    private DispatchResultVO buildDispatchResult(AlgorithmOutput output, long executionTime) {
        DispatchResultVO result = new DispatchResultVO();
        
        result.setSuccess(output.isSuccess());
        result.setExecutionTime((int) executionTime);
        result.setTotalDistance(output.getTotalDistance());
        result.setTotalCost(output.getTotalCost());
        result.setOptimizationScore(output.getOptimizationScore());
        result.setRoutes(output.getRoutes());
        result.setVehicleAssignments(output.getVehicleAssignments());
        result.setDriverAssignments(output.getDriverAssignments());
        result.setAlgorithmUsed(output.getAlgorithmUsed());
        result.setOptimizationDetails(output.getOptimizationDetails());
        
        return result;
    }

    /**
     * 初始化算法策略
     */
    private void initializeAlgorithmStrategies() {
        // 注册各种算法策略
        algorithmStrategies.put("Enhanced A*", new EnhancedAStarStrategy());
        algorithmStrategies.put("Genetic VRP", new GeneticVRPStrategy());
        algorithmStrategies.put("Ant Colony VRP", new AntColonyVRPStrategy());
        algorithmStrategies.put("NSGA-II Multi-Objective", new NSGAIIStrategy());
    }

    /**
     * 加载订单数据（模拟实现）
     */
    private List<OrderData> loadOrderData(List<Long> orderIds) {
        List<OrderData> orders = new ArrayList<>();
        
        for (Long orderId : orderIds) {
            OrderData order = new OrderData();
            order.setId(orderId);
            order.setPickupLocation("39.9042,116.4074"); // 模拟坐标
            order.setDeliveryLocation("39.9142,116.4174");
            order.setWeight(new BigDecimal("1.5"));
            order.setVolume(new BigDecimal("0.8"));
            order.setTimeWindow("09:00-18:00");
            order.setPriority(1);
            orders.add(order);
        }
        
        return orders;
    }

    /**
     * 加载车辆数据（模拟实现）
     */
    private List<VehicleData> loadVehicleData(List<Long> vehicleIds) {
        List<VehicleData> vehicles = new ArrayList<>();
        
        if (vehicleIds != null) {
            for (Long vehicleId : vehicleIds) {
                VehicleData vehicle = new VehicleData();
                vehicle.setId(vehicleId);
                vehicle.setCapacity(new BigDecimal("5.0"));
                vehicle.setCurrentLocation("39.9042,116.4074");
                vehicle.setFuelLevel(new BigDecimal("80.0"));
                vehicle.setCostPerKm(new BigDecimal("2.5"));
                vehicles.add(vehicle);
            }
        }
        
        return vehicles;
    }

    /**
     * 加载司机数据（模拟实现）
     */
    private List<DriverData> loadDriverData(List<Long> driverIds) {
        List<DriverData> drivers = new ArrayList<>();
        
        if (driverIds != null) {
            for (Long driverId : driverIds) {
                DriverData driver = new DriverData();
                driver.setId(driverId);
                driver.setSkillLevel("SENIOR");
                driver.setCurrentLocation("39.9042,116.4074");
                driver.setWorkingHours(480); // 8小时
                driver.setMaxWorkingHours(600); // 10小时
                drivers.add(driver);
            }
        }
        
        return drivers;
    }

    /**
     * 加载位置数据（模拟实现）
     */
    private Map<String, Object> loadLocationData() {
        Map<String, Object> locationData = new HashMap<>();
        locationData.put("depot", "39.9042,116.4074");
        locationData.put("serviceArea", "北京市朝阳区");
        return locationData;
    }

    /**
     * 加载交通数据（模拟实现）
     */
    private Map<String, Object> loadTrafficData() {
        Map<String, Object> trafficData = new HashMap<>();
        trafficData.put("averageSpeed", 35.0);
        trafficData.put("congestionLevel", "MEDIUM");
        trafficData.put("updateTime", System.currentTimeMillis());
        return trafficData;
    }

    /**
     * 关闭算法引擎
     */
    public void shutdown() {
        if (algorithmExecutor != null && !algorithmExecutor.isShutdown()) {
            algorithmExecutor.shutdown();
            try {
                if (!algorithmExecutor.awaitTermination(60, TimeUnit.SECONDS)) {
                    algorithmExecutor.shutdownNow();
                }
            } catch (InterruptedException e) {
                algorithmExecutor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }
}
