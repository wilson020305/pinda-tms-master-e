package com.itheima.pinda.controller;

import com.itheima.pinda.DTO.AppCourierQueryDTO;
import com.itheima.pinda.DTO.TaskPickupDispatchDTO;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.service.ITaskPickupDispatchService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "取派件任务管理")
@RestController
@RequestMapping("/pickup-dispatch-task")
public class TaskPickupDispatchController {

    @Autowired
    private ITaskPickupDispatchService taskPickupDispatchService;

    @ApiOperation("分页查询快递员任务")
    @PostMapping("/page/app")
    public PageResponse<TaskPickupDispatchDTO> findByPage(@RequestBody AppCourierQueryDTO dto) {
        return taskPickupDispatchService.findByPage(dto);
    }
}
