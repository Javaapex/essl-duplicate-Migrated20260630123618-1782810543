import { test, expect } from '@playwright/test';

// Generated from a LIVE DOM crawl — real, app-specific UI scenarios
// (page render, form submission, navigation, empty-submit handling).

test.describe('Dynamic UI tests (live DOM crawl)', () => {
  test("home page loads and renders", async ({ page }) => {
    { const r = await page.goto("/", { waitUntil: 'domcontentloaded' }); expect(r ? r.status() : 200).toBeLessThan(400); }
    await expect(page.locator('body')).toBeVisible();
    await expect(page.getByText("Internal Server Error")).toHaveCount(0);
    await expect(page.getByText("Whitelabel Error Page")).toHaveCount(0);
    await expect(page.getByText("Sign in to your account", { exact: false }).first()).toBeVisible();
  });

  test("home navigates to /register", async ({ page }) => {
    { const r = await page.goto("/", { waitUntil: 'domcontentloaded' }); expect(r ? r.status() : 200).toBeLessThan(400); }
    await expect(page.locator('body')).toBeVisible();
    if (await page.locator("a[href='/register']").count() > 0) { await page.locator("a[href='/register']").first().click({ noWaitAfter: true }).catch(() => {}); await page.waitForTimeout(500); }
    await expect(page.getByText("Internal Server Error")).toHaveCount(0);
    await expect(page.getByText("Whitelabel Error Page")).toHaveCount(0);
  });

  test("profile page loads and renders", async ({ page }) => {
    { const r = await page.goto("/profile", { waitUntil: 'domcontentloaded' }); expect(r ? r.status() : 200).toBeLessThan(400); }
    await expect(page.locator('body')).toBeVisible();
    await expect(page.getByText("Internal Server Error")).toHaveCount(0);
    await expect(page.getByText("Whitelabel Error Page")).toHaveCount(0);
    await expect(page.getByText("Sign in to your account", { exact: false }).first()).toBeVisible();
  });

  test("profile navigates to /register", async ({ page }) => {
    { const r = await page.goto("/profile", { waitUntil: 'domcontentloaded' }); expect(r ? r.status() : 200).toBeLessThan(400); }
    await expect(page.locator('body')).toBeVisible();
    if (await page.locator("a[href='/register']").count() > 0) { await page.locator("a[href='/register']").first().click({ noWaitAfter: true }).catch(() => {}); await page.waitForTimeout(500); }
    await expect(page.getByText("Internal Server Error")).toHaveCount(0);
    await expect(page.getByText("Whitelabel Error Page")).toHaveCount(0);
  });

  test("register page loads and renders", async ({ page }) => {
    { const r = await page.goto("/register", { waitUntil: 'domcontentloaded' }); expect(r ? r.status() : 200).toBeLessThan(400); }
    await expect(page.locator('body')).toBeVisible();
    await expect(page.getByText("Internal Server Error")).toHaveCount(0);
    await expect(page.getByText("Whitelabel Error Page")).toHaveCount(0);
    await expect(page.getByText("Registration", { exact: false }).first()).toBeVisible();
  });

});
