// tests/login.test.js
const { test, expect } = require('@playwright/test');

test('login page should load successfully', async ({ page }) => {
  // 导航到登录页面
  await page.goto('/');

  // 检查页面标题
  await expect(page).toHaveTitle(/品达TMS管理系统/);

  // 检查是否存在用户名和密码输入框
  await expect(page.locator('input[type="text"]')).toBeVisible();
  await expect(page.locator('input[type="password"]')).toBeVisible();

  // 检查是否存在登录按钮
  await expect(page.locator('button:has-text("登录")')).toBeVisible();
});

test('should display error message with invalid credentials', async ({ page }) => {
  // 导航到登录页面
  await page.goto('/');

  // 输入无效的用户名和密码
  await page.fill('input[type="text"]', 'invaliduser');
  await page.fill('input[type="password"]', 'invalidpass');

  // 点击登录按钮
  await page.click('button:has-text("登录")');

  // 检查是否显示错误消息
  await expect(page.locator('.el-message__content')).toBeVisible();
});