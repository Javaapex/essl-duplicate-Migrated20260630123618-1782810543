import { defineConfig } from '@playwright/test';

// Allow running against a system browser (Edge/Chrome) when no managed
// Chromium matching the pinned Playwright version is installed. The runner
// sets PLAYWRIGHT_CHROMIUM_EXECUTABLE_PATH (or PW_CHANNEL) in those cases;
// in Docker neither is set and the pre-installed managed Chromium is used.
const execPath = process.env.PLAYWRIGHT_CHROMIUM_EXECUTABLE_PATH || process.env.PW_EXECUTABLE_PATH || '';
const channel = process.env.PW_CHANNEL || '';

export default defineConfig({
  testDir: '.',
  timeout: 60000,
  use: {
    baseURL: process.env.BASE_URL || 'http://localhost:61069',
    trace: 'on',
    screenshot: 'on',
    // Video recording requires Playwright's bundled ffmpeg, which is NOT
    // installed when we reuse a system browser (Edge/Chrome) and skip the
    // managed-browser download. Default to off to avoid a hard ffmpeg
    // dependency; set PW_VIDEO=on only when ffmpeg is available.
    video: process.env.PW_VIDEO || 'off',
    ignoreHTTPSErrors: true,
    ...(channel ? { channel } : {}),
    ...(execPath ? { launchOptions: { executablePath: execPath } } : {}),
  },
  reporter: [
    ['list'],
    ['html', { outputFolder: 'playwright-report', open: 'never' }],
    ['junit', { outputFile: 'results.xml' }],
  ],
});
