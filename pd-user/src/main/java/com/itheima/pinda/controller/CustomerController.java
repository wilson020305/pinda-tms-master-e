package com.itheima.pinda.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.common.utils.PageResponse;
import com.itheima.pinda.common.utils.Result;
import com.itheima.pinda.authority.api.RoleApi;
import com.itheima.pinda.base.R;
import com.itheima.pinda.entity.User;
import com.itheima.pinda.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 客户管理控制器
 * 基于用户表实现客户管理功能
 */
@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleApi roleApi;

    /**
     * 分页查询客户
     */
    @GetMapping("/page")
    public Result findCustomerPage(@RequestParam(defaultValue = "1") Integer page,
                                   @RequestParam(defaultValue = "10") Integer size,
                                   @RequestParam(required = false) String keyword,
                                   @RequestParam(required = false) String status,
                                   @RequestParam(required = false) Long roleId) {
        try {
            Page<User> userPage = new Page<>(page, size);
            QueryWrapper<User> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("is_deleted", 0);
            
            // 简单模糊查询
            if (keyword != null && !keyword.trim().isEmpty()) {
                queryWrapper.and(wrapper -> wrapper
                    .like("username", keyword)
                    .or()
                    .like("real_name", keyword)
                    .or()
                    .like("phone", keyword));
            }

            // 状态查询
            if (status != null && !status.trim().isEmpty() && !"all".equals(status)) {
                 if ("active".equals(status)) {
                     queryWrapper.eq("status", 1);
                 } else if ("inactive".equals(status)) {
                     queryWrapper.eq("status", 0);
                 }
            }

            // Role ID 关联查询
            if (roleId != null) {
                queryWrapper.eq("is_deleted", 0);
            }
            
            Page<User> resultPage = userService.page(userPage, queryWrapper);
            
            List<Map<String, Object>> customerData = resultPage.getRecords().stream()
                .map(this::convertToCustomerFormat)
                .collect(Collectors.toList());

            PageResponse<Map<String, Object>> pageResponse = PageResponse.<Map<String, Object>>builder()
                .items(customerData)
                .counts(resultPage.getTotal())
                .page(page)
                .pagesize(size)
                .pages(resultPage.getPages())
                .build();

            return Result.ok().put("data", pageResponse);
            
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 新增客户
     */
    @PostMapping
    public Result saveCustomer(@RequestBody Map<String, Object> customerData) {
        try {
            User user = new User();
            user.setUsername("customer_" + System.currentTimeMillis());
            user.setRealName((String) customerData.get("customerName"));
            user.setPhone((String) customerData.get("phone"));
            user.setEmail((String) customerData.get("email"));
            String rawPassword = (String) customerData.get("password");
            if (rawPassword == null || rawPassword.trim().isEmpty()) {
                rawPassword = "Tms" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);
            }
            user.setPassword(rawPassword);
            user.setStatus(1); // 默认激活状态
            
            boolean success = userService.createUser(user);
            
            if (success) {
                Map<String, Object> data = convertToCustomerFormat(user);
                if (customerData.get("password") == null || String.valueOf(customerData.get("password")).trim().isEmpty()) {
                    data.put("tempPassword", rawPassword);
                }
                return Result.ok().put("data", data).put("msg", "客户创建成功");
            } else {
                return Result.error("客户创建失败");
            }
            
        } catch (Exception e) {
            return Result.error("客户创建失败: " + e.getMessage());
        }
    }
    
    /**
     * 更新客户
     */
    @PutMapping("/{id}")
    public Result updateCustomer(@PathVariable Long id, @RequestBody Map<String, Object> customerData) {
        try {
            User user = userService.findById(id);
            if (user == null) {
                return Result.error("客户不存在");
            }
            
            String customerName = (String) customerData.getOrDefault("customerName", customerData.get("customer_name"));
            String phone = (String) customerData.getOrDefault("phone", customerData.get("contact_phone"));
            String email = (String) customerData.getOrDefault("email", customerData.get("contact_email"));
            if (customerName != null) {
                user.setRealName(customerName);
            }
            if (phone != null) {
                user.setPhone(phone);
            }
            if (email != null) {
                user.setEmail(email);
            }
            
            boolean success = userService.updateUser(user);
            
            if (success) {
                return Result.ok().put("data", convertToCustomerFormat(user)).put("msg", "客户更新成功");
            } else {
                return Result.error("客户更新失败");
            }
            
        } catch (Exception e) {
            return Result.error("客户更新失败: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/review-status")
    public Result updateReviewStatus(@PathVariable Long id, @RequestBody Map<String, Object> payload) {
        try {
            User user = userService.findById(id);
            if (user == null) {
                return Result.error("客户不存在");
            }
            String reviewStatus = String.valueOf(payload.get("reviewStatus"));
            if (!"pending".equals(reviewStatus) && !"approved".equals(reviewStatus) && !"rejected".equals(reviewStatus)) {
                return Result.error("审核状态不合法");
            }
            if ("pending".equals(reviewStatus)) {
                user.setStatus(2);
            } else if ("approved".equals(reviewStatus)) {
                user.setStatus(1);
            } else {
                user.setStatus(0);
            }
            boolean success = userService.updateUser(user);
            if (success) {
                return Result.ok().put("data", convertToCustomerFormat(user)).put("msg", "审核状态更新成功");
            }
            return Result.error("审核状态更新失败");
        } catch (Exception e) {
            return Result.error("审核状态更新失败: " + e.getMessage());
        }
    }
    
    /**
     * 删除客户
     */
    @DeleteMapping("/{id}")
    public Result deleteCustomer(@PathVariable Long id) {
        try {
            boolean success = userService.deleteUser(id);
            if (success) {
                return Result.ok("客户删除成功");
            } else {
                return Result.error("客户删除失败");
            }
        } catch (Exception e) {
            return Result.error("客户删除失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据id查询客户
     */
    @GetMapping("/{id}")
    public Result findCustomerById(@PathVariable Long id) {
        try {
            User user = userService.findById(id);
            
            if (user != null) {
                return Result.ok().put("data", convertToCustomerFormat(user));
            } else {
                return Result.error("客户不存在");
            }
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }
    
    /**
     * 转换用户数据为客户格式
     */
    private Map<String, Object> convertToCustomerFormat(User user) {
        Map<String, Object> customer = new HashMap<>();
        customer.put("id", user.getId());
        customer.put("customerName", user.getRealName() != null ? user.getRealName() : user.getUsername());
        customer.put("companyName", "");
        customer.put("contactPerson", user.getRealName() != null ? user.getRealName() : user.getUsername());
        customer.put("phone", user.getPhone());
        customer.put("email", user.getEmail());
        customer.put("address", "");
        customer.put("customerType", "enterprise"); // 默认企业客户
        customer.put("status", user.getStatus() != null && user.getStatus() == 1 ? "active" : "inactive");
        if (user.getStatus() != null && user.getStatus() == 2) {
            customer.put("reviewStatus", "pending");
        } else if (user.getStatus() != null && user.getStatus() == 1) {
            customer.put("reviewStatus", "approved");
        } else {
            customer.put("reviewStatus", "rejected");
        }
        customer.put("createTime", user.getCreateTime() != null ? 
            user.getCreateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : "");
        customer.put("updateTime", user.getUpdateTime() != null ? 
            user.getUpdateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) : "");
        customer.put("orderCount", 0);
        customer.put("totalAmount", "0.00");
        
        return customer;
    }
}
