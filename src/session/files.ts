export type Encoding = 'utf-8' | 'macintosh'

/** Reads a program file, falling back to the encoding used by the original examples. */
export function decodeProgram(bytes: Uint8Array): { text: string; encoding: Encoding } {
  try {
    return { text: new TextDecoder('utf-8', { fatal: true }).decode(bytes), encoding: 'utf-8' }
  } catch {
    return { text: new TextDecoder('macintosh').decode(bytes), encoding: 'macintosh' }
  }
}
