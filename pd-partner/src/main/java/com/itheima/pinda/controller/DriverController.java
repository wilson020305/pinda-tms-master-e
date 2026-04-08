package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.dto.DriverCreateDTO;
import com.itheima.pinda.dto.DriverQueryDTO;
import com.itheima.pinda.dto.DriverUpdateDTO;
import com.itheima.pinda.entity.Driver;
import com.itheima.pinda.service.DriverService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@Api(tags = "司机管理")
@RestController("partnerDriverController")
@RequestMapping("/driver")
@Validated
public class DriverController {

    @Autowired
    private DriverService driverService;

    @ApiOperation("分页查询司机")
    @GetMapping("/page")
    public Result page(@Valid DriverQueryDTO queryDTO) {
        IPage<Driver> page = driverService.pageQuery(queryDTO);
        return Result.ok().put("data", page);
    }

    @ApiOperation("创建司机")
    @PostMapping
    public Result create(@Valid @RequestBody DriverCreateDTO dto) {
        Long id = driverService.create(dto);
        return Result.ok("创建成功").put("data", id);
    }

    @ApiOperation("更新司机")
    @PutMapping("/{id}")
    public Result update(@ApiParam("司机ID") @PathVariable Long id,
                         @Valid @RequestBody DriverUpdateDTO dto) {
        dto.setId(id);
        Boolean ok = driverService.update(dto);
        return ok ? Result.ok("更新成功").put("data", true) : Result.error("更新失败");
    }

    @ApiOperation("获取司机详情")
    @GetMapping("/{id}")
    public Result detail(@ApiParam("司机ID") @PathVariable Long id) {
        Driver d = driverService.getById(id);
        return Result.ok().put("data", d);
    }
}

