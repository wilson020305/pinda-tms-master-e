package com.itheima.pinda.rate.api;

import com.itheima.pinda.base.R;
import com.itheima.pinda.base.entity.PageResponse;
import com.itheima.pinda.rate.entity.RateCalculation;
import com.itheima.pinda.rate.entity.RateRule;
import com.itheima.pinda.rate.entity.SpecialRate;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 费率管理Feign客户端接口
 */
@FeignClient(name = "pd-rate", path = "/rate")
public interface RateApi {

    // ==================== 费率规则管理 ====================

    /**
     * 分页查询费率规则
     */
    @GetMapping("/rule/page")
    R<PageResponse<RateRule>> pageRateRules(@RequestParam("current") Integer current,
                                           @RequestParam("size") Integer size,
                                           @RequestParam(value = "ruleType", required = false) String ruleType,
                                           @RequestParam(value = "startLocationCode", required = false) String startLocationCode,
                                           @RequestParam(value = "endLocationCode", required = false) String endLocationCode,
                                           @RequestParam(value = "vehicleTypeCode", required = false) String vehicleTypeCode,
                                           @RequestParam(value = "cargoTypeCode", required = false) String cargoTypeCode,
                                           @RequestParam(value = "ruleStatus", required = false) String ruleStatus);

    /**
     * 根据ID查询费率规则
     */
    @GetMapping("/rule/{id}")
    R<RateRule> getRateRuleById(@PathVariable("id") Long id);

    /**
     * 根据规则编码查询费率规则
     */
    @GetMapping("/rule/code/{ruleCode}")
    R<RateRule> getRateRuleByCode(@PathVariable("ruleCode") String ruleCode);

    /**
     * 创建费率规则
     */
    @PostMapping("/rule")
    R<RateRule> createRateRule(@RequestBody RateRule rateRule);

    /**
     * 更新费率规则
     */
    @PutMapping("/rule")
    R<RateRule> updateRateRule(@RequestBody RateRule rateRule);

    /**
     * 删除费率规则
     */
    @DeleteMapping("/rule/{id}")
    R<Boolean> deleteRateRule(@PathVariable("id") Long id);

    /**
     * 启用费率规则
     */
    @PutMapping("/rule/{id}/enable")
    R<Boolean> enableRateRule(@PathVariable("id") Long id);

    /**
     * 禁用费率规则
     */
    @PutMapping("/rule/{id}/disable")
    R<Boolean> disableRateRule(@PathVariable("id") Long id);

    /**
     * 查询启用的费率规则
     */
    @GetMapping("/rule/enabled")
    R<List<RateRule>> getEnabledRateRules();

    /**
     * 根据路线查询费率规则
     */
    @GetMapping("/rule/route")
    R<List<RateRule>> getRateRulesByRoute(@RequestParam("startLocationCode") String startLocationCode,
                                         @RequestParam("endLocationCode") String endLocationCode);

    /**
     * 根据车型查询费率规则
     */
    @GetMapping("/rule/vehicle/{vehicleTypeCode}")
    R<List<RateRule>> getRateRulesByVehicleType(@PathVariable("vehicleTypeCode") String vehicleTypeCode);

    /**
     * 根据货物类型查询费率规则
     */
    @GetMapping("/rule/cargo/{cargoTypeCode}")
    R<List<RateRule>> getRateRulesByCargoType(@PathVariable("cargoTypeCode") String cargoTypeCode);

    // ==================== 费率计算管理 ====================

    /**
     * 分页查询费率计算记录
     */
    @GetMapping("/calculation/page")
    R<PageResponse<RateCalculation>> pageRateCalculations(@RequestParam("current") Integer current,
                                                         @RequestParam("size") Integer size,
                                                         @RequestParam(value = "orderCode", required = false) String orderCode,
                                                         @RequestParam(value = "taskCode", required = false) String taskCode,
                                                         @RequestParam(value = "startLocationCode", required = false) String startLocationCode,
                                                         @RequestParam(value = "endLocationCode", required = false) String endLocationCode,
                                                         @RequestParam(value = "calculationStatus", required = false) String calculationStatus,
                                                         @RequestParam(value = "startTime", required = false) LocalDateTime startTime,
                                                         @RequestParam(value = "endTime", required = false) LocalDateTime endTime);

