export async function calculateBill(body) {
	const response = await fetch('/api/bill', {
		method: 'POST',
		headers: { 'Content-Type': 'application/json' },
		body: JSON.stringify(body),
	})

	if (!response.ok) {
		throw new Error(`Request failed with status ${response.status}`)
	}

	return response.json()
}
