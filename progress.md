# Progress

## Open Tasks

### Remove Misleading Remember-Me Checkbox

- [x] Remove the checkbox from the generated login page without changing automatic user or admin authentication
  behavior.
- [x] Add an integration test for login credentials, CSRF, and the absence of the checkbox; retain existing remember-me
  tests.
- [x] Run full Maven verification: 365 backend tests, 120 frontend tests, and frontend type checking passed.

### Restore Successful Login Logging

- [x] Restore the original successful-authentication log message without restoring statistics persistence.
- [x] Add unit and integration coverage for password and automatic login logging.
- [x] Run full Maven verification: 364 backend tests, 120 frontend tests, and frontend type checking passed.

### User-Only Remember-Me Login

- [x] Implement user-only signed cookies, session-only admin access, key validation, and local secret protection.
- [x] Cover renewal, security, and a full process restart; Maven verification passed (365 backend, 123 frontend tests).
- [ ] Verify the Docker build and Compose configuration; Docker is unavailable here.
- Note: Deployment requires a stable random `REMEMBER_ME_KEY` and HTTPS.

### Docker Build Verification

- [ ] Run `docker build --tag pub-quizzz:toolchain-update .` in an environment with Docker installed. Blocked here:
  Docker is not installed or available on `PATH`.

## Finished Phases

### Teams Page Participation Counts ✅ COMPLETE

- [x] Return distinct quiz participation counts from the existing team list endpoint.
- [x] Display the count on the right of each team row.
- [x] Extend backend and frontend tests for counts, including cross-year and zero-point participations.
- [x] Run full Maven verification: 365 backend tests, 120 frontend tests, and frontend type checking passed.

### Remove Misleading Remember-Me Checkbox ✅ COMPLETE

- Removed the generated checkbox without changing automatic user or admin login behavior.
- Full Maven verification passed with 365 backend tests, 120 frontend tests, and frontend type checking.

### Restore Successful Login Logging ✅ COMPLETE

- Restored the original INFO message for password and remember-me authentication without database recording.
- Full Maven verification passed with 364 backend tests, 120 frontend tests, and frontend type checking.

Older finished phases are tracked in `progress_archive.md`.
