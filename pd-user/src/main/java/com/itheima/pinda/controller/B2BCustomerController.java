package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.entity.Customer;
import com.itheima.pinda.service.CustomerService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/b2b/customer")
@Api(tags = "B2B客户管理")
public class B2BCustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private com.itheima.pinda.service.ICustomerInfoService customerInfoService;

    @PostMapping("/bind")
    @ApiOperation("绑定客户与用户")
    public Result bindUser(@RequestBody Map<String, Long> params) {
        Long customerId = params.get("customerId");
        Long userId = params.get("userId");
        if (customerId == null || userId == null) {
            return Result.error("参数错误");
        }
        return Result.ok().put("data", customerInfoService.bindCustomerUser(customerId, userId));
    }

    @PostMapping("/page")
    @ApiOperation("分页查询客户")
    public Result page(@RequestBody Map<String, Object> params) {
        Integer page = (Integer) params.getOrDefault("page", 1);
        Integer size = (Integer) params.getOrDefault("size", 10);
        String keyword = (String) params.get("keyword");
        String status = (String) params.get("status");
        String customerType = (String) params.get("customerType");
        String customerLevel = (String) params.get("customerLevel");
        String industry = (String) params.get("industry");

        Page<Customer> pageParam = new Page<>(page, size);
        IPage<Customer> result = customerService.selectCustomerPage(pageParam, keyword, customerType, customerLevel, status, industry);

        return Result.ok().put("data", PageResponse.<Customer>builder()
                .items(result.getRecords())
                .counts(result.getTotal())
                .page(page)
                .pagesize(size)
                .pages(result.getPages())
                .build());
    }

    @GetMapping("/{id}")
    @ApiOperation("获取客户详情")
    public Result get(@PathVariable Long id) {
        return Result.ok().put("data", customerService.getById(id));
    }

    @PostMapping
    @ApiOperation("新增客户")
    public Result save(@RequestBody Customer customer) {
        return Result.ok().put("data", customerService.createCustomer(customer));
    }

    @PutMapping
    @ApiOperation("修改客户")
    public Result update(@RequestBody Customer customer) {
        return Result.ok().put("data", customerService.updateCustomer(customer));
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除客户")
    public Result delete(@PathVariable Long id) {
        return Result.ok().put("data", customerService.deleteCustomer(id));
    }
}
