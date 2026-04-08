package com.itheima.pinda.algorithm;

/**
 * 算法策略接口
 *
 * @author itheima
 * @since 2025-01-14
 */
public interface AlgorithmStrategy {

    /**
     * 执行算法
     *
     * @param input 算法输入
     * @return 算法输出
     */
    AlgorithmOutput execute(AlgorithmInput input);

    /**
     * 获取算法名称
     *
     * @return 算法名称
     */
    String getAlgorithmName();

    /**
     * 获取算法描述
     *
     * @return 算法描述
     */
    String getDescription();

    /**
     * 检查算法是否适用于给定的输入
     *
     * @param input 算法输入
     * @return 是否适用
     */
    boolean isApplicable(AlgorithmInput input);

    /**
     * 获取算法的预估执行时间（毫秒）
     *
     * @param input 算法输入
     * @return 预估执行时间
     */
    long getEstimatedExecutionTime(AlgorithmInput input);
}
