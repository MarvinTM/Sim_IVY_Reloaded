import { defineConfig } from '@playwright/test'

/** Uses the Chrome already installed on the computer. Run `npm run build` first. */
export default defineConfig({
  testDir: 'tests/browser',
  fullyParallel: true,
  workers: 8,
  timeout: 20_000,
  use: { baseURL: 'http://localhost:4317', channel: 'chrome', locale: 'en-GB', viewport: { width: 1440, height: 900 } },
  webServer: { command: 'npx vite preview --port 4317 --strictPort', url: 'http://localhost:4317', reuseExistingServer: false },
})
