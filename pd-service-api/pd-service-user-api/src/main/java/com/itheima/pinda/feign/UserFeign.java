package com.itheima.pinda.feign;

import com.itheima.pinda.DTO.UserDTO;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.entity.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import java.util.Map;

/**
 * 用户服务 Feign 接口
 */
@FeignClient(name = "pd-user", path = "/user", contextId = "user")
@ApiIgnore
public interface UserFeign {

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    Result<User> get(@PathVariable("id") Long id);

    /**
     * 分页查询用户
     */
    @GetMapping("/page")
    Result<PageResponse<User>> page(@RequestParam Map<String, Object> params);

    /**
     * 新增用户
     */
    @PostMapping
    Result<User> save(@RequestBody UserDTO userDTO);

    /**
     * 修改用户
     */
    @PutMapping("/{id}")
    Result<User> update(@PathVariable("id") Long id, @RequestBody UserDTO userDTO);

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    Result<Boolean> delete(@PathVariable("id") Long id);

    /**
     * 用户登录
     */
    @PostMapping("/login")
    Result<Map<String, Object>> login(@RequestBody UserDTO userDTO);
    
    /**
     * 重置密码
     */
    @PutMapping("/{id}/reset-password")
    Result<Boolean> resetPassword(@PathVariable("id") Long id);
}
