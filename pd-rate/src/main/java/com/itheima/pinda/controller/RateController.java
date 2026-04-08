package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.base.R;
import com.itheima.pinda.base.entity.PageResponse;
import com.itheima.pinda.rate.entity.RateCalculation;
import com.itheima.pinda.rate.entity.RateRule;
import com.itheima.pinda.rate.entity.SpecialRate;
import com.itheima.pinda.rate.service.IRateCalculationService;
import com.itheima.pinda.rate.service.IRateRuleService;
import com.itheima.pinda.rate.service.ISpecialRateService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 费率管理控制器
 */
@Slf4j
@RestController
@RequestMapping("/rate")
@Api(tags = "费率管理")
public class RateController {

    @Autowired
    private IRateRuleService rateRuleService;

    @Autowired
    private IRateCalculationService rateCalculationService;

    @Autowired
    private ISpecialRateService specialRateService;

    // ==================== 费率规则管理 ====================

    @ApiOperation("分页查询费率规则")
    @GetMapping("/rule/page")
    public R<PageResponse<RateRule>> pageRateRules(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("规则类型") @RequestParam(required = false) String ruleType,
            @ApiParam("起始地点编码") @RequestParam(required = false) String startLocationCode,
            @ApiParam("目的地点编码") @RequestParam(required = false) String endLocationCode,
            @ApiParam("车型编码") @RequestParam(required = false) String vehicleTypeCode,
            @ApiParam("货物类型编码") @RequestParam(required = false) String cargoTypeCode,
            @ApiParam("规则状态") @RequestParam(required = false) String ruleStatus) {

        Page<RateRule> page = new Page<>(current, size);
        IPage<RateRule> result = rateRuleService.page(page, ruleType, startLocationCode, endLocationCode, vehicleTypeCode, cargoTypeCode, ruleStatus);
        
        return R.success(PageResponse.<RateRule>builder()
                .records(result.getRecords())
                .total(result.getTotal())
                .size(result.getSize())
                .current(result.getCurrent())
                .pages(result.getPages())
                .build());
    }

    @ApiOperation("根据ID查询费率规则")
    @GetMapping("/rule/{id}")
    public R<RateRule> getRateRuleById(@ApiParam("费率规则ID") @PathVariable Long id) {
        RateRule rateRule = rateRuleService.getById(id);
        return rateRule != null ? R.success(rateRule) : R.fail("费率规则不存在");
    }

    @ApiOperation("根据规则编码查询费率规则")
    @GetMapping("/rule/code/{ruleCode}")
    public R<RateRule> getRateRuleByCode(@ApiParam("费率规则编码") @PathVariable String ruleCode) {
        RateRule rateRule = rateRuleService.findByRuleCode(ruleCode);
        return rateRule != null ? R.success(rateRule) : R.fail("费率规则不存在");
    }

    @ApiOperation("创建费率规则")
    @PostMapping("/rule")
    public R<RateRule> createRateRule(@Valid @RequestBody RateRule rateRule) {
        try {
            RateRule created = rateRuleService.createRateRule(rateRule);
            return R.success(created);
        } catch (Exception e) {
            log.error("创建费率规则失败", e);
            return R.fail("创建费率规则失败: " + e.getMessage());
        }
    }

    @ApiOperation("更新费率规则")
    @PutMapping("/rule")
    public R<RateRule> updateRateRule(@Valid @RequestBody RateRule rateRule) {
        try {
            RateRule updated = rateRuleService.updateRateRule(rateRule);
            return R.success(updated);
        } catch (Exception e) {
            log.error("更新费率规则失败", e);
            return R.fail("更新费率规则失败: " + e.getMessage());
        }
    }

    @ApiOperation("删除费率规则")
    @DeleteMapping("/rule/{id}")
    public R<Boolean> deleteRateRule(@ApiParam("费率规则ID") @PathVariable Long id) {
        try {
            boolean result = rateRuleService.deleteRateRule(id);
            return result ? R.success(true) : R.fail("删除费率规则失败");
        } catch (Exception e) {
            log.error("删除费率规则失败", e);
            return R.fail("删除费率规则失败: " + e.getMessage());
        }
    }

