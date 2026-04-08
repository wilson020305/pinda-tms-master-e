
import { test } from '@playwright/test';
import { expect } from '@playwright/test';

test('TMS功能测试_2025-08-19', async ({ page, context }) => {
  
    // Navigate to URL
    await page.goto('http://localhost:8191/tms-api/api-doc/health');
});