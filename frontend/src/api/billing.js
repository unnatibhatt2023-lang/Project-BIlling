export function wholeYearsSince(dateString, today = new Date()) {

  if (!dateString) {
    return "";
  }
  const start = new Date(dateString)
  let years = today.getFullYear() - start.getFullYear()
  const monthDiff = today.getMonth() - start.getMonth()

  if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < start.getDate())) {
    years--
  }
  return Math.max(years, 0)
}
export function yearsOfExp(dateString, today = new Date()) {
  return wholeYearsSince(dateString, today);
}

export function calculateAge(dateString, today = new Date()) {
  return wholeYearsSince(dateString, today);
}
export async function calculateBill(payload) {
  const response = await fetch('/api/bill', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload),
  })

  if (!response.ok) {
    throw new Error(`Server returned ${response.status}`)
  }
  return response.json()
}
