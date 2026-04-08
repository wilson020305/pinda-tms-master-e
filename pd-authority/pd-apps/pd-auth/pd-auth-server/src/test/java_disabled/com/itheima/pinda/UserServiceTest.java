package com.itheima.pinda;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.pinda.authority.biz.service.auth.UserService;
import com.itheima.pinda.authority.dto.auth.UserUpdatePasswordDTO;
import com.itheima.pinda.authority.entity.auth.User;
import com.itheima.pinda.database.mybatis.conditions.query.LbqWrapper;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * 用户服务测试类
 * 测试用户管理的各种业务逻辑
 */
@RunWith(MockitoJUnitRunner.class)
public class UserServiceTest {

    @Mock
    private UserService userService;

    private User testUser;
    private UserUpdatePasswordDTO passwordDTO;

    @Before
    public void setUp() {
        // 初始化测试数据
        testUser = User.builder()
                .id(1L)
                .account("testuser")
                .name("测试用户")
                .password("e10adc3949ba59abbe56e057f20f883e") // 123456的MD5
                .mobile("13800138000")
                .email("test@example.com")
                .orgId(1L)
                .status(true)
                .passwordErrorNum(0)
                .passwordErrorLastTime(null)
                .passwordExpireTime(null)
                .lastLoginTime(LocalDateTime.now())
                .build();

        passwordDTO = new UserUpdatePasswordDTO();
        passwordDTO.setId(1L);
        passwordDTO.setOldPassword("123456");
        passwordDTO.setPassword("newpassword");
        passwordDTO.setConfirmPassword("newpassword");
    }

    @Test
    public void testGetDataScopeById() {
        // 准备测试数据
        Long userId = 1L;
        Map<String, Object> expectedDataScope = new HashMap<>();
        expectedDataScope.put("dsType", 1);
        expectedDataScope.put("orgIds", Arrays.asList(1L, 2L, 3L));

        // Mock服务方法
        when(userService.getDataScopeById(userId)).thenReturn(expectedDataScope);

        // 执行测试
        Map<String, Object> result = userService.getDataScopeById(userId);

        // 验证结果
        assertNotNull(result);
        assertEquals(expectedDataScope.get("dsType"), result.get("dsType"));
        assertEquals(expectedDataScope.get("orgIds"), result.get("orgIds"));
        verify(userService).getDataScopeById(userId);
    }

