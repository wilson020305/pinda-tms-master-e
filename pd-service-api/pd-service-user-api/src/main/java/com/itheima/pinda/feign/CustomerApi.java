package com.itheima.pinda.feign;

import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.entity.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(name = "pd-user", path = "/b2b/customer")
public interface CustomerApi {

    @PostMapping("/page")
    Result<PageResponse<Customer>> page(@RequestBody Map<String, Object> params);

    @GetMapping("/{id}")
    Result<Customer> get(@PathVariable("id") Long id);

    @PostMapping
    Result<Customer> save(@RequestBody Customer customer);

    @PutMapping
    Result<Customer> update(@RequestBody Customer customer);

    @DeleteMapping("/{id}")
    Result<Boolean> delete(@PathVariable("id") Long id);
}
