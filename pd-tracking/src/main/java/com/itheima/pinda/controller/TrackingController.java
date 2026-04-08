package com.itheima.pinda.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

/**
 * 在途跟踪控制器 - 简化版本
 *
 * @author itheima
 * @since 2024-01-01
 */
@Api(tags = "在途跟踪管理")
@RestController
@RequestMapping("/tracking")
public class TrackingController {

    @ApiOperation("健康检查")
    @GetMapping("/health")
    public String health() {
        return "在途跟踪服务运行正常";
    }
}
