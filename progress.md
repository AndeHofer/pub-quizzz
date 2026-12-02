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

### Dependency and Toolchain Updates ✅ COMPLETE

- [x] Updated Axios to 1.21.1 and locked the patched `follow-redirects` 1.16.3.
- [x] Updated Playwright, Tailwind, Node.js types, Vite, and Vitest and refreshed the npm lockfile.
- [x] Pinned Node.js 26.14.0 and aligned the Maven wrapper distribution and Docker build image at Maven 3.10.2.
- [x] Full Maven verification passed: 365 backend tests, 120 frontend tests, and frontend type checking.
- [x] The npm lockfile advisory check reported zero vulnerabilities.

### Teams Page Participation Counts ✅ COMPLETE

- [x] Return distinct quiz participation counts from the existing team list endpoint.
- [x] Display the count on the right of each team row.
- [x] Extend backend and frontend tests for counts, including cross-year and zero-point participations.
- [x] Run full Maven verification: 365 backend tests, 120 frontend tests, and frontend type checking passed.

### Remove Misleading Remember-Me Checkbox ✅ COMPLETE

- Removed the generated checkbox without changing automatic user or admin login behavior.
- Full Maven verification passed with 365 backend tests, 120 frontend tests, and frontend type checking.

Older finished phases are tracked in `progress_archive.md`.
