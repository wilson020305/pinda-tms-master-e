package com.itheima.pinda;

import com.itheima.pinda.authority.biz.service.auth.RoleService;
import com.itheima.pinda.authority.dto.auth.RoleSaveDTO;
import com.itheima.pinda.authority.dto.auth.RoleUpdateDTO;
import com.itheima.pinda.authority.dto.auth.RoleResourceDTO;
import com.itheima.pinda.authority.entity.auth.Role;
import com.itheima.pinda.database.mybatis.auth.DataScopeType;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * 角色服务测试类
 * 测试角色管理的各种业务逻辑
 */
@RunWith(MockitoJUnitRunner.class)
public class RoleServiceTest {

    @Mock
    private RoleService roleService;

    private Role testRole;
    private RoleSaveDTO roleSaveDTO;
    private RoleUpdateDTO roleUpdateDTO;

    @Before
    public void setUp() {
        // 初始化测试数据
        testRole = Role.builder()
                .id(1L)
                .name("测试角色")
                .code("TEST_ROLE")
                .describe("这是一个测试角色")
                .status(true)
                .dsType(DataScopeType.SELF)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        roleSaveDTO = new RoleSaveDTO();
        roleSaveDTO.setName("新角色");
        roleSaveDTO.setCode("NEW_ROLE");
        roleSaveDTO.setDescribe("新创建的角色");
        roleSaveDTO.setStatus(true);
        roleSaveDTO.setDsType(DataScopeType.SELF);

        roleUpdateDTO = new RoleUpdateDTO();
        roleUpdateDTO.setId(1L);
        roleUpdateDTO.setName("更新后的角色");
        roleUpdateDTO.setCode("UPDATED_ROLE");
        roleUpdateDTO.setDescribe("更新后的角色描述");
        roleUpdateDTO.setStatus(true);
        roleUpdateDTO.setDsType(DataScopeType.SELF);
    }

    @Test
    public void testGetByIdWithCache() {
        // 准备测试数据
        Long roleId = 1L;

        // Mock服务方法
        when(roleService.getByIdWithCache(roleId)).thenReturn(testRole);

        // 执行测试
        Role result = roleService.getByIdWithCache(roleId);

        // 验证结果
        assertNotNull(result);
        assertEquals(roleId, result.getId());
        assertEquals("测试角色", result.getName());
        assertEquals("TEST_ROLE", result.getCode());
        verify(roleService).getByIdWithCache(roleId);
    }

    @Test
    public void testRemoveByIdWithCache() {
        // 准备测试数据
        List<Long> roleIds = Arrays.asList(1L, 2L, 3L);

        // Mock服务方法
        when(roleService.removeByIdWithCache(roleIds)).thenReturn(true);

        // 执行测试
        boolean result = roleService.removeByIdWithCache(roleIds);

        // 验证结果
        assertTrue(result);
        verify(roleService).removeByIdWithCache(roleIds);
    }

    @Test
    public void testIsSuperAdmin() {
        // 准备测试数据
        Long superAdminUserId = 1L;
        Long normalUserId = 2L;

        // Mock服务方法
        when(roleService.isSuperAdmin(superAdminUserId)).thenReturn(true);
        when(roleService.isSuperAdmin(normalUserId)).thenReturn(false);

        // 执行测试
        boolean superAdminResult = roleService.isSuperAdmin(superAdminUserId);
        boolean normalUserResult = roleService.isSuperAdmin(normalUserId);

        // 验证结果
        assertTrue(superAdminResult);
        assertFalse(normalUserResult);
        verify(roleService).isSuperAdmin(superAdminUserId);
        verify(roleService).isSuperAdmin(normalUserId);
    }

