package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.entity.Agreement;
import com.itheima.pinda.enums.AgreementStatus;
import com.itheima.pinda.service.AgreementService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@Api(tags = "合作协议管理")
@RestController
@RequestMapping("/partner/{partnerId}/agreements")
@Validated
public class AgreementController {

    @Autowired
    private AgreementService agreementService;

    @ApiOperation("分页查询合作协议")
    @GetMapping("/page")
    public Result page(@ApiParam("合作伙伴ID") @PathVariable Long partnerId,
                       @ApiParam("类型") @RequestParam(required = false) String type,
                       @ApiParam("状态") @RequestParam(required = false) String status,
                       @RequestParam(defaultValue = "1") long current,
                       @RequestParam(defaultValue = "10") long size) {
        IPage<Agreement> page = agreementService.pageByPartner(partnerId, type, status, current, size);
        return Result.ok().put("data", page);
    }

    @ApiOperation("创建合作协议")
    @PostMapping
    public Result create(@ApiParam("合作伙伴ID") @PathVariable Long partnerId,
                         @Valid @RequestBody Agreement agreement) {
        try {
            log.info("创建合作协议入参，partnerId={}，body={}", partnerId, agreement);
            agreement.setPartnerId(partnerId);
            Long id = agreementService.create(agreement);
            return Result.ok("创建成功").put("data", id);
        } catch (Exception e) {
            log.error("创建合作协议失败，partnerId={}，body={}，错误：{}", partnerId, agreement, e.getMessage(), e);
            return Result.error("创建失败：" + e.getMessage());
        }
    }

    @ApiOperation("更新合作协议")
    @PutMapping("/{id}")
    public Result update(@ApiParam("合作伙伴ID") @PathVariable Long partnerId,
                         @ApiParam("协议ID") @PathVariable Long id,
                         @Valid @RequestBody Agreement agreement) {
        agreement.setId(id).setPartnerId(partnerId);
        boolean ok = agreementService.update(agreement);
        return ok ? Result.ok("更新成功") : Result.error("更新失败");
    }

    @ApiOperation("删除合作协议")
    @DeleteMapping("/{id}")
    public Result delete(@ApiParam("协议ID") @PathVariable Long id) {
        boolean ok = agreementService.remove(id);
        return ok ? Result.ok("删除成功") : Result.error("删除失败");
    }

    @ApiOperation("变更协议状态")
    @PutMapping("/{id}/status")
    public Result changeStatus(@ApiParam("协议ID") @PathVariable Long id,
                               @ApiParam("状态") @RequestParam AgreementStatus status) {
        boolean ok = agreementService.changeStatus(id, status);
        return ok ? Result.ok("状态更新成功") : Result.error("状态更新失败");
    }
}

