package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.dto.PartnerCreateDTO;
import com.itheima.pinda.dto.PartnerQueryDTO;
import com.itheima.pinda.dto.PartnerUpdateDTO;
import com.itheima.pinda.enums.PartnerStatus;
import com.itheima.pinda.service.PartnerService;
import com.itheima.pinda.vo.PartnerDetailVO;
import com.itheima.pinda.vo.PartnerStatisticsVO;
import com.itheima.pinda.vo.PartnerVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * 合作伙伴管理控制器
 *
 * @author itheima
 * @since 2025-01-14
 */
@Slf4j
@Api(tags = "合作伙伴管理")
@RestController
@RequestMapping("/partner")
@Validated
public class PartnerController {

    @Autowired
    private PartnerService partnerService;

    /**
     * 分页查询合作伙伴列表
     */
    @ApiOperation("分页查询合作伙伴列表")
    @GetMapping("/page")
    public Result getPartnerPage(@Valid PartnerQueryDTO queryDTO) {
        try {
            log.info("分页查询合作伙伴列表，参数：{}", queryDTO);
            IPage<PartnerVO> result = partnerService.getPartnerPage(queryDTO);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("分页查询合作伙伴列表失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取合作伙伴详情
     */
    @ApiOperation("获取合作伙伴详情")
    @GetMapping("/{partnerId}")
    public Result getPartnerDetail(
            @ApiParam("合作伙伴ID") @PathVariable Long partnerId) {
        try {
            log.info("获取合作伙伴详情，ID：{}", partnerId);
            PartnerDetailVO result = partnerService.getPartnerDetail(partnerId);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取合作伙伴详情失败，ID：{}", partnerId, e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 创建合作伙伴
     */
    @ApiOperation("创建合作伙伴")
    @PostMapping
    public Result createPartner(@Valid @RequestBody PartnerCreateDTO createDTO) {
        try {
            log.info("创建合作伙伴，参数：{}", createDTO);
            Long partnerId = partnerService.createPartner(createDTO);
            return Result.ok("创建成功").put("data", partnerId);
        } catch (Exception e) {
            log.error("创建合作伙伴失败", e);
            return Result.error("创建失败：" + e.getMessage());
        }
    }

    /**
     * 更新合作伙伴信息
     */
    @ApiOperation("更新合作伙伴信息")
    @PutMapping("/{partnerId}")
    public Result updatePartner(
            @ApiParam("合作伙伴ID") @PathVariable Long partnerId,
            @Valid @RequestBody PartnerUpdateDTO updateDTO) {
        try {
            log.info("更新合作伙伴信息，ID：{}，参数：{}", partnerId, updateDTO);
            Boolean result = partnerService.updatePartner(partnerId, updateDTO);
            return Result.ok("更新成功").put("data", result);
        } catch (Exception e) {
            log.error("更新合作伙伴信息失败，ID：{}", partnerId, e);
            return Result.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除合作伙伴
     */
    @ApiOperation("删除合作伙伴")
    @DeleteMapping("/{partnerId}")
    public Result deletePartner(
            @ApiParam("合作伙伴ID") @PathVariable Long partnerId) {
        try {
            log.info("删除合作伙伴，ID：{}", partnerId);
            Boolean result = partnerService.deletePartner(partnerId);
            return Result.ok("删除成功").put("data", result);
        } catch (Exception e) {
            log.error("删除合作伙伴失败，ID：{}", partnerId, e);
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    /**
     * 更新合作伙伴状态
     */
    @ApiOperation("更新合作伙伴状态")
    @PutMapping("/{partnerId}/status")
    public Result updatePartnerStatus(
            @ApiParam("合作伙伴ID") @PathVariable Long partnerId,
            @ApiParam("新状态") @RequestParam PartnerStatus status,
            @ApiParam("变更原因") @RequestParam(required = false) String reason) {
        try {
            log.info("更新合作伙伴状态，ID：{}，状态：{}，原因：{}", partnerId, status, reason);
            Boolean result = partnerService.updatePartnerStatus(partnerId, status, reason);
            return Result.ok("状态更新成功").put("data", result);
        } catch (Exception e) {
            log.error("更新合作伙伴状态失败，ID：{}", partnerId, e);
            return Result.error("状态更新失败：" + e.getMessage());
        }
    }

    /**
     * 获取合作伙伴统计信息
     */
    @ApiOperation("获取合作伙伴统计信息")
    @GetMapping("/statistics")
    public Result getPartnerStatistics() {
        try {
            log.info("获取合作伙伴统计信息");
            PartnerStatisticsVO result = partnerService.getPartnerStatistics();
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("获取合作伙伴统计信息失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 根据类型获取合作伙伴列表
     */
    @ApiOperation("根据类型获取合作伙伴列表")
    @GetMapping("/type/{partnerType}")
    public Result getPartnersByType(
            @ApiParam("合作伙伴类型") @PathVariable String partnerType,
            @ApiParam("状态") @RequestParam(required = false) String status) {
        try {
            log.info("根据类型获取合作伙伴列表，类型：{}，状态：{}", partnerType, status);
            List<PartnerVO> result = partnerService.getPartnersByType(partnerType, status);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("根据类型获取合作伙伴列表失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 获取合作伙伴类型字典（仅返回当前4类）
     */
    @ApiOperation("获取合作伙伴类型")
    @GetMapping("/types")
    public Result getPartnerTypes() {
        return Result.ok().put("data", java.util.Arrays.asList(
                new java.util.LinkedHashMap<String, Object>() {{ put("code", "CUSTOMER"); put("name", "客户"); }},
                new java.util.LinkedHashMap<String, Object>() {{ put("code", "DRIVER"); put("name", "司机"); }},
                new java.util.LinkedHashMap<String, Object>() {{ put("code", "OPERATOR"); put("name", "运营商"); }},
                new java.util.LinkedHashMap<String, Object>() {{ put("code", "SUPPLIER"); put("name", "供应商"); }}
        ));
    }


    /**
     * 搜索合作伙伴
     */
    @ApiOperation("搜索合作伙伴")
    @GetMapping("/search")
    public Result searchPartners(
            @ApiParam("关键词") @RequestParam String keyword,
            @ApiParam("限制数量") @RequestParam(defaultValue = "10") Integer limit) {
        try {
            log.info("搜索合作伙伴，关键词：{}，限制：{}", keyword, limit);
            List<PartnerVO> result = partnerService.searchPartners(keyword, limit);
            return Result.ok().put("data", result);
        } catch (Exception e) {
            log.error("搜索合作伙伴失败", e);
            return Result.error("搜索失败：" + e.getMessage());
        }
    }

    /**
     * 健康检查
     */
    @ApiOperation("健康检查")
    @GetMapping("/health")
    public Result healthCheck() {
        return Result.ok("合作伙伴管理服务运行正常");
    }
}