    @ApiOperation("启用费率规则")
    @PutMapping("/rule/{id}/enable")
    public R<Boolean> enableRateRule(@ApiParam("费率规则ID") @PathVariable Long id) {
        try {
            boolean result = rateRuleService.enableRateRule(id);
            return result ? R.success(true) : R.fail("启用费率规则失败");
        } catch (Exception e) {
            log.error("启用费率规则失败", e);
            return R.fail("启用费率规则失败: " + e.getMessage());
        }
    }

    @ApiOperation("禁用费率规则")
    @PutMapping("/rule/{id}/disable")
    public R<Boolean> disableRateRule(@ApiParam("费率规则ID") @PathVariable Long id) {
        try {
            boolean result = rateRuleService.disableRateRule(id);
            return result ? R.success(true) : R.fail("禁用费率规则失败");
        } catch (Exception e) {
            log.error("禁用费率规则失败", e);
            return R.fail("禁用费率规则失败: " + e.getMessage());
        }
    }

    @ApiOperation("查询启用的费率规则")
    @GetMapping("/rule/enabled")
    public R<List<RateRule>> getEnabledRateRules() {
        List<RateRule> rateRules = rateRuleService.findEnabledRules();
        return R.success(rateRules);
    }

    @ApiOperation("根据路线查询费率规则")
    @GetMapping("/rule/route")
    public R<List<RateRule>> getRateRulesByRoute(
            @ApiParam("起始地点编码") @RequestParam String startLocationCode,
            @ApiParam("目的地点编码") @RequestParam String endLocationCode) {
        List<RateRule> rateRules = rateRuleService.findByRoute(startLocationCode, endLocationCode);
        return R.success(rateRules);
    }

    @ApiOperation("根据车型查询费率规则")
    @GetMapping("/rule/vehicle/{vehicleTypeCode}")
    public R<List<RateRule>> getRateRulesByVehicleType(@ApiParam("车型编码") @PathVariable String vehicleTypeCode) {
        List<RateRule> rateRules = rateRuleService.findByVehicleType(vehicleTypeCode);
        return R.success(rateRules);
    }

    @ApiOperation("根据货物类型查询费率规则")
    @GetMapping("/rule/cargo/{cargoTypeCode}")
    public R<List<RateRule>> getRateRulesByCargoType(@ApiParam("货物类型编码") @PathVariable String cargoTypeCode) {
        List<RateRule> rateRules = rateRuleService.findByCargoType(cargoTypeCode);
        return R.success(rateRules);
    }

    // ==================== 费率计算管理 ====================

    @ApiOperation("分页查询费率计算记录")
    @GetMapping("/calculation/page")
    public R<PageResponse<RateCalculation>> pageRateCalculations(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("订单编码") @RequestParam(required = false) String orderCode,
            @ApiParam("任务编码") @RequestParam(required = false) String taskCode,
            @ApiParam("起始地点编码") @RequestParam(required = false) String startLocationCode,
            @ApiParam("目的地点编码") @RequestParam(required = false) String endLocationCode,
            @ApiParam("计算状态") @RequestParam(required = false) String calculationStatus,
            @ApiParam("开始时间") @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
            @ApiParam("结束时间") @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime) {

        Page<RateCalculation> page = new Page<>(current, size);
        IPage<RateCalculation> result = rateCalculationService.page(page, orderCode, taskCode, startLocationCode, endLocationCode, calculationStatus, startTime, endTime);
        
        return R.success(PageResponse.<RateCalculation>builder()
                .records(result.getRecords())
                .total(result.getTotal())
                .size(result.getSize())
                .current(result.getCurrent())
                .pages(result.getPages())
                .build());
    }

    @ApiOperation("根据计算记录编码查询")
    @GetMapping("/calculation/code/{calculationCode}")
    public R<RateCalculation> getRateCalculationByCode(@ApiParam("计算记录编码") @PathVariable String calculationCode) {
        RateCalculation calculation = rateCalculationService.findByCalculationCode(calculationCode);
        return calculation != null ? R.success(calculation) : R.fail("计算记录不存在");
    }

