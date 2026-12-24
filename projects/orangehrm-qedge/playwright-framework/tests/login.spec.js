const { test, expect } = require('@playwright/test');

test.describe('OrangeHRM login page', () => {
  test('login controls are visible', async ({ page }) => {
    await page.goto('');
    await expect(page.locator('#txtUsername')).toBeVisible();
    await expect(page.locator('#txtPassword')).toBeVisible();
    await expect(page.locator('#btnLogin')).toBeVisible();
  });

  test('empty credentials do not authenticate', async ({ page }) => {
    await page.goto('');
    await page.locator('#btnLogin').click();
    await expect(page).toHaveURL(/auth\/login/);
  });

  test('invalid credentials do not authenticate', async ({ page }) => {
    await page.goto('');
    await page.locator('#txtUsername').fill('invalid_training_user');
    await page.locator('#txtPassword').fill('invalid_training_password');
    await page.locator('#btnLogin').click();
    await expect(page).toHaveURL(/auth\/login/);
  });
});
