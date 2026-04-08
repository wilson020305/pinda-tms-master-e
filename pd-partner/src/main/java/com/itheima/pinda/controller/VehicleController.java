package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.dto.VehicleCreateDTO;
import com.itheima.pinda.dto.VehicleQueryDTO;
import com.itheima.pinda.dto.VehicleUpdateDTO;
import com.itheima.pinda.entity.Vehicle;
import com.itheima.pinda.service.VehicleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@Api(tags = "车辆管理")
@RestController
@RequestMapping("/vehicle")
@Validated
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @ApiOperation("分页查询车辆")
    @GetMapping("/page")
    public Result page(@Valid VehicleQueryDTO queryDTO) {
        IPage<Vehicle> page = vehicleService.pageQuery(queryDTO);
        return Result.ok().put("data", page);
    }

    @ApiOperation("创建车辆")
    @PostMapping
    public Result create(@Valid @RequestBody VehicleCreateDTO dto) {
        Long id = vehicleService.create(dto);
        return Result.ok("创建成功").put("data", id);
    }

    @ApiOperation("更新车辆")
    @PutMapping("/{id}")
    public Result update(@ApiParam("车辆ID") @PathVariable Long id,
                         @Valid @RequestBody VehicleUpdateDTO dto) {
        dto.setId(id);
        Boolean ok = vehicleService.update(dto);
        return ok ? Result.ok("更新成功").put("data", true) : Result.error("更新失败");
    }

    @ApiOperation("获取车辆详情")
    @GetMapping("/{id}")
    public Result detail(@ApiParam("车辆ID") @PathVariable Long id) {
        Vehicle v = vehicleService.getById(id);
        return Result.ok().put("data", v);
    }
}

