import react from '@vitejs/plugin-react'
import type { Plugin } from 'vite'
import { defineConfig } from 'vitest/config'

/** Puts the script and styles inside index.html, so the build is one file that also opens without a server. */
const singleFile = (): Plugin => ({
  name: 'single-file',
  enforce: 'post',
  generateBundle(_, bundle) {
    const page = bundle['index.html']
    if (page?.type !== 'asset') throw new Error('index.html is missing from the build')
    let html = String(page.source)
    const inline = (file: string, tag: RegExp, content: string) => {
      if (!tag.test(html)) throw new Error(`${file} is not referenced by index.html`)
      html = html.replace(tag, () => content)
      delete bundle[file]
    }
    for (const [file, item] of Object.entries(bundle)) {
      if (item.type === 'chunk') inline(file, /<script type="module"[^>]*src=[^>]*><\/script>/, `<script type="module">${item.code.replace(/<\/(script)/gi, '<\\/$1')}</script>`)
      else if (file.endsWith('.css')) inline(file, /<link rel="stylesheet"[^>]*>/, `<style>${item.source}</style>`)
    }
    page.source = html
  },
})

export default defineConfig({
  // Relative URLs, so the build can be served from any folder.
  base: './',
  plugins: [react(), singleFile()],
  build: { target: 'es2023', chunkSizeWarningLimit: 900 },
  test: { include: ['tests/{core,session,ui}/**/*.test.ts'] },
})