    /**
     * 根据计算记录编码查询
     */
    @GetMapping("/calculation/code/{calculationCode}")
    R<RateCalculation> getRateCalculationByCode(@PathVariable("calculationCode") String calculationCode);

    /**
     * 根据订单编码查询计算记录
     */
    @GetMapping("/calculation/order/{orderCode}")
    R<List<RateCalculation>> getRateCalculationsByOrderCode(@PathVariable("orderCode") String orderCode);

    /**
     * 根据任务编码查询计算记录
     */
    @GetMapping("/calculation/task/{taskCode}")
    R<List<RateCalculation>> getRateCalculationsByTaskCode(@PathVariable("taskCode") String taskCode);

    /**
     * 计算运费
     */
    @PostMapping("/calculation/calculate")
    R<RateCalculation> calculateFreight(@RequestParam("orderCode") String orderCode,
                                       @RequestParam("taskCode") String taskCode,
                                       @RequestParam("startLocationCode") String startLocationCode,
                                       @RequestParam("endLocationCode") String endLocationCode,
                                       @RequestParam("distance") BigDecimal distance,
                                       @RequestParam("weight") BigDecimal weight,
                                       @RequestParam("volume") BigDecimal volume,
                                       @RequestParam("vehicleTypeCode") String vehicleTypeCode,
                                       @RequestParam("cargoTypeCode") String cargoTypeCode);

    /**
     * 重新计算运费
     */
    @PostMapping("/calculation/recalculate/{calculationCode}")
    R<RateCalculation> recalculateFreight(@PathVariable("calculationCode") String calculationCode);

    /**
     * 查询失败的计算记录
     */
    @GetMapping("/calculation/failed")
    R<List<RateCalculation>> getFailedCalculations();

    // ==================== 特殊费率管理 ====================

    /**
     * 分页查询特殊费率
     */
    @GetMapping("/special/page")
    R<PageResponse<SpecialRate>> pageSpecialRates(@RequestParam("current") Integer current,
                                                 @RequestParam("size") Integer size,
                                                 @RequestParam(value = "specialRateType", required = false) String specialRateType,
                                                 @RequestParam(value = "locationCode", required = false) String locationCode,
                                                 @RequestParam(value = "vehicleTypeCode", required = false) String vehicleTypeCode,
                                                 @RequestParam(value = "cargoTypeCode", required = false) String cargoTypeCode,
                                                 @RequestParam(value = "specialRateStatus", required = false) String specialRateStatus);

    /**
     * 根据ID查询特殊费率
     */
    @GetMapping("/special/{id}")
    R<SpecialRate> getSpecialRateById(@PathVariable("id") Long id);

    /**
     * 根据特殊费率编码查询
     */
    @GetMapping("/special/code/{specialRateCode}")
    R<SpecialRate> getSpecialRateByCode(@PathVariable("specialRateCode") String specialRateCode);

    /**
     * 创建特殊费率
     */
    @PostMapping("/special")
    R<SpecialRate> createSpecialRate(@RequestBody SpecialRate specialRate);

    /**
     * 更新特殊费率
     */
    @PutMapping("/special")
    R<SpecialRate> updateSpecialRate(@RequestBody SpecialRate specialRate);

    /**
     * 删除特殊费率
     */
    @DeleteMapping("/special/{id}")
    R<Boolean> deleteSpecialRate(@PathVariable("id") Long id);

    /**
     * 启用特殊费率
     */
    @PutMapping("/special/{id}/enable")
    R<Boolean> enableSpecialRate(@PathVariable("id") Long id);

    /**
     * 禁用特殊费率
     */
    @PutMapping("/special/{id}/disable")
    R<Boolean> disableSpecialRate(@PathVariable("id") Long id);

    /**
     * 查询启用的特殊费率
     */
    @GetMapping("/special/enabled")
    R<List<SpecialRate>> getEnabledSpecialRates();

    /**
     * 根据类型查询特殊费率
     */
    @GetMapping("/special/type/{specialRateType}")
    R<List<SpecialRate>> getSpecialRatesByType(@PathVariable("specialRateType") String specialRateType);

    /**
     * 查询生效期内的特殊费率
     */
    @GetMapping("/special/effective")
    R<List<SpecialRate>> getEffectiveSpecialRates(@RequestParam("currentDate") String currentDate);
}
