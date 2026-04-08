package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.dto.AssignmentCreateDTO;
import com.itheima.pinda.dto.AssignmentQueryDTO;
import com.itheima.pinda.entity.VehicleDriverAssignment;
import com.itheima.pinda.service.AssignmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@Api(tags = "车辆-司机绑定管理")
@RestController
@RequestMapping("/assignment")
@Validated
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    @ApiOperation("绑定车辆与司机")
    @PostMapping
    public Result assign(@Valid @RequestBody AssignmentCreateDTO dto) {
        Long id = assignmentService.assign(dto);
        return Result.ok("绑定成功").put("data", id);
    }

    @ApiOperation("解绑（失效）绑定关系")
    @PostMapping("/{id}/unassign")
    public Result unassign(@ApiParam("绑定ID") @PathVariable Long id) {
        Boolean ok = assignmentService.unassign(id);
        return ok ? Result.ok("解绑成功").put("data", true) : Result.error("解绑失败");
    }

    @ApiOperation("分页查询绑定记录")
    @GetMapping("/page")
    public Result page(@Valid AssignmentQueryDTO queryDTO) {
        IPage<VehicleDriverAssignment> page = assignmentService.pageQuery(queryDTO);
        return Result.ok().put("data", page);
    }
}

