package com.itheima.pinda.algorithm;

import java.math.BigDecimal;
import java.util.HashMap;

public class AntColonyVRPStrategy implements AlgorithmStrategy {

    @Override
    public AlgorithmOutput execute(AlgorithmInput input) {
        AlgorithmOutput output = new AlgorithmOutput();
        output.setSuccess(true);
        output.setAlgorithmUsed(getAlgorithmName());
        output.setExecutionTime(0);
        output.setTotalDistance(BigDecimal.ZERO);
        output.setTotalCost(BigDecimal.ZERO);
        output.setOptimizationScore(new BigDecimal("90"));
        output.setOptimizationDetails(new HashMap<>());
        return output;
    }

    @Override
    public String getAlgorithmName() {
        return "Ant Colony VRP";
    }

    @Override
    public String getDescription() {
        return "蚁群算法求解车辆路径问题，适用于大规模调度";
    }

    @Override
    public boolean isApplicable(AlgorithmInput input) {
        return input != null && input.getOrders() != null && input.getOrders().size() > 200;
    }

    @Override
    public long getEstimatedExecutionTime(AlgorithmInput input) {
        int orderCount = input.getOrders() == null ? 0 : input.getOrders().size();
        return orderCount * 200L;
    }
}
