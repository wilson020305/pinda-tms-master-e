package com.itheima.pinda.signature.api;

import com.itheima.pinda.signature.entity.ElectronicSeal;
import com.itheima.pinda.signature.entity.Signature;
import com.itheima.pinda.signature.entity.SignatureRecord;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 电子签收Feign客户端接口 - 简化版本
 */
@FeignClient(name = "pd-signature", path = "/signature")
public interface SignatureApi {

    /**
     * 根据ID查询电子签收记录
     */
    @GetMapping("/{id}")
    Signature getById(@PathVariable("id") Long id);

    /**
     * 查询所有电子签收记录
     */
    @GetMapping("/list")
    List<Signature> list();

}
