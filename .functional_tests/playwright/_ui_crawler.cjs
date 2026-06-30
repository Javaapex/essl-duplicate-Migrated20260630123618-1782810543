'use strict';
const fs = require('fs');
const { chromium } = require('@playwright/test');

const ERROR_MARKERS = [
  'Internal Server Error', 'NullPointerException', 'Whitelabel Error Page',
  'HTTP Status 500', 'HTTP Status 404', 'Exception report', 'stack trace',
];

async function extractPage(page) {
  return await page.evaluate(() => {
    const txt = (el) => (el && el.textContent ? el.textContent.trim() : '');
    const visible = (el) => {
      const r = el.getBoundingClientRect();
      const s = window.getComputedStyle(el);
      return r.width > 0 && r.height > 0 && s.visibility !== 'hidden' && s.display !== 'none';
    };
    const headings = Array.from(document.querySelectorAll('h1,h2,h3'))
      .map(txt).filter((t) => t.length > 0).slice(0, 12);
    const links = Array.from(document.querySelectorAll('a[href]'))
      .filter(visible)
      .map((a) => ({ text: txt(a).slice(0, 80), href: a.getAttribute('href') || '' }))
      .filter((l) => l.text || l.href).slice(0, 40);
    const buttons = Array.from(document.querySelectorAll('button, input[type=submit], input[type=button]'))
      .filter(visible)
      .map((b) => (b.tagName === 'INPUT' ? (b.value || '') : txt(b)).slice(0, 60))
      .filter((t) => t.length > 0).slice(0, 25);
    const inputs = Array.from(document.querySelectorAll('input, textarea, select'))
      .filter((i) => visible(i) && (i.type || '').toLowerCase() !== 'hidden')
      .map((i) => ({
        name: i.getAttribute('name') || '',
        id: i.getAttribute('id') || '',
        type: (i.getAttribute('type') || i.tagName).toLowerCase(),
        placeholder: i.getAttribute('placeholder') || '',
      })).slice(0, 40);
    const forms = Array.from(document.querySelectorAll('form')).map((f) => ({
      action: f.getAttribute('action') || '',
      method: (f.getAttribute('method') || 'get').toLowerCase(),
      fields: Array.from(f.querySelectorAll('input, textarea, select'))
        .filter((i) => (i.type || '').toLowerCase() !== 'hidden')
        .map((i) => ({
          name: i.getAttribute('name') || '',
          id: i.getAttribute('id') || '',
          type: (i.getAttribute('type') || i.tagName).toLowerCase(),
          placeholder: i.getAttribute('placeholder') || '',
          required: i.hasAttribute('required'),
        })).slice(0, 25),
    })).slice(0, 10);
    return {
      title: document.title || '',
      bodyText: (document.body ? document.body.innerText : '').slice(0, 400),
      headings, links, buttons, inputs, forms,
    };
  });
}

(async () => {
  const cfg = JSON.parse(fs.readFileSync(process.argv[2], 'utf-8'));
  const baseUrl = (cfg.baseUrl || 'http://localhost:8080').replace(/\/+$/, '');
  const routes = Array.isArray(cfg.routes) && cfg.routes.length ? cfg.routes : ['/'];
  const report = { baseUrl, pages: [] };
  let browser;
  const launchArgs = ['--no-sandbox', '--disable-gpu'];
  const execPath = process.env.PLAYWRIGHT_CHROMIUM_EXECUTABLE_PATH || process.env.PW_EXECUTABLE_PATH || '';
  // Try, in order: explicit executable → managed chromium → Edge → Chrome.
  const attempts = [];
  if (execPath) attempts.push({ executablePath: execPath, args: launchArgs });
  attempts.push({ args: launchArgs });
  attempts.push({ channel: 'msedge', args: launchArgs });
  attempts.push({ channel: 'chrome', args: launchArgs });
  let lastErr;
  for (const opts of attempts) {
    try {
      browser = await chromium.launch(opts);
      break;
    } catch (e) {
      lastErr = e;
    }
  }
  if (!browser) {
    fs.writeFileSync(cfg.outputPath, JSON.stringify({ baseUrl, pages: [], error: String(lastErr) }));
    process.exit(0);
  }
  const context = await browser.newContext({ ignoreHTTPSErrors: true });
  for (const route of routes.slice(0, 40)) {
    const url = route.startsWith('http') ? route : baseUrl + (route.startsWith('/') ? route : '/' + route);
    const page = await context.newPage();
    const entry = { route, url, ok: false, status: 0 };
    try {
      const resp = await page.goto(url, { waitUntil: 'domcontentloaded', timeout: 20000 });
      try { await page.waitForLoadState('networkidle', { timeout: 5000 }); } catch (e) {}
      entry.status = resp ? resp.status() : 0;
      const data = await extractPage(page);
      Object.assign(entry, data);
      const hay = (data.title + ' ' + data.bodyText).toLowerCase();
      entry.hasError = ERROR_MARKERS.some((m) => hay.includes(m.toLowerCase()));
      entry.ok = entry.status > 0 && entry.status < 400 && !entry.hasError;
    } catch (e) {
      entry.error = String(e).slice(0, 200);
    } finally {
      await page.close().catch(() => {});
    }
    report.pages.push(entry);
  }
  await context.close().catch(() => {});
  await browser.close().catch(() => {});
  fs.writeFileSync(cfg.outputPath, JSON.stringify(report, null, 2));
})().catch((e) => {
  try { fs.writeFileSync(process.argv[2] + '.error', String(e)); } catch (x) {}
  process.exit(0);
});
