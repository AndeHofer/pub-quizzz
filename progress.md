# Progress

## Open Tasks

### Non-Root Docker Runtime

- [x] Create a dedicated runtime user (`10001:10001`) and prepare the writable data and log directories in `Dockerfile`.
- [x] Remove the Compose root override, preserving the existing named volumes.
- [x] Run full Maven verification: 365 backend tests, 120 frontend tests, and frontend type checking passed.
- [ ] Build and smoke-test the Docker image. Blocked: Docker is unavailable on Windows and in Ubuntu WSL here.
- Existing root-owned volumes need a one-time ownership change to `10001:10001` before redeploying.

### Remove Misleading Remember-Me Checkbox

- [x] Remove the checkbox from the generated login page without changing automatic user or admin authentication
  behavior.
- [x] Add an integration test for login credentials, CSRF, and the absence of the checkbox; retain existing remember-me
  tests.
- [x] Run full Maven verification: 365 backend tests, 120 frontend tests, and frontend type checking passed.

### User-Only Remember-Me Login

- [x] Implement user-only signed cookies, session-only admin access, key validation, and local secret protection.
- [x] Cover renewal, security, and a full process restart; Maven verification passed (365 backend, 123 frontend tests).
- [ ] Verify the Docker build and Compose configuration; Docker is unavailable here.
- Note: Deployment requires a stable random `REMEMBER_ME_KEY` and HTTPS.

### Docker Build Verification

- [ ] Run `docker build --tag pub-quizzz:toolchain-update .` with the Maven 3.10.2 build image. Blocked here:
  Docker is unavailable on Windows and in the local Ubuntu WSL distribution.

## Finished Phases

### Dependency Updates (December 2026) ✅ COMPLETE

- Updated axios to 1.22.0, `@playwright/test` to 1.66.0, `@types/node` to 26.6.12, and Vite to 8.4.2; the lockfile
  was refreshed and `npm audit` reports zero vulnerabilities.
- Pinned `maven-release-plugin` 3.3.1, added `maven-enforcer-plugin` requiring Maven `[3.10.2,)`, and kept MapStruct
  1.6.3 because 1.7.0 is only a beta.
- Updated Node.js to v26.15.0 and the Maven wrapper to 3.10.3; the Docker build image stays at 3.10.2 until that
  image tag is published.
- Full Maven verification passed with Maven 3.10.3: 365 backend tests, 120 frontend tests, and frontend type checking.
- IntelliJ builds with its bundled Maven 3.9.16; the CLI wrapper (3.10.3) and the Docker image (3.10.2) stay on 3.10.x
  because `spring-boot-dependencies` pins every plugin the build uses. The IDE no longer tries to resolve
  `maven-site-plugin:3.22.0`, which caused the earlier unresolved-plugin error.
- The base enforcer rule accepts `[3.9.16,)` so IDE builds pass; `-DstrictMaven` activates the `strict-maven` profile,
  which requires `[3.10.2,)` for CLI, Docker and release builds.

### Teams Page Participation Counts ✅ COMPLETE

- [x] Return distinct quiz participation counts from the existing team list endpoint.
- [x] Display the count on the right of each team row.
- [x] Extend backend and frontend tests for counts, including cross-year and zero-point participations.
- [x] Run full Maven verification: 365 backend tests, 120 frontend tests, and frontend type checking passed.

### Remove Misleading Remember-Me Checkbox ✅ COMPLETE

- Removed the generated checkbox without changing automatic user or admin login behavior.
- Full Maven verification passed with 365 backend tests, 120 frontend tests, and frontend type checking.

Older finished phases are tracked in `progress_archive.md`.