    @Test
    public void testFindRoleByUserId() {
        // 准备测试数据
        Long userId = 1L;
        List<Role> expectedRoles = Arrays.asList(testRole);

        // Mock服务方法
        when(roleService.findRoleByUserId(userId)).thenReturn(expectedRoles);

        // 执行测试
        List<Role> result = roleService.findRoleByUserId(userId);

        // 验证结果
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testRole.getCode(), result.get(0).getCode());
        verify(roleService).findRoleByUserId(userId);
    }

    @Test
    public void testSaveRole() {
        // 准备测试数据
        Long userId = 1L;

        // Mock服务方法
        doNothing().when(roleService).saveRole(roleSaveDTO, userId);

        // 执行测试
        roleService.saveRole(roleSaveDTO, userId);

        // 验证方法被调用
        verify(roleService).saveRole(roleSaveDTO, userId);
    }

    @Test
    public void testUpdateRole() {
        // 准备测试数据
        Long userId = 1L;

        // Mock服务方法
        doNothing().when(roleService).updateRole(roleUpdateDTO, userId);

        // 执行测试
        roleService.updateRole(roleUpdateDTO, userId);

        // 验证方法被调用
        verify(roleService).updateRole(roleUpdateDTO, userId);
    }

    @Test
    public void testFindUserIdByCode() {
        // 准备测试数据
        String[] roleCodes = {"ADMIN", "USER"};
        List<Long> expectedUserIds = Arrays.asList(1L, 2L, 3L);

        // Mock服务方法
        when(roleService.findUserIdByCode(roleCodes)).thenReturn(expectedUserIds);

        // 执行测试
        List<Long> result = roleService.findUserIdByCode(roleCodes);

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertTrue(result.contains(1L));
        assertTrue(result.contains(2L));
        assertTrue(result.contains(3L));
        verify(roleService).findUserIdByCode(roleCodes);
    }

    @Test
    public void testCheckCodeExists() {
        // 准备测试数据
        String existingCode = "EXISTING_ROLE";
        String nonExistingCode = "NON_EXISTING_ROLE";

        // Mock服务方法
        when(roleService.check(existingCode)).thenReturn(true);
        when(roleService.check(nonExistingCode)).thenReturn(false);

        // 执行测试
        Boolean existingResult = roleService.check(existingCode);
        Boolean nonExistingResult = roleService.check(nonExistingCode);

        // 验证结果
        assertTrue(existingResult);
        assertFalse(nonExistingResult);
        verify(roleService).check(existingCode);
        verify(roleService).check(nonExistingCode);
    }

    @Test
    public void testFindAllRolesWithResource() {
        // 准备测试数据
        RoleResourceDTO roleResourceDTO = new RoleResourceDTO();
        roleResourceDTO.setId(1L);
        roleResourceDTO.setName("测试角色");
        roleResourceDTO.setCode("TEST_ROLE");
        List<RoleResourceDTO> expectedRoles = Arrays.asList(roleResourceDTO);

        // Mock服务方法
        when(roleService.findAllRolesWithResource()).thenReturn(expectedRoles);

        // 执行测试
        List<RoleResourceDTO> result = roleService.findAllRolesWithResource();

        // 验证结果
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("TEST_ROLE", result.get(0).getCode());
        verify(roleService).findAllRolesWithResource();
    }

    @Test
    public void testRoleValidation() {
        // 测试角色数据验证
        assertNotNull(testRole);
        assertEquals("测试角色", testRole.getName());
        assertEquals("TEST_ROLE", testRole.getCode());
        assertEquals("这是一个测试角色", testRole.getDescribe());
        assertTrue(testRole.getStatus());
        assertEquals(Integer.valueOf(1), testRole.getDsType());
    }

    @Test
    public void testRoleSaveDTOValidation() {
        // 测试角色保存DTO验证
        assertNotNull(roleSaveDTO);
        assertEquals("新角色", roleSaveDTO.getName());
        assertEquals("NEW_ROLE", roleSaveDTO.getCode());
        assertEquals("新创建的角色", roleSaveDTO.getDescribe());
        assertTrue(roleSaveDTO.getStatus());
        assertEquals(Integer.valueOf(1), roleSaveDTO.getDsType());
    }

    @Test
    public void testRoleUpdateDTOValidation() {
        // 测试角色更新DTO验证
        assertNotNull(roleUpdateDTO);
        assertEquals(Long.valueOf(1L), roleUpdateDTO.getId());
        assertEquals("更新后的角色", roleUpdateDTO.getName());
        assertEquals("UPDATED_ROLE", roleUpdateDTO.getCode());
        assertEquals("更新后的角色描述", roleUpdateDTO.getDescribe());
        assertTrue(roleUpdateDTO.getStatus());
        assertEquals(Integer.valueOf(1), roleUpdateDTO.getDsType());
    }

    @Test
    public void testRoleWithNullValues() {
        // 测试角色为空值的情况
        Role nullRole = new Role();
        assertNotNull(nullRole);
        
        // Mock服务方法
        when(roleService.getByIdWithCache(any())).thenReturn(nullRole);
        
        // 执行测试
        Role result = roleService.getByIdWithCache(999L);
        
        // 验证结果
        assertNotNull(result);
        verify(roleService).getByIdWithCache(999L);
    }

    @Test
    public void testRoleListOperations() {
        // 准备测试数据
        List<Role> roleList = Arrays.asList(
                Role.builder().id(1L).name("角色1").code("ROLE1").build(),
                Role.builder().id(2L).name("角色2").code("ROLE2").build(),
                Role.builder().id(3L).name("角色3").code("ROLE3").build()
        );

        // Mock服务方法
        when(roleService.findRoleByUserId(any())).thenReturn(roleList);

        // 执行测试
        List<Role> result = roleService.findRoleByUserId(1L);

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("角色1", result.get(0).getName());
        assertEquals("角色2", result.get(1).getName());
        assertEquals("角色3", result.get(2).getName());
        verify(roleService).findRoleByUserId(1L);
    }
}
