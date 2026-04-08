package com.itheima.pinda.rate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.rate.entity.RateRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 费率规则Mapper接口
 */
@Mapper
public interface RateRuleMapper extends BaseMapper<RateRule> {

    /**
     * 分页查询费率规则
     */
    IPage<RateRule> selectPage(Page<RateRule> page, @Param("ruleType") String ruleType,
                              @Param("startLocationCode") String startLocationCode,
                              @Param("endLocationCode") String endLocationCode,
                              @Param("vehicleTypeCode") String vehicleTypeCode,
                              @Param("cargoTypeCode") String cargoTypeCode,
                              @Param("ruleStatus") String ruleStatus);

    /**
     * 根据条件查询费率规则
     */
    List<RateRule> selectByConditions(@Param("startLocationCode") String startLocationCode,
                                     @Param("endLocationCode") String endLocationCode,
                                     @Param("vehicleTypeCode") String vehicleTypeCode,
                                     @Param("cargoTypeCode") String cargoTypeCode,
                                     @Param("ruleType") String ruleType,
                                     @Param("ruleStatus") String ruleStatus);

    /**
     * 根据规则编码查询
     */
    RateRule selectByRuleCode(@Param("ruleCode") String ruleCode);

    /**
     * 查询启用的费率规则
     */
    List<RateRule> selectEnabledRules();

    /**
     * 根据优先级查询费率规则
     */
    List<RateRule> selectByPriority(@Param("priority") Integer priority);

    /**
     * 查询特定路线的费率规则
     */
    List<RateRule> selectByRoute(@Param("startLocationCode") String startLocationCode,
                                @Param("endLocationCode") String endLocationCode);

    /**
     * 查询特定车型的费率规则
     */
    List<RateRule> selectByVehicleType(@Param("vehicleTypeCode") String vehicleTypeCode);

    /**
     * 查询特定货物类型的费率规则
     */
    List<RateRule> selectByCargoType(@Param("cargoTypeCode") String cargoTypeCode);
}
