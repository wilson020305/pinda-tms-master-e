package com.itheima.pinda.controller;

import com.itheima.pinda.signature.entity.Signature;
import com.itheima.pinda.signature.service.ISignatureService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 电子签收Controller - 简化版本
 */
@Slf4j
@RestController
@RequestMapping("/signature")
@Api(tags = "电子签收管理")
public class SignatureController {

    @Autowired
    private ISignatureService signatureService;

    @ApiOperation("健康检查")
    @GetMapping("/health")
    public String health() {
        return "电子签收服务运行正常";
    }

    @ApiOperation("根据ID查询签收记录")
    @GetMapping("/{id}")
    public Signature getById(@PathVariable Long id) {
        return signatureService.getById(id);
    }
}
