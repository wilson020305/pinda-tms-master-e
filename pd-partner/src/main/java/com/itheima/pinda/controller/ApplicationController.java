package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.entity.Application;
import com.itheima.pinda.enums.ApplicationStatus;
import com.itheima.pinda.service.ApplicationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@Api(tags = "合作伙伴资质审核")
@RestController
@RequestMapping("/partner/application")
@Validated
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @ApiOperation("分页查询申请")
    @GetMapping("/page")
    public Result page(@ApiParam("名称关键词") @RequestParam(required = false) String name,
                       @ApiParam("类型") @RequestParam(required = false) String type,
                       @ApiParam("状态") @RequestParam(required = false) String status,
                       @RequestParam(defaultValue = "1") long current,
                       @RequestParam(defaultValue = "10") long size) {
        IPage<Application> page = applicationService.page(name, type, status, current, size);
        return Result.ok().put("data", page);
    }

    @ApiOperation("提交申请")
    @PostMapping
    public Result submit(@Valid @RequestBody Application application) {
        try {
            log.info("提交资质申请入参：{}", application);
            application.setStatus(ApplicationStatus.PENDING_REVIEW);
            Long id = applicationService.submit(application);
            return Result.ok("提交成功").put("data", id);
        } catch (Exception e) {
            log.error("提交资质申请失败，body={}，错误：{}", application, e.getMessage(), e);
            return Result.error("提交失败：" + e.getMessage());
        }
    }

    @ApiOperation("审核申请")
    @PostMapping("/{id}/review")
    public Result review(@ApiParam("申请ID") @PathVariable Long id,
                         @ApiParam("决策") @RequestParam ApplicationStatus decision,
                         @ApiParam("意见") @RequestParam(required = false) String comment) {
        boolean ok = applicationService.review(id, decision, 0L, comment);
        return ok ? Result.ok("审核成功") : Result.error("审核失败");
    }
}

