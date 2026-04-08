package com.itheima.pinda.authority.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.authority.dto.auth.ResourceQueryDTO;
import com.itheima.pinda.authority.dto.auth.ResourceSaveDTO;
import com.itheima.pinda.authority.dto.auth.ResourceUpdateDTO;
import com.itheima.pinda.authority.entity.auth.Resource;
import com.itheima.pinda.base.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "${pinda.feign.authority-server:pd-auth-server}", path = "/resource")
public interface ResourceApi {
    @GetMapping("/page")
    R<IPage<Resource>> page(@SpringQueryMap Resource resource, @RequestParam(value = "current", defaultValue = "1") Long current, @RequestParam(value = "size", defaultValue = "10") Long size);

    @GetMapping("/{id}")
    R<Resource> get(@PathVariable("id") Long id);

    @PostMapping
    R<Resource> save(@RequestBody ResourceSaveDTO data);

    @PutMapping
    R<Resource> update(@RequestBody ResourceUpdateDTO data);

    @DeleteMapping
    R<Boolean> delete(@RequestParam("ids[]") List<Long> ids);

    @GetMapping
    R<List<Resource>> visible(@SpringQueryMap ResourceQueryDTO resource);
}
