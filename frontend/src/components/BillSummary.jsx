const money = (value) => `$${Number(value).toFixed(2)}`

export default function BillSummary({ bill }) {
    const rows = [
        ['Consultation fee', money(bill.fees)],
        ['Discount', `-${money(bill.discount)}`],
        ['GST (12%)', money(bill.GST)],
        ['Total bill', money(bill.total)],
        ['Insurance pays (90%)', money(bill.insurance)],
        ['Patient co-pay (10%)', money(bill.copay)],
    ]
    return (
        <div>
            <h2>Bill Summary</h2>
            {rows.map(([label, value]) => (
                <p key={label}>{label}: {value}</p>
            ))}
        </div>
    )
}
