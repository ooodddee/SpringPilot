# Simple Demo (tiny, self-contained)

This folder contains a minimal, self-contained demo intended for quick interviews or exercises.

Structure

- backend: a tiny Spring Boot app (no database, in-memory list) with endpoints:
  - GET /ping -> returns "pong"
  - GET /api/customers -> returns seeded list of customers
  - POST /api/customers -> add a customer (returns created object)
- frontend: a minimal React + Vite app that fetches and displays `/ping` and `/api/customers`.

Run the demo

1. Start the backend:

```bash
cd examples/simple-demo/backend
mvn spring-boot:run
```

2. In another terminal, start the frontend:

```bash
cd examples/simple-demo/frontend
npm install
npm run dev
```

Open the frontend in your browser (Vite will show the URL, typically http://localhost:5173). The frontend expects the backend to be accessible at the same host (relative paths), so run both on localhost for the simplest setup.

Notes

- This demo is intentionally tiny and dependency-free to make it easy for interviewers to run and for interns to explore.
- If you prefer, you can dockerize the backend and frontend, or run both with a single script — I kept them separate for clarity.
