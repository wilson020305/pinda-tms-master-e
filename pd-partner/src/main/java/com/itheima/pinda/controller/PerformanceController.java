package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.entity.Performance;
import com.itheima.pinda.service.PerformanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@Api(tags = "合作伙伴KPI绩效")
@RestController
@RequestMapping("/partner/{partnerId}/performances")
@Validated
public class PerformanceController {

    @Autowired
    private PerformanceService performanceService;

    @ApiOperation("分页查询绩效")
    @GetMapping("/page")
    public Result page(@ApiParam("伙伴ID") @PathVariable Long partnerId,
                       @ApiParam("周期yyyy-MM") @RequestParam(required = false) String period,
                       @ApiParam("等级") @RequestParam(required = false) String level,
                       @RequestParam(defaultValue = "1") long current,
                       @RequestParam(defaultValue = "10") long size) {
        IPage<Performance> page = performanceService.pageByPartner(partnerId, period, level, current, size);
        return Result.ok().put("data", page);
    }

    @ApiOperation("创建绩效")
    @PostMapping
    public Result create(@ApiParam("伙伴ID") @PathVariable Long partnerId,
                         @Valid @RequestBody Performance performance) {
        try {
            log.info("创建绩效评估入参，partnerId={}，body={}", partnerId, performance);
            performance.setPartnerId(partnerId);
            Long id = performanceService.create(performance);
            return Result.ok("创建成功").put("data", id);
        } catch (Exception e) {
            log.error("创建绩效评估失败，partnerId={}，body={}，错误：{}", partnerId, performance, e.getMessage(), e);
            return Result.error("创建失败：" + e.getMessage());
        }
    }

    @ApiOperation("更新绩效")
    @PutMapping("/{id}")
    public Result update(@ApiParam("伙伴ID") @PathVariable Long partnerId,
                         @ApiParam("绩效ID") @PathVariable Long id,
                         @Valid @RequestBody Performance performance) {
        performance.setId(id).setPartnerId(partnerId);
        boolean ok = performanceService.update(performance);
        return ok ? Result.ok("更新成功") : Result.error("更新失败");
    }

    @ApiOperation("删除绩效")
    @DeleteMapping("/{id}")
    public Result delete(@ApiParam("绩效ID") @PathVariable Long id) {
        boolean ok = performanceService.remove(id);
        return ok ? Result.ok("删除成功") : Result.error("删除失败");
    }
}

