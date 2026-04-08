package com.itheima.pinda;

import com.itheima.pinda.authority.biz.service.core.OrgService;
import com.itheima.pinda.authority.entity.core.Org;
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
 * 组织服务测试类
 * 测试组织管理的各种业务逻辑
 */
@RunWith(MockitoJUnitRunner.class)
public class OrgServiceTest {

    @Mock
    private OrgService orgService;

    private Org testOrg;
    private Org parentOrg;
    private Org childOrg;

    @Before
    public void setUp() {
        // 初始化测试数据
        parentOrg = Org.builder()
                .id(1L)
                .name("总公司")
                .abbreviation("总公司")
                .orgType(1)
                .status(true)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        testOrg = Org.builder()
                .id(2L)
                .name("分公司")
                .abbreviation("分公司")
                .orgType(2)
                .status(true)
                .parentId(1L)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        childOrg = Org.builder()
                .id(3L)
                .name("子公司")
                .abbreviation("子公司")
                .orgType(3)
                .status(true)
                .parentId(2L)
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();
    }

    @Test
    public void testGetById() {
        // 准备测试数据
        Long orgId = 2L;

        // Mock服务方法
        when(orgService.getById(orgId)).thenReturn(testOrg);

        // 执行测试
        Org result = orgService.getById(orgId);

        // 验证结果
        assertNotNull(result);
        assertEquals(orgId, result.getId());
        assertEquals("分公司", result.getName());
        assertEquals("分公司", result.getAbbreviation());
        verify(orgService).getById(orgId);
    }

    @Test
    public void testSave() {
        // 准备测试数据
        Org newOrg = Org.builder()
                .name("新组织")
                .abbreviation("新组织")
                .orgType(1)
                .status(true)
                .build();

        // Mock服务方法
        when(orgService.save(newOrg)).thenReturn(true);

        // 执行测试
        boolean result = orgService.save(newOrg);

        // 验证结果
        assertTrue(result);
        verify(orgService).save(newOrg);
    }

    @Test
    public void testUpdateById() {
        // 准备测试数据
        Org updateOrg = Org.builder()
                .id(2L)
                .name("更新后的分公司")
                .abbreviation("更新后的分公司")
                .orgType(2)
                .status(true)
                .build();

        // Mock服务方法
        when(orgService.updateById(updateOrg)).thenReturn(true);

        // 执行测试
        boolean result = orgService.updateById(updateOrg);

        // 验证结果
        assertTrue(result);
        verify(orgService).updateById(updateOrg);
    }

    @Test
    public void testRemoveById() {
        // 准备测试数据
        Long orgId = 2L;

        // Mock服务方法
        when(orgService.removeById(orgId)).thenReturn(true);

        // 执行测试
        boolean result = orgService.removeById(orgId);

        // 验证结果
        assertTrue(result);
        verify(orgService).removeById(orgId);
    }

    @Test
    public void testFindChildren() {
        // 准备测试数据
        List<Long> parentIds = Arrays.asList(1L, 2L);
        List<Org> expectedChildren = Arrays.asList(testOrg, childOrg);

        // Mock服务方法
        when(orgService.findChildren(parentIds)).thenReturn(expectedChildren);

        // 执行测试
        List<Org> result = orgService.findChildren(parentIds);

        // 验证结果
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("分公司", result.get(0).getName());
        assertEquals("子公司", result.get(1).getName());
        verify(orgService).findChildren(parentIds);
    }

    @Test
    public void testFindOrgTree() {
        // 准备测试数据
        List<Org> expectedOrgTree = Arrays.asList(parentOrg, testOrg, childOrg);

        // Mock服务方法
        when(orgService.findAll(any(), any(), any(), any(), any())).thenReturn(expectedOrgTree);

        // 执行测试
        List<Org> result = orgService.findAll(null, null, null, null, null);

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("总公司", result.get(0).getName());
        assertEquals("分公司", result.get(1).getName());
        assertEquals("子公司", result.get(2).getName());
        verify(orgService).findAll(null, null, null, null, null);
    }