    @ApiOperation("根据订单编码查询计算记录")
    @GetMapping("/calculation/order/{orderCode}")
    public R<List<RateCalculation>> getRateCalculationsByOrderCode(@ApiParam("订单编码") @PathVariable String orderCode) {
        List<RateCalculation> calculations = rateCalculationService.findByOrderCode(orderCode);
        return R.success(calculations);
    }

    @ApiOperation("根据任务编码查询计算记录")
    @GetMapping("/calculation/task/{taskCode}")
    public R<List<RateCalculation>> getRateCalculationsByTaskCode(@ApiParam("任务编码") @PathVariable String taskCode) {
        List<RateCalculation> calculations = rateCalculationService.findByTaskCode(taskCode);
        return R.success(calculations);
    }

    @ApiOperation("计算运费")
    @PostMapping("/calculation/calculate")
    public R<RateCalculation> calculateFreight(
            @ApiParam("订单编码") @RequestParam String orderCode,
            @ApiParam("任务编码") @RequestParam String taskCode,
            @ApiParam("起始地点编码") @RequestParam String startLocationCode,
            @ApiParam("目的地点编码") @RequestParam String endLocationCode,
            @ApiParam("距离(公里)") @RequestParam BigDecimal distance,
            @ApiParam("重量(吨)") @RequestParam BigDecimal weight,
            @ApiParam("体积(立方米)") @RequestParam BigDecimal volume,
            @ApiParam("车型编码") @RequestParam String vehicleTypeCode,
            @ApiParam("货物类型编码") @RequestParam String cargoTypeCode) {

        try {
            RateCalculation calculation = rateCalculationService.calculateFreight(
                orderCode, taskCode, startLocationCode, endLocationCode, distance, weight, volume, vehicleTypeCode, cargoTypeCode);
            return R.success(calculation);
        } catch (Exception e) {
            log.error("计算运费失败", e);
            return R.fail("计算运费失败: " + e.getMessage());
        }
    }

    @ApiOperation("重新计算运费")
    @PostMapping("/calculation/recalculate/{calculationCode}")
    public R<RateCalculation> recalculateFreight(@ApiParam("计算记录编码") @PathVariable String calculationCode) {
        try {
            RateCalculation calculation = rateCalculationService.recalculateFreight(calculationCode);
            return R.success(calculation);
        } catch (Exception e) {
            log.error("重新计算运费失败", e);
            return R.fail("重新计算运费失败: " + e.getMessage());
        }
    }

    @ApiOperation("查询失败的计算记录")
    @GetMapping("/calculation/failed")
    public R<List<RateCalculation>> getFailedCalculations() {
        List<RateCalculation> calculations = rateCalculationService.findFailedCalculations();
        return R.success(calculations);
    }

    // ==================== 特殊费率管理 ====================

    @ApiOperation("分页查询特殊费率")
    @GetMapping("/special/page")
    public R<PageResponse<SpecialRate>> pageSpecialRates(
            @ApiParam("当前页") @RequestParam(defaultValue = "1") Integer current,
            @ApiParam("每页大小") @RequestParam(defaultValue = "10") Integer size,
            @ApiParam("特殊费率类型") @RequestParam(required = false) String specialRateType,
            @ApiParam("地点编码") @RequestParam(required = false) String locationCode,
            @ApiParam("车型编码") @RequestParam(required = false) String vehicleTypeCode,
            @ApiParam("货物类型编码") @RequestParam(required = false) String cargoTypeCode,
            @ApiParam("特殊费率状态") @RequestParam(required = false) String specialRateStatus) {

        Page<SpecialRate> page = new Page<>(current, size);
        IPage<SpecialRate> result = specialRateService.page(page, specialRateType, locationCode, vehicleTypeCode, cargoTypeCode, specialRateStatus);
        
        return R.success(PageResponse.<SpecialRate>builder()
                .records(result.getRecords())
                .total(result.getTotal())
                .size(result.getSize())
                .current(result.getCurrent())
                .pages(result.getPages())
                .build());
    }

    @ApiOperation("根据ID查询特殊费率")
    @GetMapping("/special/{id}")
    public R<SpecialRate> getSpecialRateById(@ApiParam("特殊费率ID") @PathVariable Long id) {
        SpecialRate specialRate = specialRateService.getById(id);
        return specialRate != null ? R.success(specialRate) : R.fail("特殊费率不存在");
    }

