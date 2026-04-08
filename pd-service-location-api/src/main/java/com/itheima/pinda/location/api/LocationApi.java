package com.itheima.pinda.location.api;

import com.itheima.pinda.location.entity.Location;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 地点管理API接口 - 简化版本
 */
@FeignClient(name = "pd-location", path = "/location")
public interface LocationApi {

    /**
     * 根据ID查询地点信息
     * @param id 地点ID
     * @return 地点信息
     */
    @GetMapping("/{id}")
    Location selectById(@PathVariable("id") Long id);

    /**
     * 查询所有地点信息
     * @return 地点列表
     */
    @GetMapping("/list")
    List<Location> selectAll();
}
