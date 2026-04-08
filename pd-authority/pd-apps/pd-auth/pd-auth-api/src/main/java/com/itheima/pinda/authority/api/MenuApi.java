package com.itheima.pinda.authority.api;

import com.itheima.pinda.authority.dto.auth.VueRouter;
import com.itheima.pinda.base.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "${pinda.feign.authority-server:pd-auth-server}", path = "/menu")
public interface MenuApi {
    /**
     * 查询用户可用的所有菜单路由树
     */
    @GetMapping("/router")
    R<List<VueRouter>> myRouter(@RequestParam(value = "group", required = false) String group, @RequestParam(value = "userId", required = false) Long userId);
}
