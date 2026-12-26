const PATHS = {
  info: 'M12 11v5m0-9v.4M22 12a10 10 0 1 1-20 0 10 10 0 0 1 20 0',
  reset: 'M4 10a8.4 8.4 0 1 1 1.7 7M4 4v6h6', back: 'M5 5v14M19 5L8 12l11 7z', step: 'M19 5v14M5 5l11 7-11 7z',
  play: 'M6 4l13 8-13 8z', pause: 'M6 5h4v14H6zM14 5h4v14h-4z',
  file: 'M14 2H5v20h14V7l-5-5v5h5M9 12l-2 2 2 2m5-4 2 2-2 2', open: 'M3 6h6l2 3h10v10H3z', download: 'M12 3v12m-5-5 5 5 5-5M4 20h16',
  chip: 'M5 5h14v14H5zM9 9h6v6H9zM9 2v3m6-3v3M9 19v3m6-3v3M2 9h3m-3 6h3m14-6h3m-3 6h3',
  trace: 'M3 5h7v3H3zM8 11h7v3H8zM14 17h7v3h-7z', wires: 'M2 6h7v12h6m-2-12h6M2 12h3m8 0h9M19 4v4m-2 8v4',
  expand: 'M9 4H4v5m11-5h5v5M4 15v5h5m6 0h5v-5', plus: 'M5 12h14M12 5v14', minus: 'M5 12h14', close: 'M6 6l12 12M18 6L6 18',
  warning: 'M12 3L2 20h20zM12 9v5m0 3v.4', left: 'M15 5l-7 7 7 7', right: 'M9 5l7 7-7 7',
} as const
export type IconName = keyof typeof PATHS

export const Icon = ({ name }: { name: IconName }) => (
  <svg aria-hidden="true" className="ico" viewBox="0 0 24 24"><path d={PATHS[name]} fill={name === 'play' || name === 'pause' ? 'currentColor' : 'none'} /></svg>
)
