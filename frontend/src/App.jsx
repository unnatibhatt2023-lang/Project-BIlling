import { useState } from 'react'
import BillSummary from './components/BillSummary'
import { calculateBill, yearsOfExp, calculateAge} from './api/billing'

const intialform = {
    firstName: '',
    lastName: '',
    dob: '',
    priorCompletedVisits: '',
    binNo: '',
    pcnNo: '',
    memberId: '',
    doctorFirstName: '',
    doctorLastName: '',
    doctorSpeciality: '',
    practiceStartDate: '',
    npiNo: ''
}

function Field({ label, name, value, onChange, type = 'text' }) {
    return (
        <label>
            {label}
            <input name={name} type={type} value={value} onChange={onChange} />
        </label>
    )
}


export default function App() {
    const [form, setForm] = useState(intialform)
    const [bill, setBill] = useState(null)
    const [error, setError] = useState(null)
    const [loading, setLoading] = useState(false)
    const patientAge = calculateAge(form.dob)

    function handleChange(e) {
        const { name, value } = e.target
        setForm((prev) => ({ ...prev, [name]: value }))
    }

    async function handleSubmit(e) {
        e.preventDefault()
        setError('')
        setLoading(true)
        try {
            const billresult = await calculateBill({
                specialty: form.doctorSpeciality,
                yearsOfExp: yearsOfExp(form.practiceStartDate),
                priorCompletedVisits: Number(form.priorCompletedVisits),
            })
            setBill(billresult)
        } catch (err) {
            setError(err.message)
        } finally {
            setLoading(false)
        }
    }

    return (
        <main>
            <h1>Healthcare Billing</h1>
            <form onSubmit={handleSubmit}>
                <fieldset>
                    <legend>Patient Information</legend>
                    <label>
                        First Name *:
                        <input type="text" name="firstName" value={form.firstName} onChange={handleChange} required />
                    </label>
                    <label>
                        Last Name *:
                        <input type="text" name="lastName" value={form.lastName} onChange={handleChange} required />
                    </label>
                    <label>
                        Date of Birth *:
                        <input type="date" name="dob" value={form.dob} onChange={handleChange} required />
                    </label>
                    <label>
                        Age *:
                        <input type="text" value={patientAge ?? ""} readOnly disabled />
                    </label>
                    <label>
                        Prior Completed Visits *:
                        <input type="number" name="priorCompletedVisits" value={form.priorCompletedVisits} onChange={handleChange} required />
                    </label>
                </fieldset>
                <fieldset>
                    <legend>Insurance Information</legend>
                    <label>
                        BIN No *:
                        <input type="text" name="binNo" value={form.binNo} onChange={handleChange} required />
                    </label>
                    <label>
                        PCN No *:
                        <input type="text" name="pcnNo" value={form.pcnNo} onChange={handleChange} required />
                    </label>
                    <label>
                        Member ID *:
                        <input type="text" name="memberId" value={form.memberId} onChange={handleChange} required />
                    </label>
                </fieldset>
                <fieldset>
                    <legend>Doctor Information</legend>
                    <label>
                        NPI No. *:
                        <input type="text" name="npiNo" value={form.npiNo} onChange={handleChange} required />
                    </label>
                    <label>
                        Doctor First Name *:
                        <input type="text" name="doctorFirstName" value={form.doctorFirstName} onChange={handleChange} required />
                    </label>
                    <label>
                        Doctor Last Name *:
                        <input type="text" name="doctorLastName" value={form.doctorLastName} onChange={handleChange} required />
                    </label>
                    <label>
                        Doctor Speciality *:
                        <select name="doctorSpeciality" value={form.doctorSpeciality} onChange={handleChange} required>
                            <option value="">Select</option>
                            <option value="Ortho">Ortho</option>
                            <option value="Cardio">Cardio</option>
                            <option value="Dermatology">Dermatology</option>
                            <option value="Rheumatology">Rheumatology</option>
                        </select>
                    </label>
                    <label>
                        Practice Start Date *:
                        <input type="date" name="practiceStartDate" value={form.practiceStartDate} onChange={handleChange} required />
                    </label>
                </fieldset>
                <button type="submit">Calculate bill</button>
            </form>
            {error && <p style={{ color: 'red' }}>{error}</p>}
            {bill && <BillSummary bill={bill} />}
        </main>
    )
}
