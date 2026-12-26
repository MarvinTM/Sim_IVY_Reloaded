import react from '@vitejs/plugin-react'
import { defineConfig } from 'vitest/config'

export default defineConfig({
  // Relative URLs, so the build can be served from any folder.
  base: './',
  plugins: [react()],
  build: { target: 'es2023', chunkSizeWarningLimit: 900 },
  test: { include: ['tests/{core,session,ui}/**/*.test.ts'] },
})