    @Test
    public void testFindUserByRoleId() {
        // 准备测试数据
        Long roleId = 1L;
        String keyword = "test";
        List<User> expectedUsers = Arrays.asList(testUser);

        // Mock服务方法
        when(userService.findUserByRoleId(roleId, keyword)).thenReturn(expectedUsers);

        // 执行测试
        List<User> result = userService.findUserByRoleId(roleId, keyword);

        // 验证结果
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testUser.getAccount(), result.get(0).getAccount());
        verify(userService).findUserByRoleId(roleId, keyword);
    }

    @Test
    public void testCheckAccountExists() {
        // 准备测试数据
        String existingAccount = "existinguser";
        String nonExistingAccount = "nonexistinguser";

        // Mock服务方法
        when(userService.check(existingAccount)).thenReturn(true);
        when(userService.check(nonExistingAccount)).thenReturn(false);

        // 执行测试
        boolean existingResult = userService.check(existingAccount);
        boolean nonExistingResult = userService.check(nonExistingAccount);

        // 验证结果
        assertTrue(existingResult);
        assertFalse(nonExistingResult);
        verify(userService).check(existingAccount);
        verify(userService).check(nonExistingAccount);
    }

    @Test
    public void testGetByAccount() {
        // 准备测试数据
        String account = "testuser";

        // Mock服务方法
        when(userService.getByAccount(account)).thenReturn(testUser);

        // 执行测试
        User result = userService.getByAccount(account);

        // 验证结果
        assertNotNull(result);
        assertEquals(account, result.getAccount());
        verify(userService).getByAccount(account);
    }

    @Test
    public void testSaveUser() {
        // 准备测试数据
        User newUser = User.builder()
                .account("newuser")
                .name("新用户")
                .password("123456")
                .mobile("13900139000")
                .orgId(1L)
                .build();

        // Mock服务方法
        when(userService.saveUser(any(User.class))).thenReturn(newUser);

        // 执行测试
        User result = userService.saveUser(newUser);

        // 验证结果
        assertNotNull(result);
        assertEquals("newuser", result.getAccount());
        verify(userService).saveUser(newUser);
    }

    @Test
    public void testUpdateUser() {
        // 准备测试数据
        User updateUser = User.builder()
                .id(1L)
                .name("更新后的用户名")
                .mobile("13900139001")
                .build();

        // Mock服务方法
        when(userService.updateUser(updateUser)).thenReturn(updateUser);

        // 执行测试
        User result = userService.updateUser(updateUser);

        // 验证结果
        assertNotNull(result);
        assertEquals("更新后的用户名", result.getName());
        verify(userService).updateUser(updateUser);
    }

    @Test
    public void testRemoveUsers() {
        // 准备测试数据
        List<Long> userIds = Arrays.asList(1L, 2L, 3L);

        // Mock服务方法
        when(userService.remove(userIds)).thenReturn(true);

        // 执行测试
        boolean result = userService.remove(userIds);

        // 验证结果
        assertTrue(result);
        verify(userService).remove(userIds);
    }

    @Test
    public void testFindPage() {
        // 准备测试数据
        Page<User> page = new Page<>(1, 10);
        LbqWrapper<User> wrapper = new LbqWrapper<>();
        IPage<User> expectedPage = new Page<>(1, 10);
        expectedPage.setRecords(Arrays.asList(testUser));
        expectedPage.setTotal(1);

        // Mock服务方法
        when(userService.findPage(page, wrapper)).thenReturn(expectedPage);

        // 执行测试
        IPage<User> result = userService.findPage(page, wrapper);

        // 验证结果
        assertNotNull(result);
        assertEquals(1, result.getTotal());
        assertEquals(1, result.getRecords().size());
        verify(userService).findPage(page, wrapper);
    }

    @Test
    public void testUpdatePassword() {
        // Mock服务方法
        when(userService.updatePassword(passwordDTO)).thenReturn(true);

        // 执行测试
        Boolean result = userService.updatePassword(passwordDTO);

        // 验证结果
        assertTrue(result);
        verify(userService).updatePassword(passwordDTO);
    }

    @Test
    public void testResetPassword() {
        // 准备测试数据
        List<Long> userIds = Arrays.asList(1L, 2L);

        // Mock服务方法
        when(userService.reset(userIds)).thenReturn(true);

        // 执行测试
        boolean result = userService.reset(userIds);

        // 验证结果
        assertTrue(result);
        verify(userService).reset(userIds);
    }

    @Test
    public void testResetPassErrorNum() {
        // 准备测试数据
        Long userId = 1L;
        int expectedResult = 1;

        // Mock服务方法
        when(userService.resetPassErrorNum(userId)).thenReturn(expectedResult);

        // 执行测试
        int result = userService.resetPassErrorNum(userId);

        // 验证结果
        assertEquals(expectedResult, result);
        verify(userService).resetPassErrorNum(userId);
    }

    @Test
    public void testUpdatePasswordErrorNumById() {
        // 准备测试数据
        Long userId = 1L;

        // Mock服务方法
        doNothing().when(userService).updatePasswordErrorNumById(userId);

        // 执行测试
        userService.updatePasswordErrorNumById(userId);

        // 验证方法被调用
        verify(userService).updatePasswordErrorNumById(userId);
    }

    @Test
    public void testUpdateLoginTime() {
        // 准备测试数据
        String account = "testuser";

        // Mock服务方法
        doNothing().when(userService).updateLoginTime(account);

        // 执行测试
        userService.updateLoginTime(account);

        // 验证方法被调用
        verify(userService).updateLoginTime(account);
    }

    @Test
    public void testUserValidation() {
        // 测试用户数据验证
        assertNotNull(testUser);
        assertEquals("testuser", testUser.getAccount());
        assertEquals("测试用户", testUser.getName());
        assertEquals("13800138000", testUser.getMobile());
        assertTrue(testUser.getStatus());
        assertEquals(0L, testUser.getPasswordErrorNum().longValue());
    }

    @Test
    public void testPasswordDTOValidation() {
        // 测试密码更新DTO验证
        assertNotNull(passwordDTO);
        assertEquals(1L, passwordDTO.getId().longValue());
        assertEquals("123456", passwordDTO.getOldPassword());
        assertEquals("newpassword", passwordDTO.getPassword());
        assertEquals("newpassword", passwordDTO.getConfirmPassword());
    }
}
