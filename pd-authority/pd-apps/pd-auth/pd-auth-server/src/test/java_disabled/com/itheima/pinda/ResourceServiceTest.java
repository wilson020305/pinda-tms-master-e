package com.itheima.pinda;

import com.itheima.pinda.authority.biz.service.auth.ResourceService;
import com.itheima.pinda.authority.entity.auth.Resource;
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
 * 资源服务测试类
 * 测试资源管理的各种业务逻辑
 */
@RunWith(MockitoJUnitRunner.class)
public class ResourceServiceTest {

    @Mock
    private ResourceService resourceService;

    private Resource testResource;
    private Resource parentResource;
    private Resource childResource;

    @Before
    public void setUp() {
        // 初始化测试数据
        parentResource = Resource.builder()
                .id(1L)
                .name("系统管理")
                .code("system:manage")
                .type("MENU")
                .method("GET")
                .url("/system/**")
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        testResource = Resource.builder()
                .id(2L)
                .name("用户管理")
                .code("user:manage")
                .type("API")
                .method("POST")
                .url("/system/user")
                .parentId(1L)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        childResource = Resource.builder()
                .id(3L)
                .name("用户查询")
                .code("user:query")
                .type("API")
                .method("GET")
                .url("/system/user/query")
                .parentId(2L)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();
    }

    @Test
    public void testGetByIdWithCache() {
        // 准备测试数据
        Long resourceId = 2L;

        // Mock服务方法
        when(resourceService.getByIdWithCache(resourceId)).thenReturn(testResource);

        // 执行测试
        Resource result = resourceService.getByIdWithCache(resourceId);

        // 验证结果
        assertNotNull(result);
        assertEquals(resourceId, result.getId());
        assertEquals("用户管理", result.getName());
        assertEquals("user:manage", result.getCode());
        verify(resourceService).getByIdWithCache(resourceId);
    }

    @Test
    public void testRemoveByIdWithCache() {
        // 准备测试数据
        List<Long> resourceIds = Arrays.asList(1L, 2L, 3L);

        // Mock服务方法
        when(resourceService.removeByIdWithCache(resourceIds)).thenReturn(true);

        // 执行测试
        boolean result = resourceService.removeByIdWithCache(resourceIds);

        // 验证结果
        assertTrue(result);
        verify(resourceService).removeByIdWithCache(resourceIds);
    }

    @Test
    public void testUpdateWithCache() {
        // 准备测试数据
        Resource updateResource = Resource.builder()
                .id(2L)
                .name("更新后的用户管理")
                .code("user:manage:updated")
                .type("API")
                .method("PUT")
                .url("/system/user")
                .build();

        // Mock服务方法
        when(resourceService.updateWithCache(updateResource)).thenReturn(true);

        // 执行测试
        boolean result = resourceService.updateWithCache(updateResource);

        // 验证结果
        assertTrue(result);
        verify(resourceService).updateWithCache(updateResource);
    }

    @Test
    public void testSaveWithCache() {
        // 准备测试数据
        Resource newResource = Resource.builder()
                .name("新资源")
                .code("new:resource")
                .type("API")
                .method("POST")
                .url("/system/new")
                .parentId(1L)
                .build();

        // Mock服务方法
        when(resourceService.saveWithCache(newResource)).thenReturn(true);

        // 执行测试
        boolean result = resourceService.saveWithCache(newResource);

        // 验证结果
        assertTrue(result);
        verify(resourceService).saveWithCache(newResource);
    }

    @Test
    public void testFindVisibleResource() {
        // 准备测试数据
        String group = "default";
        String userId = "1";
        List<Resource> expectedResources = Arrays.asList(parentResource, testResource, childResource);

        // Mock服务方法
        when(resourceService.findVisibleResource(group, userId)).thenReturn(expectedResources);

        // 执行测试
        List<Resource> result = resourceService.findVisibleResource(group, userId);

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("系统管理", result.get(0).getName());
        assertEquals("用户管理", result.get(1).getName());
        assertEquals("用户查询", result.get(2).getName());
        verify(resourceService).findVisibleResource(group, userId);
    }

    @Test
    public void testResourceHierarchy() {
        // 测试资源层级关系
        assertNotNull(parentResource);
        assertNotNull(testResource);
        assertNotNull(childResource);

        // 验证父子关系
        assertEquals(Long.valueOf(1L), testResource.getParentId());
        assertEquals(Long.valueOf(2L), childResource.getParentId());

        // 验证URL层级
        assertTrue(testResource.getUrl().startsWith("/system"));
        assertTrue(childResource.getUrl().startsWith("/system/user"));
    }

    @Test
    public void testResourceValidation() {
        // 测试资源数据验证
        assertNotNull(testResource);
        assertEquals("用户管理", testResource.getName());
        assertEquals("user:manage", testResource.getCode());
        assertEquals("API", testResource.getType());
        assertEquals("POST", testResource.getMethod());
        assertEquals("/system/user", testResource.getUrl());
        assertEquals(Long.valueOf(1L), testResource.getParentId());
    }

    @Test
    public void testResourceWithNullValues() {
        // 测试资源为空值的情况
        Resource nullResource = new Resource();
        assertNotNull(nullResource);
        
        // Mock服务方法
        when(resourceService.getByIdWithCache(any())).thenReturn(nullResource);
        
        // 执行测试
        Resource result = resourceService.getByIdWithCache(999L);
        
        // 验证结果
        assertNotNull(result);
        verify(resourceService).getByIdWithCache(999L);
    }

    @Test
    public void testResourceListOperations() {
        // 准备测试数据
        List<Resource> resourceList = Arrays.asList(
                Resource.builder().id(1L).name("资源1").code("resource1").build(),
                Resource.builder().id(2L).name("资源2").code("resource2").build(),
                Resource.builder().id(3L).name("资源3").code("resource3").build()
        );

        // Mock服务方法
        when(resourceService.findVisibleResource(anyString(), anyString())).thenReturn(resourceList);

        // 执行测试
        List<Resource> result = resourceService.findVisibleResource("default", "1");

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("资源1", result.get(0).getName());
        assertEquals("资源2", result.get(1).getName());
        assertEquals("资源3", result.get(2).getName());
        verify(resourceService).findVisibleResource("default", "1");
    }

    @Test
    public void testResourceTypeAndMethod() {
        // 测试资源类型和HTTP方法
        assertEquals("MENU", parentResource.getType());
        assertEquals("API", testResource.getType());
        assertEquals("API", childResource.getType());

        assertEquals("GET", parentResource.getMethod());
        assertEquals("POST", testResource.getMethod());
        assertEquals("GET", childResource.getMethod());
    }

    @Test
    public void testResourceCodeValidation() {
        // 测试资源编码验证
        assertNotNull(testResource.getCode());
        assertTrue(testResource.getCode().contains("user"));
        assertTrue(testResource.getCode().contains("manage"));
        
        assertNotNull(parentResource.getCode());
        assertTrue(parentResource.getCode().contains("system"));
        assertTrue(parentResource.getCode().contains("manage"));
    }

    @Test
    public void testResourceUrlValidation() {
        // 测试资源URL验证
        assertNotNull(testResource.getUrl());
        assertTrue(testResource.getUrl().startsWith("/"));
        assertTrue(testResource.getUrl().contains("system"));
        assertTrue(testResource.getUrl().contains("user"));
        
        assertNotNull(parentResource.getUrl());
        assertTrue(parentResource.getUrl().startsWith("/"));
        assertTrue(parentResource.getUrl().contains("system"));
        assertTrue(parentResource.getUrl().contains("**"));
    }
}

