package com.itheima.pinda.authority.api;

import java.util.List;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.pinda.authority.api.hystrix.RoleApiFallback;
import com.itheima.pinda.authority.dto.auth.*;
import com.itheima.pinda.authority.entity.auth.Role;
import com.itheima.pinda.base.R;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.*;

/**
 * 角色API
 */
@FeignClient(name = "${pinda.feign.authority-server:pd-auth-server}", path = "/role", fallback = RoleApiFallback.class)
public interface RoleApi {
    
    /**
     * 分页查询角色
     */
    @GetMapping("/page")
    R<IPage<Role>> page(@SpringQueryMap RolePageDTO param, @RequestParam(value = "current", defaultValue = "1") Long current, @RequestParam(value = "size", defaultValue = "10") Long size);

    /**
     * 查询角色详情
     */
    @GetMapping("/{id}")
    R<RoleQueryDTO> get(@PathVariable("id") Long id);

    /**
     * 新增角色
     */
    @PostMapping
    R<RoleSaveDTO> save(@RequestBody RoleSaveDTO data);

    /**
     * 修改角色
     */
    @PutMapping
    R<RoleUpdateDTO> update(@RequestBody RoleUpdateDTO data);

    /**
     * 删除角色
     */
    @DeleteMapping
    R<Boolean> delete(@RequestParam("ids[]") List<Long> ids);

    /**
     * 检测角色编码
     */
    @GetMapping("/check/{code}")
    R<Boolean> check(@PathVariable("code") String code);

    /**
     * 给用户分配角色
     */
    @PostMapping("/user")
    R<Boolean> saveUserRole(@RequestBody UserRoleSaveDTO userRole);

    /**
     * 查询角色的用户
     */
    @GetMapping("/user/{roleId}")
    R<List<Long>> findUserIdByRoleId(@PathVariable("roleId") Long roleId);

    /**
     * 查询角色拥有的资源
     */
    @GetMapping("/authority/{roleId}")
    R<RoleAuthoritySaveDTO> findAuthorityIdByRoleId(@PathVariable("roleId") Long roleId);

    /**
     * 给角色配置权限
     */
    @PostMapping("/authority")
    R<Boolean> saveRoleAuthority(@RequestBody RoleAuthoritySaveDTO roleAuthoritySaveDTO);

    /**
     * 根据角色编码，查找用户id
     *
     * @param codes 角色编码
     * @return
     */
    @GetMapping("/codes")
    R<List<Long>> findUserIdByCode(@RequestParam(value = "codes") String[] codes);

    /**
     * 查询角色
     *
     * @return
     */
    @RequestMapping(value = "/findRoleByUserId/{id}", method = RequestMethod.GET)
    R<List<Long>> findRoleByUserId(@PathVariable("id") Long id);

    /**
     * 查询全部角色和资源
     *
     * @return
     */
    @RequestMapping(value = "/findAllRoles", method = RequestMethod.GET)
    R<List<RoleResourceDTO>> findAllRoles();

    /**
     * 根据条件查询角色列表
     *
     * @param userId 用户id
     * @return 角色列表
     */
    @GetMapping
    R<List<RoleDTO>> list(@RequestParam("userId") Long userId);
}
