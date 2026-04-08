package com.itheima.pinda.rate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.pinda.rate.entity.RateRule;

import java.util.List;

/**
 * 费率规则Service接口
 */
public interface IRateRuleService extends IService<RateRule> {

    /**
     * 分页查询费率规则
     */
    IPage<RateRule> page(Page<RateRule> page, String ruleType, String startLocationCode,
                        String endLocationCode, String vehicleTypeCode, String cargoTypeCode, String ruleStatus);

    /**
     * 根据条件查询费率规则
     */
    List<RateRule> findByConditions(String startLocationCode, String endLocationCode,
                                   String vehicleTypeCode, String cargoTypeCode, String ruleType, String ruleStatus);

    /**
     * 根据规则编码查询
     */
    RateRule findByRuleCode(String ruleCode);

    /**
     * 创建费率规则
     */
    RateRule createRateRule(RateRule rateRule);

    /**
     * 更新费率规则
     */
    RateRule updateRateRule(RateRule rateRule);

    /**
     * 删除费率规则
     */
    boolean deleteRateRule(Long id);

    /**
     * 启用费率规则
     */
    boolean enableRateRule(Long id);

    /**
     * 禁用费率规则
     */
    boolean disableRateRule(Long id);

    /**
     * 查询启用的费率规则
     */
    List<RateRule> findEnabledRules();

    /**
     * 根据优先级查询费率规则
     */
    List<RateRule> findByPriority(Integer priority);

    /**
     * 查询特定路线的费率规则
     */
    List<RateRule> findByRoute(String startLocationCode, String endLocationCode);

    /**
     * 查询特定车型的费率规则
     */
    List<RateRule> findByVehicleType(String vehicleTypeCode);

    /**
     * 查询特定货物类型的费率规则
     */
    List<RateRule> findByCargoType(String cargoTypeCode);

    /**
     * 生成费率规则编码
     */
    String generateRuleCode();
}