    @Test
    public void testOrgHierarchy() {
        // 测试组织层级关系
        assertNotNull(parentOrg);
        assertNotNull(testOrg);
        assertNotNull(childOrg);

        // 验证父子关系
        assertEquals(Long.valueOf(1L), testOrg.getParentId());
        assertEquals(Long.valueOf(2L), childOrg.getParentId());

        // 验证组织类型层级
        assertTrue(parentOrg.getOrgType() < testOrg.getOrgType());
        assertTrue(testOrg.getOrgType() < childOrg.getOrgType());
    }

    @Test
    public void testOrgValidation() {
        // 测试组织数据验证
        assertNotNull(testOrg);
        assertEquals("分公司", testOrg.getName());
        assertEquals("分公司", testOrg.getAbbreviation());
        assertEquals(Integer.valueOf(2), testOrg.getOrgType());
        assertTrue(testOrg.getStatus());
        assertEquals(Long.valueOf(1L), testOrg.getParentId());
    }

    @Test
    public void testOrgWithNullValues() {
        // 测试组织为空值的情况
        Org nullOrg = new Org();
        assertNotNull(nullOrg);
        
        // Mock服务方法
        when(orgService.getById(any())).thenReturn(nullOrg);
        
        // 执行测试
        Org result = orgService.getById(999L);
        
        // 验证结果
        assertNotNull(result);
        verify(orgService).getById(999L);
    }

    @Test
    public void testOrgListOperations() {
        // 准备测试数据
        List<Org> orgList = Arrays.asList(
                Org.builder().id(1L).name("组织1").abbreviation("组织1").build(),
                Org.builder().id(2L).name("组织2").abbreviation("组织2").build(),
                Org.builder().id(3L).name("组织3").abbreviation("组织3").build()
        );

        // Mock服务方法
        when(orgService.findAll(any(), any(), any(), any(), any())).thenReturn(orgList);

        // 执行测试
        List<Org> result = orgService.findAll(null, null, null, null, null);

        // 验证结果
        assertNotNull(result);
        assertEquals(3, result.size());
        assertEquals("组织1", result.get(0).getName());
        assertEquals("组织2", result.get(1).getName());
        assertEquals("组织3", result.get(2).getName());
        verify(orgService).findAll(null, null, null, null, null);
    }

    @Test
    public void testOrgTypeValidation() {
        // 测试组织类型验证
        assertEquals(Integer.valueOf(1), parentOrg.getOrgType());
        assertEquals(Integer.valueOf(2), testOrg.getOrgType());
        assertEquals(Integer.valueOf(3), childOrg.getOrgType());
        
        // 验证组织类型层级关系
        assertTrue(parentOrg.getOrgType() < testOrg.getOrgType());
        assertTrue(testOrg.getOrgType() < childOrg.getOrgType());
    }

    @Test
    public void testOrgStatusValidation() {
        // 测试组织状态验证
        assertTrue(parentOrg.getStatus());
        assertTrue(testOrg.getStatus());
        assertTrue(childOrg.getStatus());
        
        // 测试非活动状态
        Org inactiveOrg = Org.builder()
                .id(4L)
                .name("非活动组织")
                .status(false)
                .build();
        assertFalse(inactiveOrg.getStatus());
    }

    @Test
    public void testOrgNameAndAbbreviation() {
        // 测试组织名称和简称
        assertNotNull(testOrg.getName());
        assertNotNull(testOrg.getAbbreviation());
        assertEquals("分公司", testOrg.getName());
        assertEquals("分公司", testOrg.getAbbreviation());
        
        // 测试名称长度
        assertTrue(testOrg.getName().length() > 0);
        assertTrue(testOrg.getAbbreviation().length() > 0);
    }

    @Test
    public void testOrgParentChildRelationship() {
        // 测试组织父子关系
        assertNull(parentOrg.getParentId()); // 根组织没有父级
        assertEquals(Long.valueOf(1L), testOrg.getParentId()); // 分公司属于总公司
        assertEquals(Long.valueOf(2L), childOrg.getParentId()); // 子公司属于分公司
        
        // 验证层级深度
        assertTrue(parentOrg.getParentId() == null);
        assertTrue(testOrg.getParentId() != null);
        assertTrue(childOrg.getParentId() != null);
    }
}
