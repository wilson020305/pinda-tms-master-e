package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.common.Result;
import com.itheima.pinda.entity.Workflow;
import com.itheima.pinda.service.IWorkflowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;
import java.util.Map;

/**
 * 工作流管理控制器
 * 提供工作流的完整管理功能
 * 
 * @author TMS开发团队
 * @since 2025-08-20
 */
@Slf4j
@Validated
@RestController
@RequestMapping("/workflows")
@Api(tags = "工作流管理")
@CrossOrigin
public class WorkflowController {

    @Autowired
    private IWorkflowService workflowService;

    /**
     * 创建工作流
     */
    @ApiOperation("创建工作流")
    @PostMapping
    public Result<Workflow> createWorkflow(@Valid @RequestBody Workflow workflow) {
        try {
            log.info("创建工作流请求: {}", workflow);
            boolean success = workflowService.createWorkflow(workflow);
            if (success) {
                return Result.success("工作流创建成功", workflow);
            } else {
                return Result.error("工作流创建失败");
            }
        } catch (Exception e) {
            log.error("创建工作流失败", e);
            return Result.error("创建失败：" + e.getMessage());
        }
    }

    /**
     * 根据ID查询工作流详情
     */
    @ApiOperation("根据ID查询工作流详情")
    @GetMapping("/{workflowId}")
    public Result<Workflow> getWorkflowDetail(@ApiParam("工作流ID") @PathVariable @NotBlank String workflowId) {
        try {
            Workflow workflow = workflowService.getWorkflowDetail(workflowId);
            if (workflow == null) {
                return Result.error("工作流不存在");
            }
            return Result.success("查询成功", workflow);
        } catch (Exception e) {
            log.error("查询工作流详情失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询工作流列表
     */
    @ApiOperation("分页查询工作流列表")
    @GetMapping("/page")
    public Result<IPage<Workflow>> getWorkflowsPage(@ApiParam("页码") @RequestParam(defaultValue = "1") Integer current,
                                                   @ApiParam("页大小") @RequestParam(defaultValue = "10") Integer size,
                                                   @ApiParam("工作流名称") @RequestParam(required = false) String name,
                                                   @ApiParam("工作流状态") @RequestParam(required = false) String status) {
        try {
            Page<Workflow> page = new Page<>(current, size);
            IPage<Workflow> result = workflowService.getWorkflowsPage(page, name, status);
            return Result.success("查询成功", result);
        } catch (Exception e) {
            log.error("分页查询工作流失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 启动工作流
     */
    @ApiOperation("启动工作流")
    @PostMapping("/{workflowId}/start")
    public Result<String> startWorkflow(@ApiParam("工作流ID") @PathVariable @NotBlank String workflowId,
                                       @ApiParam("启动参数") @RequestBody(required = false) Map<String, Object> variables) {
        try {
            log.info("启动工作流: workflowId={}, variables={}", workflowId, variables);
            String instanceId = workflowService.startWorkflow(workflowId, variables);
            if (instanceId != null) {
                return Result.success("工作流启动成功", instanceId);
            } else {
                return Result.error("工作流启动失败");
            }
        } catch (Exception e) {
            log.error("启动工作流失败", e);
            return Result.error("启动失败：" + e.getMessage());
        }
    }

    /**
     * 停止工作流
     */
    @ApiOperation("停止工作流")
    @PostMapping("/{instanceId}/stop")
    public Result<Boolean> stopWorkflow(@ApiParam("工作流实例ID") @PathVariable @NotBlank String instanceId,
                                       @ApiParam("停止原因") @RequestParam String reason) {
        try {
            log.info("停止工作流: instanceId={}, reason={}", instanceId, reason);
            boolean success = workflowService.stopWorkflow(instanceId, reason);
            if (success) {
                return Result.success("工作流停止成功", true);
            } else {
                return Result.error("工作流停止失败");
            }
        } catch (Exception e) {
            log.error("停止工作流失败", e);
            return Result.error("停止失败：" + e.getMessage());
        }
    }

    /**
     * 暂停工作流
     */
    @ApiOperation("暂停工作流")
    @PostMapping("/{instanceId}/pause")
    public Result<Boolean> pauseWorkflow(@ApiParam("工作流实例ID") @PathVariable @NotBlank String instanceId) {
        try {
            log.info("暂停工作流: instanceId={}", instanceId);
            boolean success = workflowService.pauseWorkflow(instanceId);
            if (success) {
                return Result.success("工作流暂停成功", true);
            } else {
                return Result.error("工作流暂停失败");
            }
        } catch (Exception e) {
            log.error("暂停工作流失败", e);
            return Result.error("暂停失败：" + e.getMessage());
        }
    }

    /**
     * 恢复工作流
     */
    @ApiOperation("恢复工作流")
    @PostMapping("/{instanceId}/resume")
    public Result<Boolean> resumeWorkflow(@ApiParam("工作流实例ID") @PathVariable @NotBlank String instanceId) {
        try {
            log.info("恢复工作流: instanceId={}", instanceId);
            boolean success = workflowService.resumeWorkflow(instanceId);
            if (success) {
                return Result.success("工作流恢复成功", true);
            } else {
                return Result.error("工作流恢复失败");
            }
        } catch (Exception e) {
            log.error("恢复工作流失败", e);
            return Result.error("恢复失败：" + e.getMessage());
        }
    }

    /**
     * 更新工作流
     */
    @ApiOperation("更新工作流")
    @PutMapping("/{workflowId}")
    public Result<Workflow> updateWorkflow(@ApiParam("工作流ID") @PathVariable @NotBlank String workflowId,
                                          @Valid @RequestBody Workflow workflow) {
        try {
            log.info("更新工作流: ID={}, 数据={}", workflowId, workflow);
            workflow.setId(workflowId);
            boolean success = workflowService.updateById(workflow);
            if (success) {
                return Result.success("工作流更新成功", workflow);
            } else {
                return Result.error("工作流更新失败");
            }
        } catch (Exception e) {
            log.error("更新工作流失败", e);
            return Result.error("更新失败：" + e.getMessage());
        }
    }

    /**
     * 删除工作流
     */
    @ApiOperation("删除工作流")
    @DeleteMapping("/{workflowId}")
    public Result<Boolean> deleteWorkflow(@ApiParam("工作流ID") @PathVariable @NotBlank String workflowId) {
        try {
            log.info("删除工作流: ID={}", workflowId);
            boolean success = workflowService.deleteWorkflow(workflowId);
            if (success) {
                return Result.success("工作流删除成功", true);
            } else {
                return Result.error("工作流删除失败");
            }
        } catch (Exception e) {
            log.error("删除工作流失败", e);
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    /**
     * 更新工作流状态
     */
    @ApiOperation("更新工作流状态")
    @PutMapping("/{workflowId}/status")
    public Result<Boolean> updateWorkflowStatus(@ApiParam("工作流ID") @PathVariable @NotBlank String workflowId,
                                               @ApiParam("状态") @RequestParam @NotBlank String status) {
        try {
            log.info("更新工作流状态: ID={}, 状态={}", workflowId, status);
            boolean success = workflowService.updateWorkflowStatus(workflowId, status);
            if (success) {
                return Result.success("状态更新成功", true);
            } else {
                return Result.error("状态更新失败");
            }
        } catch (Exception e) {
            log.error("更新工作流状态失败", e);
            return Result.error("状态更新失败：" + e.getMessage());
        }
    }

    /**
     * 根据类型获取工作流列表
     */
    @ApiOperation("根据类型获取工作流列表")
    @GetMapping("/type/{type}")
    public Result<List<Workflow>> getWorkflowsByType(@ApiParam("工作流类型") @PathVariable @NotBlank String type) {
        try {
            List<Workflow> workflows = workflowService.getWorkflowsByType(type);
            return Result.success("查询成功", workflows);
        } catch (Exception e) {
            log.error("根据类型查询工作流失败", e);
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    /**
     * 复制工作流
     */
    @ApiOperation("复制工作流")
    @PostMapping("/{workflowId}/copy")
    public Result<String> copyWorkflow(@ApiParam("源工作流ID") @PathVariable @NotBlank String workflowId,
                                      @ApiParam("新工作流名称") @RequestParam @NotBlank String newName) {
        try {
            log.info("复制工作流: sourceId={}, newName={}", workflowId, newName);
            String newWorkflowId = workflowService.copyWorkflow(workflowId, newName);
            if (newWorkflowId != null) {
                return Result.success("工作流复制成功", newWorkflowId);
            } else {
                return Result.error("工作流复制失败");
            }
        } catch (Exception e) {
            log.error("复制工作流失败", e);
            return Result.error("复制失败：" + e.getMessage());
        }
    }

    /**
     * 验证工作流定义
     */
    @ApiOperation("验证工作流定义")
    @PostMapping("/validate")
    public Result<Map<String, Object>> validateWorkflow(@Valid @RequestBody Workflow workflow) {
        try {
            Map<String, Object> result = workflowService.validateWorkflow(workflow);
            return Result.success("验证完成", result);
        } catch (Exception e) {
            log.error("验证工作流失败", e);
            return Result.error("验证失败：" + e.getMessage());
        }
    }

    /**
     * 获取工作流统计信息
     */
    @ApiOperation("获取工作流统计信息")
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getWorkflowStatistics() {
        try {
            Map<String, Object> statistics = workflowService.getWorkflowStatistics();
            return Result.success("获取统计信息成功", statistics);
        } catch (Exception e) {
            log.error("获取工作流统计信息失败", e);
            return Result.error("获取统计信息失败：" + e.getMessage());
        }
    }

    /**
     * 获取工作流模板
     */
    @ApiOperation("获取工作流模板")
    @GetMapping("/templates")
    public Result<List<Map<String, Object>>> getWorkflowTemplates() {
        try {
            List<Map<String, Object>> templates = workflowService.getWorkflowTemplates();
            return Result.success("获取模板成功", templates);
        } catch (Exception e) {
            log.error("获取工作流模板失败", e);
            return Result.error("获取模板失败：" + e.getMessage());
        }
    }

    /**
     * 根据模板创建工作流
     */
    @ApiOperation("根据模板创建工作流")
    @PostMapping("/templates/{templateId}")
    public Result<String> createWorkflowFromTemplate(@ApiParam("模板ID") @PathVariable @NotBlank String templateId,
                                                    @ApiParam("工作流名称") @RequestParam @NotBlank String name,
                                                    @ApiParam("工作流描述") @RequestParam(required = false) String description) {
        try {
            log.info("根据模板创建工作流: templateId={}, name={}, description={}", templateId, name, description);
            String workflowId = workflowService.createWorkflowFromTemplate(templateId, name, description);
            if (workflowId != null) {
                return Result.success("工作流创建成功", workflowId);
            } else {
                return Result.error("工作流创建失败");
            }
        } catch (Exception e) {
            log.error("根据模板创建工作流失败", e);
            return Result.error("创建失败：" + e.getMessage());
        }
    }
}
