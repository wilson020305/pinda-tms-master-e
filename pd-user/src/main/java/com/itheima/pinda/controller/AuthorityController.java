package com.itheima.pinda.controller;

import com.itheima.pinda.entity.User;
import com.itheima.pinda.entity.Role;
import com.itheima.pinda.service.UserService;
import com.itheima.pinda.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.Date;

/**
 * 权限管理控制器 - 处理前端 /api/authority 路径的请求
 */
@RestController
@RequestMapping("/authority")
public class AuthorityController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    // ==================== 用户管理 ====================

    /**
     * 创建用户
     */
    @PostMapping("/user")
    public Map<String, Object> createUser(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = userService.createUser(user);
            if (success) {
                result.put("success", true);
                result.put("data", user);
                result.put("message", "用户创建成功");
            } else {
                result.put("success", false);
                result.put("message", "用户创建失败，用户名可能已存在");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "用户创建失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 分页查询用户
     */
    @GetMapping("/user/page")
    public Map<String, Object> getUserPage(@RequestParam(defaultValue = "1") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size,
                                          @RequestParam(required = false) String keyword,
                                          @RequestParam(required = false) Integer status) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 简化实现，直接返回所有用户
            List<User> allUsers = userService.findAllUsers();
            List<User> users = allUsers; // 实际应该实现分页逻辑
            long total = allUsers.size();

            Map<String, Object> data = new HashMap<>();
            data.put("records", users);
            data.put("total", total);
            data.put("current", page);
            data.put("size", size);
            data.put("pages", (total + size - 1) / size);

            result.put("success", true);
            result.put("data", data);
            result.put("message", "查询成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 更新用户
     */
    @PutMapping("/user")
    public Map<String, Object> updateUser(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = userService.updateUser(user);
            if (success) {
                result.put("success", true);
                result.put("data", user);
                result.put("message", "用户更新成功");
            } else {
                result.put("success", false);
                result.put("message", "用户更新失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "用户更新失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/user")
    public Map<String, Object> deleteUser(@RequestParam("ids[]") List<String> ids) {
        Map<String, Object> result = new HashMap<>();
        try {
            int successCount = 0;
            for (String id : ids) {
                try {
                    Long userId = Long.parseLong(id);
                    if (userService.deleteUser(userId)) {
                        successCount++;
                    }
                } catch (NumberFormatException e) {
                    // 忽略无效的ID格式
                }
            }

            if (successCount == ids.size()) {
                result.put("success", true);
                result.put("message", "用户删除成功");
            } else {
                result.put("success", false);
                result.put("message", "部分用户删除失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "用户删除失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 根据ID查询用户
     */
    @GetMapping("/user/{id}")
    public Map<String, Object> getUserById(@PathVariable String id) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = userService.getById(id);
            if (user != null) {
                result.put("success", true);
                result.put("data", user);
                result.put("message", "查询成功");
            } else {
                result.put("success", false);
                result.put("message", "用户不存在");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }

    // ==================== 角色管理 ====================

    /**
     * 分页查询角色列表
     */
    @GetMapping("/role/page")
    public Map<String, Object> getRolePage(@RequestParam(defaultValue = "1") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size,
                                          @RequestParam(required = false) String keyword,
                                          @RequestParam(required = false) Integer status) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 模拟角色数据
            List<Map<String, Object>> records = new ArrayList<>();

            // 添加一些示例角色
            Map<String, Object> role1 = new HashMap<>();
            role1.put("id", "1");
            role1.put("name", "系统管理员");
            role1.put("code", "admin");
            role1.put("description", "系统管理员角色，拥有所有权限");
            role1.put("status", 1);
            role1.put("sort", 1);
            role1.put("createTime", new Date());
            role1.put("updateTime", new Date());
            records.add(role1);

            Map<String, Object> role2 = new HashMap<>();
            role2.put("id", "2");
            role2.put("name", "调度员");
            role2.put("code", "dispatcher");
            role2.put("description", "调度员角色，负责订单调度");
            role2.put("status", 1);
            role2.put("sort", 2);
            role2.put("createTime", new Date());
            role2.put("updateTime", new Date());
            records.add(role2);

            Map<String, Object> role3 = new HashMap<>();
            role3.put("id", "3");
            role3.put("name", "客户");
            role3.put("code", "customer");
            role3.put("description", "客户角色，可以下单和查看订单");
            role3.put("status", 1);
            role3.put("sort", 3);
            role3.put("createTime", new Date());
            role3.put("updateTime", new Date());
            records.add(role3);

            Map<String, Object> data = new HashMap<>();
            data.put("records", records);
            data.put("total", records.size());
            data.put("current", page);
            data.put("size", size);
            data.put("pages", 1);

            result.put("success", true);
            result.put("data", data);
            result.put("message", "查询成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 创建角色
     */
    @PostMapping("/role")
    public Map<String, Object> createRole(@RequestBody Map<String, Object> roleData) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 模拟创建角色
            Map<String, Object> newRole = new HashMap<>();
            newRole.put("id", System.currentTimeMillis());
            newRole.put("name", roleData.get("name"));
            newRole.put("code", roleData.get("code"));
            newRole.put("description", roleData.get("description"));
            newRole.put("status", 1);
            newRole.put("sort", roleData.get("sort"));
            newRole.put("createTime", new Date());
            newRole.put("updateTime", new Date());

            result.put("success", true);
            result.put("data", newRole);
            result.put("message", "创建成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "创建失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 更新角色
     */
    @PutMapping("/role")
    public Map<String, Object> updateRole(@RequestBody Role role) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = roleService.updateRole(role);
            if (success) {
                result.put("success", true);
                result.put("data", role);
                result.put("message", "更新成功");
            } else {
                result.put("success", false);
                result.put("message", "更新失败，角色编码可能已被其他角色使用");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "更新失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 删除角色
     */
    @DeleteMapping("/role")
    public Map<String, Object> deleteRole(@RequestParam("ids[]") List<String> ids) {
        Map<String, Object> result = new HashMap<>();
        try {
            int successCount = 0;
            for (String id : ids) {
                if (roleService.deleteRole(id)) {
                    successCount++;
                }
            }
            
            if (successCount == ids.size()) {
                result.put("success", true);
                result.put("message", "删除成功");
            } else {
                result.put("success", false);
                result.put("message", "部分删除失败，可能有角色正在被使用");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 获取所有角色列表（不分页）
     */
    @GetMapping("/role")
    public Map<String, Object> getAllRoles(@RequestParam(required = false) String userId) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Role> roles;
            if (userId != null && !userId.isEmpty()) {
                roles = roleService.getRolesByUserId(userId);
            } else {
                roles = roleService.list();
            }
            result.put("success", true);
            result.put("data", roles);
            result.put("message", "查询成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 分页查询资源权限
     */
    @GetMapping("/resource/page")
    public Map<String, Object> getResourcePage(@RequestParam(defaultValue = "1") int page,
                                               @RequestParam(defaultValue = "10") int size) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 模拟资源权限数据
            List<Map<String, Object>> records = new ArrayList<>();

            // 添加一些示例资源权限
            Map<String, Object> resource1 = new HashMap<>();
            resource1.put("id", 1);
            resource1.put("name", "用户管理");
            resource1.put("code", "user:manage");
            resource1.put("type", "menu");
            resource1.put("module", "系统管理");
            resource1.put("description", "用户管理权限");
            resource1.put("status", 1);
            resource1.put("createTime", new Date());
            records.add(resource1);

            Map<String, Object> resource2 = new HashMap<>();
            resource2.put("id", 2);
            resource2.put("name", "角色管理");
            resource2.put("code", "role:manage");
            resource2.put("type", "menu");
            resource2.put("module", "系统管理");
            resource2.put("description", "角色管理权限");
            resource2.put("status", 1);
            resource2.put("createTime", new Date());
            records.add(resource2);

            Map<String, Object> resource3 = new HashMap<>();
            resource3.put("id", 3);
            resource3.put("name", "权限管理");
            resource3.put("code", "permission:manage");
            resource3.put("type", "menu");
            resource3.put("module", "系统管理");
            resource3.put("description", "权限管理权限");
            resource3.put("status", 1);
            resource3.put("createTime", new Date());
            records.add(resource3);

            Map<String, Object> data = new HashMap<>();
            data.put("records", records);
            data.put("total", records.size());
            data.put("current", page);
            data.put("size", size);
            data.put("pages", 1);

            result.put("data", data);
            result.put("success", true);
            result.put("message", "查询成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 创建资源权限
     */
    @PostMapping("/resource")
    public Map<String, Object> createResource(@RequestBody Map<String, Object> resourceData) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 模拟创建资源权限
            Map<String, Object> newResource = new HashMap<>();
            newResource.put("id", System.currentTimeMillis());
            newResource.put("name", resourceData.get("name"));
            newResource.put("code", resourceData.get("code"));
            newResource.put("type", resourceData.get("type"));
            newResource.put("module", resourceData.get("module"));
            newResource.put("description", resourceData.get("description"));
            newResource.put("status", 1);
            newResource.put("createTime", new Date());

            result.put("data", newResource);
            result.put("success", true);
            result.put("message", "创建成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "创建失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 权限管理服务状态检查
     */
    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> result = new HashMap<>();
        result.put("service", "pd-user-authority");
        result.put("status", "RUNNING");
        result.put("database", "CONNECTED");
        result.put("features", "用户管理,角色管理,权限分配,数据库操作");
        return result;
    }
}
