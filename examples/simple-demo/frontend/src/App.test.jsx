import React from 'react'
import { render, screen, waitFor } from '@testing-library/react'
import '@testing-library/jest-dom'
import App from './App'
import { vi } from 'vitest'

beforeEach(() => {
  vi.stubGlobal('fetch', (url) => {
    if (url.endsWith('/ping')) {
      return Promise.resolve({ ok: true, text: () => Promise.resolve('pong') })
    }
    if (url.endsWith('/api/customers')) {
      return Promise.resolve({ ok: true, json: () => Promise.resolve([
        { id: 1, name: 'Alice Example', email: 'alice@example.com' },
        { id: 2, name: 'Bob Sample', email: 'bob@example.com' }
      ]) })
    }
    return Promise.reject(new Error('unknown url: ' + url))
  })
})

afterEach(() => {
  vi.unstubAllGlobals()
})

test('renders heading and customers list', async () => {
  render(<App />)
  expect(screen.getByText(/Simple Demo/i)).toBeInTheDocument()
  expect(screen.getByText(/Customers/i)).toBeInTheDocument()

  await waitFor(() => {
    const items = screen.getAllByRole('listitem')
    expect(items.length).toBeGreaterThanOrEqual(1)
  })
})
