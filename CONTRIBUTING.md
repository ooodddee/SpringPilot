# Contributing

Thank you for considering contributing! This project is intended as a demo for internship/job applications — small, easy to run, and easy to extend.

Quick start (for contributors):

1. Run the simple demo locally:

```bash
# start backend
cd examples/simple-demo/backend
mvn spring-boot:run

# in another shell: start frontend
cd examples/simple-demo/frontend
npm install
npm run dev
```

2. Make changes in a feature branch and open a PR against `main`.

Testing:

- Backend tests: `cd backend && mvn test`
- Frontend tests: (not included in the tiny demo) add tests with your preferred tooling.

Style and guidelines:

- Keep changes small and focused.
- Include tests for new backend logic where practical.
- Update README or example usage when you add/modify endpoints.

If you want to propose larger changes (adding authentication, database persistence, or CI), please open an issue first to discuss the approach.
