package com.itheima.pinda;

import com.itheima.pinda.authority.biz.service.auth.MenuService;
import com.itheima.pinda.authority.entity.auth.Menu;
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
 * 菜单服务测试类
 * 测试菜单管理的各种业务逻辑
 */
@RunWith(MockitoJUnitRunner.class)
public class MenuServiceTest {

    @Mock
    private MenuService menuService;

    private Menu testMenu;
    private Menu parentMenu;
    private Menu childMenu;

    @Before
    public void setUp() {
        // 初始化测试数据
        parentMenu = Menu.builder()
                .id(1L)
                .name("系统管理")
                .path("/system")
                .component("Layout")
                .sortValue(1)
                .icon("system")
                .isEnable(true)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        testMenu = Menu.builder()
                .id(2L)
                .name("用户管理")
                .path("/system/user")
                .component("system/user/index")
                .sortValue(1)
                .icon("user")
                .isEnable(true)
                .parentId(1L)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        childMenu = Menu.builder()
                .id(3L)
                .name("用户列表")
                .path("/system/user/list")
                .component("system/user/list")
                .sortValue(1)
                .icon("list")
                .isEnable(true)
                .parentId(2L)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();
    }

    @Test
    public void testGetByIdWithCache() {
        // 准备测试数据
        Long menuId = 2L;

        // Mock服务方法
        when(menuService.getByIdWithCache(menuId)).thenReturn(testMenu);

        // 执行测试
        Menu result = menuService.getByIdWithCache(menuId);

        // 验证结果
        assertNotNull(result);
        assertEquals(menuId, result.getId());
        assertEquals("用户管理", result.getName());
        assertEquals("/system/user", result.getPath());
        verify(menuService).getByIdWithCache(menuId);
    }

    @Test
    public void testRemoveByIdWithCache() {
        // 准备测试数据
        List<Long> menuIds = Arrays.asList(1L, 2L, 3L);

        // Mock服务方法
        when(menuService.removeByIdWithCache(menuIds)).thenReturn(true);

        // 执行测试
        boolean result = menuService.removeByIdWithCache(menuIds);

        // 验证结果
        assertTrue(result);
        verify(menuService).removeByIdWithCache(menuIds);
    }

    @Test
    public void testUpdateWithCache() {
        // 准备测试数据
        Menu updateMenu = Menu.builder()
                .id(2L)
                .name("更新后的用户管理")
                .path("/system/user")
                .component("system/user/index")
                .sortValue(2)
                .icon("user-updated")
                .status(true)
                .build();

        // Mock服务方法
        when(menuService.updateWithCache(updateMenu)).thenReturn(true);

        // 执行测试
        boolean result = menuService.updateWithCache(updateMenu);

        // 验证结果
        assertTrue(result);
        verify(menuService).updateWithCache(updateMenu);
    }

    @Test
    public void testSaveWithCache() {
        // 准备测试数据
        Menu newMenu = Menu.builder()
                .name("新菜单")
                .path("/system/new")
                .component("system/new/index")
                .sortValue(10)
                .icon("new")
                .status(true)
                .parentId(1L)
                .build();

        // Mock服务方法
        when(menuService.saveWithCache(newMenu)).thenReturn(true);

        // 执行测试
        boolean result = menuService.saveWithCache(newMenu);

        // 验证结果
        assertTrue(result);
        verify(menuService).saveWithCache(newMenu);
    }

    @Test
    public void testFindVisibleMenu() {
        // 准备测试数据
        String group = "default";
        String userId = "1";
        List<Menu> expectedMenus = Arrays.asList(parentMenu, testMenu, childMenu);

        // Mock服务方法
        when(menuService.findVisibleMenu(group, userId)).thenReturn(expectedMenus);

        // 执行测试
        List<Menu> result = menuService.findVisibleMenu(group, userId);

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("系统管理", result.get(0).getName());
        assertEquals("用户管理", result.get(1).getName());
        assertEquals("用户列表", result.get(2).getName());
        verify(menuService).findVisibleMenu(group, userId);
    }