    @ApiOperation("根据特殊费率编码查询")
    @GetMapping("/special/code/{specialRateCode}")
    public R<SpecialRate> getSpecialRateByCode(@ApiParam("特殊费率编码") @PathVariable String specialRateCode) {
        SpecialRate specialRate = specialRateService.findBySpecialRateCode(specialRateCode);
        return specialRate != null ? R.success(specialRate) : R.fail("特殊费率不存在");
    }

    @ApiOperation("创建特殊费率")
    @PostMapping("/special")
    public R<SpecialRate> createSpecialRate(@Valid @RequestBody SpecialRate specialRate) {
        try {
            SpecialRate created = specialRateService.createSpecialRate(specialRate);
            return R.success(created);
        } catch (Exception e) {
            log.error("创建特殊费率失败", e);
            return R.fail("创建特殊费率失败: " + e.getMessage());
        }
    }

    @ApiOperation("更新特殊费率")
    @PutMapping("/special")
    public R<SpecialRate> updateSpecialRate(@Valid @RequestBody SpecialRate specialRate) {
        try {
            SpecialRate updated = specialRateService.updateSpecialRate(specialRate);
            return R.success(updated);
        } catch (Exception e) {
            log.error("更新特殊费率失败", e);
            return R.fail("更新特殊费率失败: " + e.getMessage());
        }
    }

    @ApiOperation("删除特殊费率")
    @DeleteMapping("/special/{id}")
    public R<Boolean> deleteSpecialRate(@ApiParam("特殊费率ID") @PathVariable Long id) {
        try {
            boolean result = specialRateService.deleteSpecialRate(id);
            return result ? R.success(true) : R.fail("删除特殊费率失败");
        } catch (Exception e) {
            log.error("删除特殊费率失败", e);
            return R.fail("删除特殊费率失败: " + e.getMessage());
        }
    }

    @ApiOperation("启用特殊费率")
    @PutMapping("/special/{id}/enable")
    public R<Boolean> enableSpecialRate(@ApiParam("特殊费率ID") @PathVariable Long id) {
        try {
            boolean result = specialRateService.enableSpecialRate(id);
            return result ? R.success(true) : R.fail("启用特殊费率失败");
        } catch (Exception e) {
            log.error("启用特殊费率失败", e);
            return R.fail("启用特殊费率失败: " + e.getMessage());
        }
    }

    @ApiOperation("禁用特殊费率")
    @PutMapping("/special/{id}/disable")
    public R<Boolean> disableSpecialRate(@ApiParam("特殊费率ID") @PathVariable Long id) {
        try {
            boolean result = specialRateService.disableSpecialRate(id);
            return result ? R.success(true) : R.fail("禁用特殊费率失败");
        } catch (Exception e) {
            log.error("禁用特殊费率失败", e);
            return R.fail("禁用特殊费率失败: " + e.getMessage());
        }
    }

    @ApiOperation("查询启用的特殊费率")
    @GetMapping("/special/enabled")
    public R<List<SpecialRate>> getEnabledSpecialRates() {
        List<SpecialRate> specialRates = specialRateService.findEnabledSpecialRates();
        return R.success(specialRates);
    }

    @ApiOperation("根据类型查询特殊费率")
    @GetMapping("/special/type/{specialRateType}")
    public R<List<SpecialRate>> getSpecialRatesByType(@ApiParam("特殊费率类型") @PathVariable String specialRateType) {
        List<SpecialRate> specialRates = specialRateService.findByType(specialRateType);
        return R.success(specialRates);
    }

    @ApiOperation("查询生效期内的特殊费率")
    @GetMapping("/special/effective")
    public R<List<SpecialRate>> getEffectiveSpecialRates(@ApiParam("当前日期") @RequestParam String currentDate) {
        try {
            LocalDate date = LocalDate.parse(currentDate);
            List<SpecialRate> specialRates = specialRateService.findEffectiveRates(date);
            return R.success(specialRates);
        } catch (Exception e) {
            log.error("查询生效期内的特殊费率失败", e);
            return R.fail("查询生效期内的特殊费率失败: " + e.getMessage());
        }
    }
}
