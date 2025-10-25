# SpringPilot — a compact Spring Boot + React demo for interviews and quick validation

<!-- CI and package badges: replace <OWNER> and <REPO> with your values -->
![CI](https://github.com/lucy/Spring-boot-fullstack/actions/workflows/ci.yml/badge.svg)
![Demo image](https://github.com/lucy/Spring-boot-fullstack/packages/container/simple-demo-backend/badge.svg)

![SpringPilot demo](docs/screenshot.svg)

This repository is a sample full-stack project demonstrating a Spring Boot backend and a React (Vite) frontend. It includes local development and deployment configurations using Docker, Docker Compose, and an example Elastic Beanstalk container definition.

## Key Features

- Backend: Spring Boot with JPA, JDBC, Spring Security, and JWT support.
- Database: PostgreSQL with Flyway-based migrations (see `backend/src/main/resources/db/migration`).
- Frontend: React + Vite, Chakra UI, Formik and common utilities.
- Dev/Deployment: Dockerfile for frontend, Docker Compose for local integration, and an Elastic Beanstalk `Dockerrun.aws.json` example for deployment.

## Tech Stack

- Backend: Java 17, Spring Boot 3.x, Spring Data JPA, Flyway, jjwt
- Database: PostgreSQL
- Frontend: React 18, Vite, Chakra UI
- Containerization: Docker, docker-compose. Example EB manifest: `Dockerrun.aws.json`.

## Repository Layout (short)

```
backend/                # Spring Boot backend (Maven)
  ├─ src/main/java/...   # Java source code
  └─ src/main/resources  # application.yml, Flyway migrations

frontend/react/         # React frontend (Vite)
  ├─ src/
  └─ package.json

docker-compose.yml
Dockerrun.aws.json      # Elastic Beanstalk container definitions (example)
README.md
```

## Quick Start (recommended: Docker Compose)

The fastest way to run everything locally is with Docker Compose (database, backend, frontend):

```bash
docker-compose up --build
```

Notes:

- The compose file starts a PostgreSQL container (service name `db`, host mapping `5332:5432`), a backend container (`lucy/spring-pilot-backend` image in this setup), and builds the frontend container from `frontend/react/Dockerfile`.
- To start only the database: `docker-compose up db`.

Local service URLs (as configured in the compose file):

- Backend: http://localhost:8088  (compose maps container 8080 -> host 8088)
- Frontend: http://localhost:3000 (compose maps Vite 5173 -> host 3000)

Note: The compose configuration references a pre-built backend image. If you want to build the backend locally, see the “Backend — Local Run / Build” section below.

Lightweight demo for interviews

If you want a minimal self-contained demo that's easy to run during interviews, see `examples/simple-demo/` — it contains a tiny Spring Boot backend and a minimal React frontend that require no external database. See `examples/simple-demo/README.md` for run instructions.

## Backend — Local Run / Build (without Docker)

Prerequisites: JDK 17, Maven, and a reachable PostgreSQL instance (or `docker-compose up db`).

1. Database configuration (see `backend/src/main/resources/application.yml`):
   - URL: `jdbc:postgresql://localhost:5332/customer`
   - Username: `amigoscode`
   - Password: `password`

2. Build and run the backend from the `backend/` folder:

```bash
cd backend
mvn clean package
mvn spring-boot:run
# or: java -jar target/*.jar
```

The backend runs on port 8080 by default if started directly.

### Building and Pushing Images (Jib)

The `pom.xml` contains `jib-maven-plugin` configuration to build and push images to a registry. Set the `docker.username` and `docker.image.tag` properties in the POM or via command-line properties before running the Jib goal.

## Frontend — Local Development (without Docker)

```bash
cd frontend/react
npm install
npm run dev
```

Vite serves on 5173 by default (`http://localhost:5173`); the repository's docker-compose maps that to host port 3000.

The frontend expects an environment variable `VITE_API_BASE_URL` to point to the backend API. The Dockerfile for the frontend writes the provided `api_base_url` build-arg into `.env` during the image build:

```dockerfile
RUN echo "VITE_API_BASE_URL=${api_base_url}" > .env
```

In the compose file the build arg is set to `api_base_url: http://localhost:8088`. When containers talk to each other inside the compose network use service names (for example: `http://springpilot-backend:8080`).

## Selected API Endpoints

- Health / example endpoint:
  - GET /ping
    - Response example: { "submit": "Ping test 4: 1" }

- Customer APIs (controller: `CustomerController`, base path `api/v1/customers`):
  - GET /api/v1/customers — Get all customers
  - GET /api/v1/customers/{id} — Get customer by id
  - POST /api/v1/customers — Register a new customer (request body: `CustomerRegistrationRequest`). On success, a JWT token is returned in the `Authorization` response header.
  - PUT /api/v1/customers/{id} — Update a customer
  - DELETE /api/v1/customers/{id} — Delete a customer

(Request/response model classes live under `backend/src/main/java/com/amigoscode/customer`.)

## Configuration Notes

- `backend/src/main/resources/application.yml` — local runtime configuration (points to local Postgres at `localhost:5332`).
- `backend/src/main/resources/application-dev.yml` — example configuration pointing to an AWS RDS instance.
- `docker-compose.yml` — development/integration compose configuration.
- `Dockerrun.aws.json` — example container definitions used for Elastic Beanstalk (uses pre-built images in this repo example).

## Tests

Run backend tests (some use Testcontainers):

```bash
cd backend
mvn test
```

Note: Testcontainers requires Docker to run the containerized dependencies when you run integration-style tests.

## Deployment Notes

- To push images to Docker Hub or another registry, you can use Jib or a standard Docker build + push.
- `Dockerrun.aws.json` demonstrates an Elastic Beanstalk multi-container setup that uses published images.

## Troubleshooting / Caveats

- If you hit CORS issues during development, check the backend `cors` settings in `application.yml` (development config allows `*` origins).
- In Docker Compose, containers should communicate using service names (e.g., `jdbc:postgresql://db:5432/customer`). From your host machine use `localhost:5332` to reach the DB container.
- For Apple Silicon (M1/M2), ensure images are built for the appropriate platform. The POM’s Jib configuration includes multi-platform settings — adjust if you need single-arch builds.

## Contributing

PRs are welcome. Please ensure:

- Backend: `mvn test` passes
- Frontend: `npm run build` succeeds

## License

Add a license here if desired (MIT, Apache-2.0, etc.).

---

If you want an additional English `README` with more detailed API examples (curl/postman examples), a GitHub Actions CI/CD sample, or for me to keep the Chinese `README.md` and add `README.en.md` instead, tell me which option you prefer and I’ll update accordingly.

## Continuous Integration (CI)

This repository includes a lightweight GitHub Actions workflow (added) that runs the demo backend and frontend tests on push and pull requests.

Badge (replace `<OWNER>` and `<REPO>` with your GitHub repository info):

```
![CI](https://github.com/lucy/Spring-boot-fullstack/actions/workflows/ci.yml/badge.svg)
```

The CI workflow runs the following steps:

- Demo backend: `mvn test` in `examples/simple-demo/backend` (uses JDK 17)
- Demo frontend: `npm ci` and `npm run test -- --run` in `examples/simple-demo/frontend` (uses Node 20)
- Main project backend: `mvn test` in the `backend/` module (runs integration tests, may use Testcontainers)

You can find the workflow file at `.github/workflows/ci.yml`.

### CI caching

The CI workflow uses caching to speed up runs:

- Maven cache: `~/.m2/repository` (for both demo and main backend jobs)
- npm cache: `~/.npm` (for the demo frontend job)

This reduces redundant downloads between runs and shortens CI time.

### Demo image publishing

There is also a workflow that builds and publishes the demo backend image to GitHub Container Registry (GHCR) when you push to `main` changes under `examples/simple-demo/backend`.

Images are pushed to:

```
ghcr.io/lucy/simple-demo-backend:latest
ghcr.io/lucy/simple-demo-backend:<commit-sha>
```

Replace `<OWNER>` with your GitHub account or organization. The publish workflow uses the built-in `GITHUB_TOKEN` and `packages: write` permission to push to GHCR; no extra secrets are required for GHCR. If you want to publish to Docker Hub instead, set `DOCKERHUB_USERNAME` and `DOCKERHUB_TOKEN` as repository secrets and I can add a Docker Hub push step.

## Resume-ready bullets

Copy these three bullets to your resume to describe this project:

- Built a full-stack Spring Boot + React demo with containerization and automated tests; provided a one-command local demo and CI to validate changes.
- Implemented REST endpoints and integration tests with Spring Boot Test; added frontend unit tests using Vitest and Testing Library.
- Containerized the demo and provided Docker Compose and Dockerfile for easy local deployment.

## Validation checklist (commands & expected)

Below are the commands used and validated statically for this repository. I could not execute them in your environment from here, so these are the exact commands you should run locally (macOS zsh). If you want I can run them in CI or guide you through running them locally.

- Demo backend (run from repo root):

```bash
cd examples/simple-demo/backend
mvn -B -DskipTests=false test
``` 

Expected: Maven builds and tests run; test report printed. If Docker is available the integration tests (if any) will run using Testcontainers.

- Demo frontend (run from repo root):

```bash
cd examples/simple-demo/frontend
npm ci
npm run test -- --run
``` 

Expected: Vitest runs and reports passing tests. If tests depend on network, ensure `VITE_API_BASE_URL` is correct or start the backend first.

- Full local demo (using docker-compose):

```bash
docker-compose up --build
```

Expected: DB (if used), backend and frontend services start and are reachable at the ports documented above (backend: http://localhost:8088, frontend: http://localhost:3000).

Notes / platform tips:

- macOS (Intel) vs Apple Silicon (M1/M2): if you see image/platform mismatch errors, add `--platform linux/amd64` to `docker build` or use a multi-platform build. The demo's Dockerfile is simple and should work on both platforms when using Docker Desktop.
- If you run into permission issues with Docker socket in CI, ensure the runner has Docker available or configure Testcontainers to use the Docker-in-Docker service.
- If Maven runs out of memory in CI, set `MAVEN_OPTS=-Xmx2g` (CI configuration already sets this for the main backend; see `.github/workflows/ci.yml`).

## Changelog & assumptions

This project was iteratively prepared as a small interview-friendly snapshot. Key edits made in this finalization step:

- README.md: translated to English, added Quick Start and demo instructions, and replaced badge placeholders with `lucy/Spring-boot-fullstack`.
- examples/simple-demo/: added a minimal Spring Boot backend and a Vite React frontend with tests, Dockerfiles, and docker-compose for quick demo runs.
- CI: added `.github/workflows/ci.yml` to run demo + main backend tests; added caching and a GHCR publish workflow.
- Added `.github/workflows/publish-to-dockerhub.yml` (optional): creates a CI step to publish the demo backend image to Docker Hub when `DOCKERHUB_USERNAME` and `DOCKERHUB_TOKEN` secrets are set.

Assumptions made while preparing this snapshot:

- You want an isolated demo under `examples/simple-demo/` that doesn't modify the main project source. The main backend remains unchanged.
- CI will run on GitHub Actions (`ubuntu-latest`) and has enough memory for Maven. I configured `MAVEN_OPTS` for the main backend and demo where appropriate.
- GHCR publishing uses the default `GITHUB_TOKEN` and `packages: write` permissions; Docker Hub publishing requires the secrets described above.
- I performed static checks and small CI hardening (MAVEN_OPTS). I did not run the full CI pipeline here — please run a push to trigger GitHub Actions and report any CI failures; I can iterate fixes quickly.

If you'd like, I can now:

- Trigger a small CI-only change (e.g., a no-op commit) to run GitHub Actions and confirm all jobs pass, or
- Walk you through running the validation commands locally and document any platform-specific adjustments.