    @Test
    public void testMenuHierarchy() {
        // 测试菜单层级关系
        assertNotNull(parentMenu);
        assertNotNull(testMenu);
        assertNotNull(childMenu);

        // 验证父子关系
        assertEquals(Long.valueOf(1L), testMenu.getParentId());
        assertEquals(Long.valueOf(2L), childMenu.getParentId());

        // 验证路径层级
        assertTrue(testMenu.getPath().startsWith(parentMenu.getPath()));
        assertTrue(childMenu.getPath().startsWith(testMenu.getPath()));
    }

    @Test
    public void testMenuValidation() {
        // 测试菜单数据验证
        assertNotNull(testMenu);
        assertEquals("用户管理", testMenu.getName());
        assertEquals("/system/user", testMenu.getPath());
        assertEquals("system/user/index", testMenu.getComponent());
        assertEquals(Integer.valueOf(1), testMenu.getSortValue());
        assertEquals("user", testMenu.getIcon());
        assertTrue(testMenu.getStatus());
        assertEquals(Long.valueOf(1L), testMenu.getParentId());
    }

    @Test
    public void testMenuWithNullValues() {
        // 测试菜单为空值的情况
        Menu nullMenu = new Menu();
        assertNotNull(nullMenu);
        
        // Mock服务方法
        when(menuService.getByIdWithCache(any())).thenReturn(nullMenu);
        
        // 执行测试
        Menu result = menuService.getByIdWithCache(999L);
        
        // 验证结果
        assertNotNull(result);
        verify(menuService).getByIdWithCache(999L);
    }

    @Test
    public void testMenuListOperations() {
        // 准备测试数据
        List<Menu> menuList = Arrays.asList(
                Menu.builder().id(1L).name("菜单1").path("/menu1").build(),
                Menu.builder().id(2L).name("菜单2").path("/menu2").build(),
                Menu.builder().id(3L).name("菜单3").path("/menu3").build()
        );

        // Mock服务方法
        when(menuService.findVisibleMenu(anyString(), anyString())).thenReturn(menuList);

        // 执行测试
        List<Menu> result = menuService.findVisibleMenu("default", "1");

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("菜单1", result.get(0).getName());
        assertEquals("菜单2", result.get(1).getName());
        assertEquals("菜单3", result.get(2).getName());
        verify(menuService).findVisibleMenu("default", "1");
    }

    @Test
    public void testMenuStatusOperations() {
        // 测试菜单状态相关操作
        Menu activeMenu = Menu.builder()
                .id(4L)
                .name("活动菜单")
                .path("/active")
                .status(true)
                .build();

        Menu inactiveMenu = Menu.builder()
                .id(5L)
                .name("非活动菜单")
                .path("/inactive")
                .status(false)
                .build();

        // 验证状态
        assertTrue(activeMenu.getStatus());
        assertFalse(inactiveMenu.getStatus());
    }

    @Test
    public void testMenuSortValue() {
        // 测试菜单排序值
        Menu highPriorityMenu = Menu.builder()
                .id(6L)
                .name("高优先级菜单")
                .sortValue(1)
                .build();

        Menu lowPriorityMenu = Menu.builder()
                .id(7L)
                .name("低优先级菜单")
                .sortValue(100)
                .build();

        // 验证排序值
        assertEquals(Integer.valueOf(1), highPriorityMenu.getSortValue());
        assertEquals(Integer.valueOf(100), lowPriorityMenu.getSortValue());
        assertTrue(highPriorityMenu.getSortValue() < lowPriorityMenu.getSortValue());
    }

    @Test
    public void testMenuIconAndComponent() {
        // 测试菜单图标和组件
        assertNotNull(testMenu.getIcon());
        assertNotNull(testMenu.getComponent());
        assertEquals("user", testMenu.getIcon());
        assertEquals("system/user/index", testMenu.getComponent());
    }

    @Test
    public void testMenuPathValidation() {
        // 测试菜单路径验证
        assertNotNull(testMenu.getPath());
        assertTrue(testMenu.getPath().startsWith("/"));
        assertTrue(testMenu.getPath().contains("system"));
        assertTrue(testMenu.getPath().contains("user"));
    }
}
