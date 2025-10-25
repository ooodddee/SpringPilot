import React, {useEffect, useState} from 'react'

export default function App() {
  const [ping, setPing] = useState('')
  const [customers, setCustomers] = useState([])

  useEffect(() => {
    fetch('/ping')
      .then(r => r.text())
      .then(setPing)
      .catch(() => setPing('unavailable'))

    fetch('/api/customers')
      .then(r => r.json())
      .then(setCustomers)
      .catch(() => setCustomers([]))
  }, [])

  return (
    <div style={{padding:20,fontFamily:'Arial'}}>
      <h1>Simple Demo</h1>
      <p><strong>Ping:</strong> {ping}</p>
      <h2>Customers</h2>
      <ul>
        {customers.map(c => (
          <li key={c.id}>{c.name} — {c.email}</li>
        ))}
      </ul>
    </div>
  )
}
