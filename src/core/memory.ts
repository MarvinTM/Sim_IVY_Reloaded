import type { Word } from './bits'

const PAGE = 4096

/** Sparse, immutable, byte-addressed 32-bit memory. Missing pages read as zero. */
export class Memory {
  static readonly empty = new Memory(new Map())
  private constructor(private readonly pages: ReadonlyMap<number, Uint8Array>) {}

  static fromPages(entries: Iterable<readonly [number, Uint8Array]>): Memory {
    const pages = new Map<number, Uint8Array>()
    for (const [index, bytes] of entries) {
      if (!Number.isInteger(index) || index < 0 || index > 0xf_ffff || bytes.length !== PAGE) throw new RangeError('Invalid memory page')
      pages.set(index, bytes.slice())
    }
    return new Memory(pages)
  }

  /** Copies of the allocated pages, for saving. */
  toPages(): [number, Uint8Array][] {
    return [...this.pages].map(([index, bytes]) => [index, bytes.slice()])
  }

  get pageCount(): number {
    return this.pages.size
  }

  read8(address: Word): number {
    return this.pages.get(address >>> 12)?.[address & (PAGE - 1)] ?? 0
  }

  /** Big-endian word starting at the address, wrapping at the end of memory. */
  read32(address: Word): Word {
    let value = 0
    for (let i = 0; i < 4; i++) value = value * 256 + this.read8((address + i) >>> 0)
    return value
  }

  write(address: Word, bytes: ArrayLike<number>): Memory {
    const pages = new Map(this.pages)
    const cloned = new Set<number>()
    for (let i = 0; i < bytes.length; i++) {
      const at = (address + i) >>> 0
      const index = at >>> 12
      if (!cloned.has(index)) {
        pages.set(index, pages.get(index)?.slice() ?? new Uint8Array(PAGE))
        cloned.add(index)
      }
      pages.get(index)![at & (PAGE - 1)] = bytes[i]!
    }
    return new Memory(pages)
  }

  write32(address: Word, value: Word): Memory {
    return this.write(address, [value >>> 24, (value >>> 16) & 255, (value >>> 8) & 255, value & 255])
  }
}
