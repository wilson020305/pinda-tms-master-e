package com.itheima.pinda;

import org.junit.Before;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.test.context.ActiveProfiles;

/**
 * 测试基类
 * 提供通用的测试配置和工具方法
 */
@RunWith(MockitoJUnitRunner.class)
@ActiveProfiles("test")
public abstract class BaseTest {

    @Before
    public void setUp() {
        // 子类可以重写此方法进行特定的初始化
        initTestData();
    }

    /**
     * 初始化测试数据
     * 子类可以重写此方法
     */
    protected void initTestData() {
        // 默认实现为空
    }

    /**
     * 创建测试用户ID
     */
    protected Long createTestUserId() {
        return 1L;
    }

    /**
     * 创建测试组织ID
     */
    protected Long createTestOrgId() {
        return 1L;
    }

    /**
     * 创建测试角色ID
     */
    protected Long createTestRoleId() {
        return 1L;
    }

    /**
     * 创建测试菜单ID
     */
    protected Long createTestMenuId() {
        return 1L;
    }

    /**
     * 创建测试资源ID
     */
    protected Long createTestResourceId() {
        return 1L;
    }

    /**
     * 验证对象不为空
     */
    protected void assertNotNull(Object obj) {
        org.junit.Assert.assertNotNull("对象不应为空", obj);
    }

    /**
     * 验证对象为空
     */
    protected void assertNull(Object obj) {
        org.junit.Assert.assertNull("对象应为空", obj);
    }

    /**
     * 验证布尔值为真
     */
    protected void assertTrue(boolean condition) {
        org.junit.Assert.assertTrue("条件应为真", condition);
    }

    /**
     * 验证布尔值为假
     */
    protected void assertFalse(boolean condition) {
        org.junit.Assert.assertFalse("条件应为假", condition);
    }

    /**
     * 验证两个对象相等
     */
    protected void assertEquals(Object expected, Object actual) {
        org.junit.Assert.assertEquals("对象应相等", expected, actual);
    }

    /**
     * 验证两个长整型相等
     */
    protected void assertEquals(long expected, long actual) {
        org.junit.Assert.assertEquals("长整型应相等", expected, actual);
    }

    /**
     * 验证两个整数相等
     */
    protected void assertEquals(int expected, int actual) {
        org.junit.Assert.assertEquals("整数应相等", expected, actual);
    }

    /**
     * 验证两个字符串相等
     */
    protected void assertEquals(String expected, String actual) {
        org.junit.Assert.assertEquals("字符串应相等", expected, actual);
    }

    /**
     * 验证两个双精度浮点数相等
     */
    protected void assertEquals(double expected, double actual, double delta) {
        org.junit.Assert.assertEquals("双精度浮点数应相等", expected, actual, delta);
    }

    /**
     * 验证两个对象不相等
     */
    protected void assertNotEquals(Object expected, Object actual) {
        org.junit.Assert.assertNotEquals("对象应不相等", expected, actual);
    }

    /**
     * 验证数组相等
     */
    protected void assertArrayEquals(Object[] expected, Object[] actual) {
        org.junit.Assert.assertArrayEquals("数组应相等", expected, actual);
    }

    /**
     * 验证条件为真，如果为假则抛出异常
     */
    protected void assertTrue(String message, boolean condition) {
        org.junit.Assert.assertTrue(message, condition);
    }

    /**
     * 验证条件为假，如果为真则抛出异常
     */
    protected void assertFalse(String message, boolean condition) {
        org.junit.Assert.assertFalse(message, condition);
    }

    /**
     * 验证两个对象相等，如果不相等则抛出异常
     */
    protected void assertEquals(String message, Object expected, Object actual) {
        org.junit.Assert.assertEquals(message, expected, actual);
    }

    /**
     * 验证两个长整型相等，如果不相等则抛出异常
     */
    protected void assertEquals(String message, long expected, long actual) {
        org.junit.Assert.assertEquals(message, expected, actual);
    }

    /**
     * 验证两个整数相等，如果不相等则抛出异常
     */
    protected void assertEquals(String message, int expected, int actual) {
        org.junit.Assert.assertEquals(message, expected, actual);
    }

    /**
     * 验证两个字符串相等，如果不相等则抛出异常
     */
    protected void assertEquals(String message, String expected, String actual) {
        org.junit.Assert.assertEquals(message, expected, actual);
    }

    /**
     * 验证两个双精度浮点数相等，如果不相等则抛出异常
     */
    protected void assertEquals(String message, double expected, double actual, double delta) {
        org.junit.Assert.assertEquals(message, expected, actual, delta);
    }

    /**
     * 验证两个对象不相等，如果相等则抛出异常
     */
    protected void assertNotEquals(String message, Object expected, Object actual) {
        org.junit.Assert.assertNotEquals(message, expected, actual);
    }

    /**
     * 验证数组相等，如果不相等则抛出异常
     */
    protected void assertArrayEquals(String message, Object[] expected, Object[] actual) {
        org.junit.Assert.assertArrayEquals(message, expected, actual);
    }
}

