export default function RatingStars({ value }) {
  if (value == null) return <span className="muted">—</span>
  const full = Math.round(value)
  return <span title={String(value)}>{'★'.repeat(full)}{'☆'.repeat(Math.max(0,5-full))}</span>
}