interface Props<T extends string | number> {
  readonly label: string
  readonly value: T
  readonly options: readonly (readonly [T, string])[]
  readonly onChange: (value: T) => void
}
export function Switch<T extends string | number>({ label, value, options, onChange }: Props<T>) {
  return (
    <div className="switch" role="group" aria-label={label}>
      {options.map(([option, text]) => <button key={option} aria-pressed={option === value} onClick={() => onChange(option)}>{text}</button>)}
    </div>
  )
}
