const { test, expect } = require('@playwright/test');

async function firstVisible(page, selectors, description) {
  for (const selector of selectors) {
    const candidate = page.locator(selector).first();
    if (await candidate.count() && await candidate.isVisible().catch(() => false)) {
      return candidate;
    }
  }
  throw new Error(
    `Could not find a visible ${description}. Inspect the Build 1 DOM and update the locator candidates.`
  );
}

async function loginForm(page) {
  const username = await firstVisible(page, [
    'input[autocomplete="username"]',
    'input[name="username"]',
    'input[id="txtUsername"]',
    'input[type="text"]'
  ], 'username field');

  const password = await firstVisible(page, [
    'input[autocomplete="current-password"]',
    'input[name="password"]',
    'input[id="txtPassword"]',
    'input[type="password"]'
  ], 'password field');

  const login = await firstVisible(page, [
    'button:has-text("Login")',
    'input[type="submit"][value*="Login" i]',
    'button[type="submit"]',
    '#btnLogin'
  ], 'Login button');

  return { username, password, login };
}

test.describe('OrangeHRM Build 1 login page', () => {
  test('login form controls are visible', async ({ page }) => {
    await page.goto('');
    const form = await loginForm(page);
    await expect(form.username).toBeVisible();
    await expect(form.password).toBeVisible();
    await expect(form.login).toBeVisible();
  });

  test('empty credentials do not authenticate', async ({ page }) => {
    await page.goto('');
    const { login } = await loginForm(page);
    await login.click();
    await expect(page).toHaveURL(/auth\\/login/i);
  });

  test('invalid dummy credentials do not authenticate', async ({ page }) => {
    await page.goto('');
    const { username, password, login } = await loginForm(page);
    await username.fill('invalid_training_user');
    await password.fill('invalid_training_password');
    await login.click();
    await expect(page).toHaveURL(/auth\\/login/i);
  });
});
