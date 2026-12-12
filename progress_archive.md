# Progress Archive

Archived phases moved out of `progress.md` to keep active progress short and focused.

## Archived Phases

### Dependency and Toolchain Updates ✅ COMPLETE

- Updated Axios to 1.21.1 and locked the patched `follow-redirects` 1.16.3.
- Updated Playwright, Tailwind, Node.js types, Vite, and Vitest and refreshed the npm lockfile.
- Pinned Node.js 26.14.0 and aligned the Maven wrapper distribution and Docker build image at Maven 3.10.2.
- Full Maven verification passed: 365 backend tests, 120 frontend tests, and frontend type checking.
- The npm lockfile advisory check reported zero vulnerabilities.

### Restore Successful Login Logging ✅ COMPLETE

- Restored the original INFO message for password and remember-me authentication without database recording.
- Added unit and integration coverage for password and automatic login logging.
- Full Maven verification passed with 364 backend tests, 120 frontend tests, and frontend type checking.

### Remove Login Statistics ✅ COMPLETE

- Removed the admin statistics UI, navigation, frontend types, and page-specific tests.
- Removed the statistics API, successful-login database recording, and obsolete persistence code and tests.
- Dropped the legacy statistics table on startup and after old-backup restores, including failed restores, and excluded
  it from new backups.
- Added migration, legacy-restore, API removal, authentication, and failed-login logging coverage, including an
  authenticated check that the old statistics page is unavailable.
- Removed stale generated login-statistics assets from `target/classes`, added JAR exclusions for old incremental-build
  copies, and verified the packaged JAR contains no obsolete statistics files.
- Full Maven verification passed with 362 backend tests, 120 frontend tests, and frontend type checking.

### Average Leaderboard Empty State ✅ COMPLETE

- Show a separate explanatory card without table headings when no teams meet the participation minimum.
- Covered period changes and loading errors; full Maven verification passed with 340 backend tests, 123 frontend tests,
  and TypeScript checking.

### Remove Average Leaderboard Yearly Fallback ✅ COMPLETE

- Restored the two-participation minimum for every year and the overall ranking, including when no team qualifies.
- Full Maven verification passed with 340 backend tests, 121 frontend tests, and TypeScript checking.

### Average Leaderboard Yearly Fallback ✅ COMPLETE

- Previously allowed one participation in a year when no team had two; this exception has now been removed.
- Updated leaderboard explanation, unit tests, API integration tests, and team statistics expectations.
- Full Maven verification passed with 340 backend tests, 121 frontend tests, and TypeScript checking.

### Hide Missing Average Team Placement ✅ COMPLETE

- Hide the average ranking card independently for each year or overall period when no qualifying placement exists.
- Full Maven verification passed with 339 backend tests, 121 frontend tests, and TypeScript checking.

### Average Leaderboard Qualification ✅ COMPLETE

- Require two participations within the selected year or across all years; team statistics use the same rankings.
- Explain the qualification on the average leaderboard and cover yearly, cross-year, ranking, and statistics behavior.
- Full Maven verification passed with 339 backend tests, 120 frontend tests, and TypeScript checking.

### Hide Missing Team Statistics ✅ COMPLETE

- Hide medal and Top 10 sections independently for each year or overall period when no qualifying placement exists.
- Updated behavior coverage and verified mobile and desktop layouts in Microsoft Edge.
- Full Maven verification passed with 337 backend tests, 119 frontend tests, and TypeScript checking.

### Participating Teams Directory ✅ COMPLETE

- Added a home-page link and alphabetically sorted team directory for teams with recorded participations.
- Added service unit, API integration, and frontend behavior tests; verified navigation and states on mobile and
  desktop.
- Full Maven verification passed with 337 backend tests, 118 frontend tests, and TypeScript checking.

### Team Leaderboard Statistics ✅ COMPLETE

- Added a team statistics API reusing existing rankings; participation years appear newest first and `Alle` follows when
  applicable.
- Displayed points, average, medal, and all qualifying Top 10 placements above participations, with separate error
  handling.
- Added unit, API integration, and frontend rendering coverage; browser checks passed at mobile and desktop widths.
- Full Maven verification passed with 333 backend tests, 113 frontend tests, and TypeScript checking.

### Mobile Quiz Detail Text Overflow ✅ COMPLETE

- Removed the fixed height limit for revealed text and enabled wrapping of long words in notes, hints, and answers.
- Browser checks passed at 320px and 1024px for individual and global reveal controls using Microsoft Edge.
- Full Maven verification passed with 328 backend tests, 111 frontend tests, and TypeScript checking.

### Previous Quiz Navigation ✅ COMPLETE

- Added a right-side link on the public quiz-results page showing the chronologically previous finished quiz and its
  name; navigation wraps from the oldest quiz to the newest.
- Kept the results page functional if navigation loading fails; the link remains hidden in that case.
- Added unit and markup coverage; full Maven verification passed with 328 backend tests, TypeScript checking, and 111
  frontend tests.

### Preserve Leaderboard Year in Navigation ✅ COMPLETE

- Deferred next-leaderboard link initialization until the page load event, preventing the frontend test environment from
  accessing an unavailable `document` object during module import.
- Preserved the selected year, including `Alle` (`?year=all`), after changing the filter and navigating to the next
  leaderboard.
- Added coverage for next-link markup and year preservation; full Maven verification passed with 328 backend tests,
  TypeScript checking, and 105 frontend tests.

### Remove Cache Metrics Logging ✅ COMPLETE

- Removed the scheduled cache-metrics collector, its unit tests, metric properties, and Caffeine statistics tracking.
- Removed scheduling because no other scheduled task exists.
- Retained Caffeine caching, cache annotations, cache invalidation, and cache invalidation logging.
- Full Maven verification passed with 328 backend tests, TypeScript check, and 104 frontend tests.

### Remove Leaderboard Tile Dividers ✅ COMPLETE

- Removed the three redundant desktop right-border utilities from the leaderboard tiles on the start page.
- No styling test was added, in accordance with the project rules.
- Full Maven verification passed with 333 backend tests, TypeScript check, and 104 frontend tests.

### Toolchain Dependency Updates ✅ COMPLETE

- Upgraded the Maven-managed frontend Node.js version to 26.13.0 LTS and Node type definitions to 26.6.6.
- Updated Axios to 1.21.0, Maven Wrapper to 3.10.0, and the Maven Docker build image to 3.10.0.
- Full Maven verification passed with Java 25: 333 backend tests, TypeScript check, and 104 frontend tests.
- Docker build verification remains blocked because Docker is unavailable in this environment.

### Compact Quiz Overview Titles ✅ COMPLETE

- Reused the Top 10 compact mobile quiz-title formatter on the quiz overview.
- Reduced the mobile Quiz column to 72px so winner team names receive the released width; desktop widths remain
  unchanged.
- Preserved full desktop titles, accessible labels, and tooltips without adding tests.
- Full Maven verification passed: production build, TypeScript check, 22 frontend files / 104 tests, and 333 backend
  tests.

### Leaderboard Year Default And Tab Order ✅ COMPLETE

- Multi-year leaderboards now always default to the newest available year, regardless of the calendar year.
- Year tabs render newest-first with „Alle“ last; explicit all-years selections persist as `?year=all`.
- Applied the shared behavior to points, medals, average, and Top 10 leaderboards.
- Updated the existing test without adding tests; full verification passed with 22 frontend files / 104 tests and 333
  backend tests.

### Public Navigation White-Flicker Fix ✅ COMPLETE

- Added an immediate themed root background and synchronous pre-CSS bootstrap to all 10 public pages.
- Consolidated the duplicated bootstrap into one shared classic script referenced before CSS.
- Persisted the resolved theme and motif layout for stable same-tab navigation with restricted-storage fallbacks.
- Confirmed generated output retains the shared bootstrap before CSS; full verification passed with 22 frontend files /
  104
  tests and 333 backend tests.

### Compact Top 10 Quiz Titles ✅ COMPLETE

- Added compact `Mon. YY` mobile titles while retaining full titles from `sm` upward.
- Set the mobile Quiz column to 72px and allocated all released width to Team; desktop widths remain unchanged.
- Long custom mobile titles truncate safely while retaining the full tooltip.
- Preserved full accessible labels and tooltips; custom titles fall back unchanged.
- Full verification passed: production build, TypeScript check, 22 frontend files / 99 tests, and 333 backend tests.

### Public Page Mobile Padding ✅ COMPLETE

- Changed all 10 public outer containers to `px-1` on mobile while preserving `sm:px-4`.
- Left admin-page spacing unchanged.
- Full Maven verification passed: production build, TypeScript check, 22 frontend files / 97 tests, and 333 backend
  tests.

### Phase 135: Leaderboard Table 20px Gap Fix ✅ COMPLETE

- Scoped `mt-0` for leaderboard tables to neutralize the global table top margin.
- Added regression coverage and completed full verification.

### Phase 134: ResultService Leaderboard Split ✅ COMPLETE

- Extracted shared ranking and title formatting logic into `RankingUtils` and `QuizTitleFormatter`.
- Moved leaderboard responsibilities to `LeaderboardService` and rewired controller/tests.
- Full frontend and Maven verification passed.

### Remove Full-Page Transitions ✅ COMPLETE

- Removed the transition module, all 19 page references, and obsolete opacity rules.
- Full frontend and Maven verification passed.

### Phase 133: Leaderboard Tab Visibility Bugfix ✅ COMPLETE

- Added missing leaderboard year-tab containers and hide behavior for zero or one year.
- Added focused frontend tests and completed full verification.

### Quizzes Overview Desktop Columns ✅ COMPLETE

- Narrowed the desktop Quiz and Teams columns so Gewinner receives the released space.

### Quiz Results Desktop Columns ✅ COMPLETE

- Widened only the desktop Quiz points and detail-toggle columns; mobile dimensions remain unchanged.

### Team Results Mobile Columns ✅ COMPLETE

- Swapped 8px from the mobile points column to the rank column for medal and text display.

### Team Results Desktop Columns ✅ COMPLETE

- Widened only the desktop points, rank, and detail-toggle columns.

### Frontend Dependency Maintenance ✅ COMPLETE

- Updated the approved Vite, Vitest, Node type, and transitive security dependencies; all checks passed.

### Presentation Test Cleanup ✅ COMPLETE

- Removed presentation-only tests while retaining behavioral assertions; all checks passed.

### Team Results Mobile Table ✅ COMPLETE

- Removed the mobile overflow fallback and minimum width in favor of fixed columns; all checks passed.

### Table Hover Contrast Correction ✅ COMPLETE

- Scoped table hover feedback to hover-capable devices and mapped desktop rows plus public neutral hover utilities to
  the shared theme interaction background. Added CSS and homepage-card regression coverage; full verification passed.

### Public Theme Contrast Audit ✅ COMPLETE

- Tokenized public links, callouts, modal surfaces, controls, and dark-surface foregrounds; calibrated event-theme
  primary buttons for white-label contrast. Added focused CSS coverage; full verification passed.

### Theme Motif Visibility And Spacing ✅ COMPLETE

- Reworked non-standard theme motifs to use distinct, visible corner clusters and moved desktop secondary decoration
  to the lower left. Added CSS structure coverage; full verification passed.

### Team Result Detail Simplification ✅ COMPLETE

- Removed the team-only question-number header and unused badge import from expanded team-result details; point values
  remain unchanged. Added dependency-free static rendering coverage and completed full verification.

### German Umlaut Display Cleanup ✅ COMPLETE

- Replaced active German UI-text transliterations with literal umlauts while retaining identifiers, URLs, API values,
  entities, and historical records. Added regression coverage and completed full verification.

### Legacy December Identifier Cleanup ✅ COMPLETE

- Confirmed the active source already uses `december` internally and `Dezember` in UI text, with no obsolete
  `dezember` compatibility branch remaining. No production change was needed; verification passed.

### Theme Preview Table Simplification ✅ COMPLETE

- Removed the visible description column from the admin theme preview table while preserving registry metadata, with
  regression coverage and full verification.

### Theme Motif Cluster Variation ✅ COMPLETE

- Replaced repeated decoration fields with isolated primary/secondary theme motif clusters and preserved mobile
  primary-only rendering, supported by CSS structure tests and full verification.

### Calendar Theme Activation ✅ COMPLETE

- Implemented Europe/Vienna calendar theme resolution with ordered event rules, tab-local preview priority, and public
  page integration; admin pages remain neutral. Added resolver and initializer coverage, then completed verification.

### Theme Preview Design ✅ COMPLETE

- Added public-only theme preview selection, tokenized per-theme styles, responsive decorations, and the full seasonal
  catalogue; admin pages remain neutral. Completed frontend and Maven verification.

### Phase 136: Public Theme Preview (Admin Session-Local) ✅ COMPLETE

- Added frontend theme domain module and tests: `src/main/webapp/src/js/theme-preview.ts`,
  `src/main/webapp/src/js/theme-preview.test.ts`.
- Added dedicated admin preview page and logic:
  `src/main/webapp/src/admin/theme_preview.html`,
  `src/main/webapp/src/js/admin_theme_preview_page.ts`,
  `src/main/webapp/src/js/admin_theme_preview_page.test.ts`.
- Wired navigation from admin main and Vite input:
  `src/main/webapp/src/admin/admin_main.html`,
  `src/main/webapp/src/js/admin_functions.ts`,
  `src/main/webapp/vite.config.ts`.
- Added public-page initializer and markup coverage:
  `src/main/webapp/src/js/public_theme_init.ts`,
  `src/main/webapp/src/js/public-theme-loader-markup.test.ts`,
  plus public HTML entries now loading the initializer.
- Added isolated tokenized theme styling with overrides for November, Dezember, Jänner, and Halloween in
  `src/main/webapp/src/css/themes/`, imported from `src/main/webapp/src/css/styles.css`; added
  `src/main/webapp/src/css/theme-imports.test.ts` to prevent the modular CSS structure from regressing.
- Renamed the internal Jänner theme identifier and stylesheet to English `january` / `january.css`; user-facing labels
  remain `Jänner`.
- Added shared, responsive Unicode-plus-CSS decoration behind non-standard public themes: November has leaves,
  Dezember has a winter forest, Jänner has geometric frost, and Halloween has pumpkins. No image/SVG assets or
  backend changes were introduced; admin pages remain decoration-free. Follow-up: moved the decoration from `body`
  into the public `.container` stacking context so full-width mobile containers no longer cover it. Removed the mobile
  themed body top strip, renamed internal `december` naming from legacy `dezember`, and increased Halloween contrast
  for text, fields, and placeholders. Added the missing themed `text-gray-900` mapping so dynamically rendered
  point totals remain readable on dark Halloween surfaces. Added an equally strong desktop-only body decoration using
  the same shared theme variables while preserving container-only decoration on mobile. Expanded the preview-only
  catalogue to all months plus Easter, Christmas, and New Year with English internal IDs/CSS files and German labels;
  calendar activation remains intentionally disabled.
- Verification passed:
    - `npm run test` (20 files / 77 tests)
    - `npm run type-check`
    - `npm run build`
    - `./mvnw.cmd verify` (`BUILD SUCCESS`, 321 backend tests, embedded frontend suite 20 files / 77 tests).

### Phase 132: Leaderboard Year Tabs ✅ COMPLETE

- Added backend controller/service tests first for optional `year` leaderboard queries and `/api/leaderboard/years`.
- Implemented year-aware repository queries, service caching keys, and controller endpoints.
- Added integration tests for all four leaderboard endpoints with year-specific recalculation.
- Added frontend tests for dynamic year tabs shared by the four leaderboard pages, then implemented the shared
  year tabs UI and year-aware refetch logic.
- Verification passed: `npm --prefix src/main/webapp run test`, `npm --prefix src/main/webapp run type-check`,
  `npm --prefix src/main/webapp run build`, `./mvnw.cmd verify`.

### Phase 131: Top-Results Cache Invalidation Bugfix ✅ COMPLETE

- Investigated why the Top 10 page did not reflect an additional result: frontend fetches leaderboards once on
  window `load` with no live refresh, and `leaderboard.topResults` was cacheable but missing from global cache
  invalidation.
- Added integration regression test `TopResultsLeaderboardCacheInvalidationIntegrationTest` (verified RED first).
- Added `TOP_RESULTS_LEADERBOARD` to `@InvalidateAllAppCaches` so result create/update/delete clears it too.
- Verification passed: `npm --prefix src/main/webapp run test`, `npm --prefix src/main/webapp run type-check`,
  `npm --prefix src/main/webapp run build`, `./mvnw.cmd verify`.

### Phase 130: Progress File Cleanup ✅ COMPLETE

- Reviewed `AGENTS.md` constraints on `progress.md` size (max 100 lines) and finished-phase count (max 3).
- Reduced `progress.md` to active focus + latest finished phases only, moving historical details into this archive.

### Phase 129: DRY Refactor for Security Matcher + Leaderboard Init ✅ COMPLETE

- Backend: extracted shared API-style request matcher and removed duplicated detection logic in security config and
  entrypoint handling.
- Frontend: introduced shared leaderboard page initialization helper and reused it across all leaderboard pages.
- Added RED/GREEN coverage in:
  - `src/test/java/com/ande/pubquizzz/security/SecurityRequestMatchersTest.java`
  - `src/main/webapp/src/js/leaderboard-page.test.ts`
- Verification passed: `npm --prefix src/main/webapp run test`, `npm --prefix src/main/webapp run type-check`,
  `npm --prefix src/main/webapp run build`, `./mvnw.cmd verify`.

### Phase 128: Allow Internal Error Dispatch Without Public /error ✅ COMPLETE

- Updated security rules to permit only `DispatcherType.ERROR` for internal error dispatches while keeping normal
  `/error` requests protected.
- Extended unauthorized diagnostics with `dispatcherType`, `errorRequestUri`, and `errorStatusCode` logging fields.
- Verification passed: `./mvnw.cmd "-Dtest=SecurityAccessTest,LoggingAuthenticationEntryPointTest" test`,
  `npm --prefix src/main/webapp run type-check`, `./mvnw.cmd verify`.

### Phase 127: Top-10 Single Results Leaderboard ✅ COMPLETE

- Added backend endpoint `GET /api/leaderboard/top-results` with ranking logic and cache integration.
- Added frontend page and navigation for top single results.
- Completed follow-ups: removed redundant date from UI, removed unused frontend `quizDate` field, simplified leaderboard
  top navigation.
- Verification passed: targeted backend tests, frontend type-check/tests, and full `./mvnw.cmd clean verify`.

### Phase 126: Fix Team Results Score-Row Index Crash ✅ COMPLETE

- Added regression coverage for score tuple shape changes in team-results ranking.
- Fixed score-row index usage in `ResultService` comparisons/tie checks.
- Verification passed: `./mvnw.cmd "-Dtest=ResultServiceTeamResultsTest" test`, `./mvnw.cmd clean verify`,
  `npm --prefix src/main/webapp run type-check`.

### Phase 125: Team Detail URL Hard Cutover to teamId ✅ COMPLETE

- Migrated backend and frontend routing/contracts from team-name lookup to `teamId`.
- Updated DTO/query mappings and all affected leaderboard/quiz/team links.
- Verification passed: targeted controller/service suite, full `./mvnw.cmd clean verify`, frontend type-check.

### Phase 124: Remove Evictions From Cache Metrics ✅ COMPLETE

- Removed eviction metrics from cache snapshot model and pretty-log output.
- Updated formatter tests and totals alignment expectations.
- Verification passed: cache metrics tests, `./mvnw.cmd clean verify`, frontend type-check.

### Phase 123: Short Cache Invalidation Logs ✅ COMPLETE

- Added centralized invalidation logging aspect with concise trigger format.
- Aligned manual admin invalidation log wording.
- Verification passed: `CacheInvalidationLoggingAspectTest`, `AdminCacheControllerTest`, full verify, frontend
  type-check.

### Phase 122: Align Cache Metrics Table Columns ✅ COMPLETE

- Reworked cache metrics pretty-table formatting for adaptive-width aligned columns.
- Added long-name and separator alignment test coverage.
- Verification passed: cache metrics tests, full verify, frontend type-check.

### Phase 121: Pretty Aggregated Cache Metrics Log ✅ COMPLETE

- Replaced per-cache log spam with one aggregated formatted metrics log entry per interval.
- Verification passed: full verify and frontend type-check.

### Phase 120: Cache Hit/Miss Logging ✅ COMPLETE

- Implemented periodic cache metrics logging service and scheduler wiring.
- Enabled cache stats collection and added configurable properties.
- Verification passed: `CacheMetricsLoggingServiceTest`, full verify, frontend type-check.

### Phase 119: Global Cache Invalidation on Successful Writes ✅ COMPLETE

- Introduced shared `InvalidateAllAppCaches` annotation and applied it to write paths.
- Ensured invalidation runs after successful writes only.
- Verification passed: targeted cache tests and full verify.

### Phase 118: Backend Caching + Admin Cache Invalidate ✅ COMPLETE

- Added admin cache clear-all endpoint/service and Caffeine cache configuration.
- Added service-level caching plus frontend admin invalidate action and tests.
- Verification passed: full backend+frontend verification (`./mvnw.cmd clean verify`, frontend test/type-check/build).

### Phase 117: Shared Safe Query Logging for Security Handlers ✅ COMPLETE

- Added shared helper for sanitized query-string/session/header log values.
- Refactored both 401 and 403 handlers to use shared logic.
- Verification passed: targeted security tests, frontend build/type-check, full verify.

### Phase 116: Safe Full Query String Logging in 403 Handler ✅ COMPLETE

- Added sanitized full query logging, original length logging, and truncation marker handling in 403 logs.
- Verification passed: `LoggingAccessDeniedHandlerTest`, frontend checks, full verify.

### Phase 115: Security Package Javadocs ✅ COMPLETE

- Added/updated class-level Javadocs for core security classes and internal filters.
- Cleaned annotation/Javadoc ordering and removed unnecessary inline comments.

### Phase 114: Javadoc for LoggingAuthenticationEntryPoint ✅ COMPLETE

- Added class-level Javadoc documenting runtime behavior for JSON 401 vs browser redirect flow.

### Phase 113: 403 Relogin Must Force Logout ✅ COMPLETE

- Replaced relogin link with logout POST form and CSRF field population.
- Added backend/frontend tests proving forced logout behavior.
- Verification passed: frontend test/type-check/build and `./mvnw.cmd clean verify`.

### Phase 112: Remove Default Signed-Out Banner ✅ COMPLETE

- Changed logout success target to `/login` (no query marker).
- Verification passed: frontend checks and full verify.

### Phase 111: Spring-Only Logout Navigation ✅ COMPLETE

- Switched logout flow to native Spring form POST and removed JS logout trigger module.
- Added/updated backend and frontend tests for CSRF + redirect behavior.
- Verification passed: frontend checks and full verify.

### Phase 110: Remove Redundant relogin Query Flag ✅ COMPLETE

- Removed `?relogin=1` redirect parameter and aligned tests to `/login`.
- Verification passed: frontend checks and full verify.

### Phase 109B: Frontend Test-Seam Cleanup (Optional/Moderate) ✅ COMPLETE

- Removed redirect/scheduler injection seam from auth-expiry helper.
- Removed redundant `export {}` stubs where safe.
- Verification passed: frontend checks and full verify.

### Phase 109A: Frontend Test-Seam Cleanup (Low Risk) ✅ COMPLETE

- Removed explicit test-only API from admin API loader.
- Removed index logout trigger injection seam while preserving behavior.
- Verification passed: frontend checks and full verify.

### Phase 108: 403 Module Export Simplification ✅ COMPLETE

- Removed redundant re-export from `403.ts` and kept behavior-only wiring.
- Verification passed: frontend checks and full verify.

### Phase 107: Logout Action Option Injection Removal ✅ COMPLETE

- Removed runtime option-injection seam from logout-action flow and adapted tests.
- Verification passed: frontend checks and full verify.

### Phase 106: Security Log Correlation Fields ✅ COMPLETE

- Added correlation fields to 401/403 logs (`sessionId`, `sessionValid`, client/proxy headers).
- Extended logging tests for both handlers.
- Verification passed: frontend checks and full verify.

### Phase 105: News Section Rebuild ✅ COMPLETE

- Rebuilt news management to dedicated admin page (no modal CRUD), added `showOnHomePage`, and homepage top-3 behavior.
- Added backend/frontend tests and backup/restore compatibility updates.
- Included follow-up hotfixes for schema compatibility and missing authoring hint block.
- Verification passed repeatedly with frontend tests/type-check/build and `./mvnw.cmd clean verify`.

### Phase 93: Login Security Hardening ✅ COMPLETE

- Added security integration tests for `/login` cache headers and login CSRF enforcement.
- Implemented explicit non-cache headers on `/login` responses.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build`, `./mvnw.cmd test`.

### Phase 92: Include Neuigkeiten + Usage Events in Backup/Restore ✅ COMPLETE

- Updated backup export and restore reset flow to include `news` and `app_usage_event`.
- Added RED/GREEN tests for SQL dump table coverage and restore-cycle data restoration.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build`, `./mvnw.cmd test`.

### Phase 91: Neuigkeiten First on Homepage + Date-Only Timestamp ✅ COMPLETE

- Moved homepage `Neuigkeiten` section to first card position.
- Switched Neuigkeiten timestamp rendering to date-only output and added frontend test coverage.
- Verification passed: `npm run test -- src/js/news.test.ts`, `npm run test`, `npm run type-check`, `npm run build`,
  `./mvnw.cmd test`.

### Phase 90: Move Neuigkeiten Below Leaderboard Row ✅ COMPLETE

- Repositioned `Neuigkeiten` section in homepage layout to directly below leaderboard links.
- Kept existing IDs/classes to avoid JS behavior changes.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build`, `./mvnw.cmd test`.

### Phase 89: Neuigkeiten Frontend Quality Hardening + Shared Admin UI Helpers ✅ COMPLETE

- Extracted shared admin UI primitives into `src/main/webapp/src/js/admin_ui.ts` (`showModal`, `showError`,
  `showLoading`, `trustedHtml`, `renderTable`) and reused them from both `admin_functions.ts` and `admin_news.ts` to
  reduce duplicated modal/table helper logic.
- Fixed trusted action markup in `src/main/webapp/src/js/admin_functions.ts` to use escaped `safeQuizId` in quiz action
  button `data-id` attributes.
- Hardened admin list error handling in `src/main/webapp/src/js/admin_functions.ts` by checking `response.ok` before
  JSON parsing for quizzes/teams/users and surfacing meaningful German status/body errors.
- Expanded `src/main/webapp/src/js/admin_news.test.ts` with unhappy-path coverage for create/update/delete plus
  prompt/confirm helper behavior.
- Expanded `src/main/webapp/src/js/news.test.ts` with invalid-date fallback, newline-to-`<br>` rendering, and
  same-timestamp tie-break sorting assertions.
- Final frontend alignment fixes: neutral news-load fallback class in `src/main/webapp/src/js/news.ts`, non-duplicated
  admin load error messaging in `src/main/webapp/src/js/admin_news.ts`, and German `Admin-Bereich` label in
  `src/main/webapp/src/index.html`.
- Verification passed: `npm run test -- src/js/news.test.ts src/js/admin_news.test.ts`, `npm run type-check`,
  `npm run test`, `npm run build`, and `./mvnw.cmd test`.

### Phase 88: Neuigkeiten Frontend Spec-Compliance Refactor (Button-Driven Admin Flow) ✅ COMPLETE

- Refactored public news rendering in `src/main/webapp/src/js/news.ts` to enforce newest-first ordering and max 3 items
  via `sortAndLimitNews(...)` before markup generation.
- Reworked `src/main/webapp/src/admin/admin_main.html` Neuigkeiten block to explicit admin actions (`createNewsBtn`,
  `viewNewsBtn`) matching approved button-driven flow.
- Reworked `src/main/webapp/src/js/admin_news.ts` to modal/table management style (load, create, edit, delete via
  `/admin/news`) aligned with existing admin UX patterns.
- Updated `src/main/webapp/src/js/admin_functions.ts` to initialize Neuigkeiten action wiring through
  `initAdminNewsActions()`.
- Added/updated focused frontend tests in `src/main/webapp/src/js/news.test.ts` and
  `src/main/webapp/src/js/admin_news.test.ts` for sort/limit, escaping, and helper/action request behavior.
- Verification passed: `npm run test -- src/js/news.test.ts src/js/admin_news.test.ts` and `npm run type-check`.

### Phase 84: Neuigkeiten End-to-End (Backend + Frontend + Tests) ✅ COMPLETE

- Added backend Neuigkeiten vertical slice: `src/main/java/com/ande/pubquizzz/database/entities/News.java`,
  `src/main/java/com/ande/pubquizzz/database/repositories/NewsRepository.java`,
  `src/main/java/com/ande/pubquizzz/service/NewsService.java`,
  `src/main/java/com/ande/pubquizzz/controller/UserNewsController.java`,
  `src/main/java/com/ande/pubquizzz/controller/AdminNewsController.java`, and DTOs
  `src/main/java/com/ande/pubquizzz/dto/NewsDTO.java`, `src/main/java/com/ande/pubquizzz/dto/CreateNewsRequest.java`,
  `src/main/java/com/ande/pubquizzz/dto/UpdateNewsRequest.java`.
- Implemented authenticated user read endpoint (`GET /api/news`) with newest-first and max/default 3 behavior;
  implemented admin CRUD endpoints (`GET/POST/PUT/DELETE /admin/news`) with validation and admin-only authorization.
- Added/expanded backend tests: `src/test/java/com/ande/pubquizzz/service/NewsServiceTest.java`,
  `src/test/java/com/ande/pubquizzz/controller/AdminNewsControllerTest.java`,
  `src/test/java/com/ande/pubquizzz/controller/UserNewsControllerTest.java`.
- Added homepage Neuigkeiten section in `src/main/webapp/src/index.html` and loading/render integration in
  `src/main/webapp/src/js/index.ts` via `/api/news?limit=3`.
- Added frontend news/admin modules and tests: `src/main/webapp/src/js/news.ts`, `src/main/webapp/src/js/admin_news.ts`,
  `src/main/webapp/src/js/news.test.ts`, `src/main/webapp/src/js/admin_news.test.ts`, plus `NewsDTO` in
  `src/main/webapp/src/js/types.ts`.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (in `src/main/webapp`) and
  `./mvnw.cmd test`.

### Phase 86: Neuigkeiten Backend Quality Fixes (Repository List + Safe Delete + 201 Create) ✅ COMPLETE

- Updated `src/main/java/com/ande/pubquizzz/database/repositories/NewsRepository.java` with a dedicated full-list method
  `findAllByOrderByCreatedAtDescNewsIdDesc()` and removed the now-unneeded custom `@Query` import/annotation.
- Updated `src/main/java/com/ande/pubquizzz/service/NewsService.java` so admin listing uses the new repository method
  instead of `PageRequest.of(0, Integer.MAX_VALUE)`.
- Updated `src/main/java/com/ande/pubquizzz/service/NewsService.java` delete flow to load via `findById` (or throw) and
  then `delete(entity)`, removing the `existsById` + `deleteById` race window.
- Updated `src/main/java/com/ande/pubquizzz/controller/AdminNewsController.java` create endpoint to return HTTP
  `201 Created` (`ResponseEntity.status(HttpStatus.CREATED)`), not `200 OK`.
- Extended tests in `src/test/java/com/ande/pubquizzz/service/NewsServiceTest.java` for admin full-list path and safe
  delete behavior, and in `src/test/java/com/ande/pubquizzz/controller/AdminNewsControllerTest.java` for create `201`
  status.
- Verification passed: `./mvnw.cmd "-Dtest=NewsServiceTest,AdminNewsControllerTest,UserNewsControllerTest" test`.

### Phase 85: Neuigkeiten Spec-Compliance Test Expansion ✅ COMPLETE

- Expanded `src/test/java/com/ande/pubquizzz/controller/AdminNewsControllerTest.java` with admin GET/PUT/DELETE success
  coverage, non-admin `403`, and service-thrown not-found `404` coverage for update/delete.
- Expanded `src/test/java/com/ande/pubquizzz/service/NewsServiceTest.java` with default/clamp limit behavior tests (`0`,
  negative, and `>3`) plus `updateNews` createdAt-preservation assertion.
- Expanded `src/test/java/com/ande/pubquizzz/controller/UserNewsControllerTest.java` with `GET /api/news?limit=99`
  asserting `200` and verifying service receives `99` (service clamps).
- Verification passed: `./mvnw.cmd "-Dtest=NewsServiceTest,AdminNewsControllerTest,UserNewsControllerTest" test`.

### Phase 83: Fail-Safe Restore with Automatic Rollback Snapshot ✅ COMPLETE

- Hardened `src/main/java/com/ande/pubquizzz/listener/BackupRestoreListener.java` to create a rollback snapshot before
  applying pending restore, then automatically roll back to previous DB/uploads state when restore fails.
- Added rollback orchestration helpers (`prepareRollbackSnapshot`, `applyRollbackSnapshot`, `applyDatabaseRestore`,
  `replaceUploads`) and kept startup behavior non-fatal (app continues running).
- Extended `src/main/java/com/ande/pubquizzz/service/BackupService.java` with reusable `stageRestoreToDirectory(...)` so
  rollback ZIP extraction reuses the same validation/guardrail path as normal restore staging.
- Added rollback-focused backend tests in `src/test/java/com/ande/pubquizzz/service/BackupRestoreListenerTest.java` for
  DB restore failure rollback and upload-swap failure rollback.
- Updated listener test wiring to inject `BackupService` and use new restore APIs.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 80: XSS Hardening for `admin_functions.ts` Rendering Paths ✅ COMPLETE

- Hardened `src/main/webapp/src/js/admin_functions.ts` by escaping untrusted modal titles/messages/table content and
  switching backup/cleanup status rendering to safe `textContent` updates instead of interpolated `innerHTML`.
- Added trusted-html boundary helper for action-button markup (`trustedHtml(...)`) so button rendering still works while
  default table cells are escaped.
- Added frontend unit tests in `src/main/webapp/src/js/admin_functions.test.ts` covering escaped headers/cells,
  trusted-action markup passthrough, and escaped error message content.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 79: CSRF Request-Handler Compatibility + Accurate 403 User Logging ✅ COMPLETE

- Updated `src/main/java/com/ande/pubquizzz/security/SecurityConfig.java` to use a stable
  `CsrfTokenRequestAttributeHandler` with `CookieCsrfTokenRepository.withHttpOnlyFalse()` and token materialization in
  `CsrfCookieFilter`, resolving the live `InvalidCsrfTokenException` mismatch for SPA header/cookie submissions.
- Updated `src/main/java/com/ande/pubquizzz/security/LoggingAccessDeniedHandler.java` to resolve username from Spring
  Security context first (fallback to request principal), avoiding false `user=anonymous` when authentication exists.
- Added/extended backend test coverage in
  `src/test/java/com/ande/pubquizzz/security/LoggingAccessDeniedHandlerTest.java` for security-context username
  resolution.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 78: WARN Logging for All HTTP 403 Access Denials ✅ COMPLETE

- Added new `src/main/java/com/ande/pubquizzz/security/LoggingAccessDeniedHandler.java` to emit `WARN` log entries for
  every security-layer 403 with method/path/user/exception details while preserving HTTP 403 response behavior.
- Wired the handler in `src/main/java/com/ande/pubquizzz/security/SecurityConfig.java` via
  `.exceptionHandling(...).accessDeniedHandler(new LoggingAccessDeniedHandler())` so CSRF and role-based denials are
  logged consistently.
- Added backend unit test coverage in
  `src/test/java/com/ande/pubquizzz/security/LoggingAccessDeniedHandlerTest.java` asserting warn log content and status.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 77C: Emit Browser-Readable CSRF Cookie on Authenticated Requests ✅ COMPLETE

- Updated `src/main/java/com/ande/pubquizzz/security/SecurityConfig.java` to use
  `CookieCsrfTokenRepository.withHttpOnlyFalse()` so browser clients can read/send CSRF tokens for fetch-based admin
  mutations.
- Added a post-CSRF filter (`CsrfCookieFilter`) in `SecurityConfig` that generates/saves an `XSRF-TOKEN` cookie when
  missing, ensuring token availability on authenticated requests before mutation calls.
- Added backend controller test coverage in `src/test/java/com/ande/pubquizzz/controller/AdminQuizControllerTest.java`
  asserting that authenticated admin GET responses expose `XSRF-TOKEN`.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 77B: Frontend CSRF Header Wiring for Admin Mutation Fetch Calls ✅ COMPLETE

- Added shared frontend CSRF helper `src/main/webapp/src/js/csrf.ts` that resolves the token from cookie
  (`XSRF-TOKEN` -> `X-XSRF-TOKEN`) with fallback to Spring meta tags (`_csrf`, `_csrf_header`).
- Extended `csrf.ts` with `withEnsuredCsrfHeaders(...)` to proactively bootstrap token availability via
  `GET /api/bootstrap` when no CSRF token source exists yet, then retry cookie/meta extraction before mutation calls.
- Added frontend unit coverage in `src/main/webapp/src/js/csrf.test.ts` for cookie extraction, meta fallback, and
  preserving existing headers when no token source exists, plus bootstrap fallback behavior.
- Wired CSRF headers into admin mutation requests in:
  `src/main/webapp/src/js/admin_functions.ts`,
  `src/main/webapp/src/js/admin_results.ts`,
  `src/main/webapp/src/js/create_result.ts`,
  `src/main/webapp/src/js/create_quiz.ts`, and
  `src/main/webapp/src/js/register_user.ts`.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 77: Re-enable CSRF Protection for Session-Based Admin Mutations ✅ COMPLETE

- Enabled Spring Security CSRF protection in `src/main/java/com/ande/pubquizzz/security/SecurityConfig.java` and kept
  `h2-console` excluded from CSRF checks to preserve local admin tooling behavior.
- Added explicit missing-CSRF regression coverage for admin mutation endpoints in
  `src/test/java/com/ande/pubquizzz/security/SecurityAccessTest.java`,
  `src/test/java/com/ande/pubquizzz/controller/AdminUserControllerTest.java`, and
  `src/test/java/com/ande/pubquizzz/controller/AdminResultControllerTest.java`.
- Updated legacy controller tests in `src/test/java/com/ande/pubquizzz/controller/AdminQuizControllerTest.java` and
  `src/test/java/com/ande/pubquizzz/controller/AdminBackupControllerTest.java` to include `.with(csrf())` on mutating
  requests now that CSRF is enforced globally.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 76A: Multiline Log Event Grouping for Stacktraces ✅ COMPLETE

- Updated `AdminLogService` to group log lines into full events using header-line detection, so stacktrace continuation
  lines stay attached to their originating ERROR event.
- Changed filtering behavior to operate on full event text (`rawLine` now contains full multiline event), enabling
  stacktrace search while keeping level/time filtering based on parsed event header.
- Added backend TDD coverage for multiline grouping and stacktrace search in
  `src/test/java/com/ande/pubquizzz/service/AdminLogServiceTest.java` and expanded controller JSON assertions in
  `src/test/java/com/ande/pubquizzz/controller/AdminUserControllerTest.java`.
- Added frontend unit coverage in `src/main/webapp/src/js/admin_logs.test.ts` to assert multiline raw rendering in
  log-stream details.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 76: Admin Log-Stream Page from Logback File with Search/Filter/Line Amount ✅ COMPLETE

- Added new admin-only backend endpoint `GET /admin/logs` in `AdminUserController` returning explicit DTO response
  (`AdminLogResponseDTO`) with log entries (`AdminLogEntryDTO`), applied limit, and returned count.
- Implemented `AdminLogService` to read only active Logback file (`/logs/pub-quizzz.log`), parse log lines, and apply
  server-side filters (`q`, `level`, `from`, `to`) plus line amount (`limit`, default 200, max 1000).
- Added backend tests:
  `AdminLogServiceTest` (business logic unit coverage) and `AdminUserControllerTest` endpoint/security/validation
  coverage for `/admin/logs`.
- Added new admin page `src/main/webapp/src/admin/logs.html` with log-stream UI (not table), German filter controls,
  and script `src/main/webapp/src/js/admin_logs.ts` including URL query sync and safe rendering.
- Wired admin navigation under `Wartung` (`viewLogsBtn`) and added Vite entry `logs`; added frontend unit tests in
  `src/main/webapp/src/js/admin_logs.test.ts`.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 75: Admin Monthly Login Statistics by Role (`USER`/`ADMIN`) ✅ COMPLETE

- Added monthly login stats API for admins at `GET /admin/login-stats/monthly`, grouped by month and current user role,
  based on persisted `AUTH_SUCCESS` usage events.
- Added explicit backend DTO + service mapping and native repository aggregation query joining usage events to users by
  username.
- Added backend tests:
  `MonthlyLoginStatsPersistenceTest`, `UsageEventServiceTest` extension, and `AdminUserControllerTest` endpoint/security
  coverage.
- Added new admin page `src/main/webapp/src/admin/login_stats.html` + script
  `src/main/webapp/src/js/admin_login_stats.ts`, plus navigation wiring from admin main page and Vite entry.
- Added frontend unit tests for login stats rendering helpers in
  `src/main/webapp/src/js/admin_login_stats.test.ts`.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 74: Integrate Frontend Vitest into Maven `test` Lifecycle ✅ COMPLETE

- Replaced placeholder frontend test script with real Vitest execution by setting
  `"test": "vitest run"` in `src/main/webapp/package.json`.
- Added frontend Maven execution `npm run test` bound to `test` phase in `pom.xml` so
  `./mvnw.cmd test` now runs backend JUnit tests and frontend Vitest tests together.
- Verified TDD red/green flow for wiring: Maven `test` failed before script fix, then passed
  after script update.
- Verification passed: `npm run test`, `npm run type-check`, `npm run build` (webapp), and
  `./mvnw.cmd test` (including frontend plugin test execution).

### Phase 73: Clickable GitHub Version Badge on Homepage ✅ COMPLETE

- Updated homepage badge rendering so version is displayed as `v<version>` and links to
  `https://github.com/AndeHofer/pub-quizzz`.
- Added dedicated frontend unit test (`src/main/webapp/src/js/version-badge.test.ts`) covering generated link markup
  (`href`, `target`, `rel`, and label).
- Extracted badge markup creation into `src/main/webapp/src/js/version-badge.ts` and reused it from
  `src/main/webapp/src/js/index.ts`.
- Verification passed: `npm exec vitest run src/js/version-badge.test.ts`, `npm run type-check` (webapp),
  `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 72: Instruction File Cleanup and Clarification ✅ COMPLETE

- Cleaned up wording in `AGENTS.md` for clarity and consistency (progress retention, Maven/NUL wording, folder-ignore
  wording).
- Explicitly documented instruction-source precedence: `README.md` is informational; executable agent instructions are
  in `AGENTS.md`.
- Kept all existing behavioral rules unchanged (`no push/commit`, no worktrees/branches, test requirements,
  German UI text, business rules).
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 71: Persist Authentication Usage Events in Extensible Statistics Table ✅ COMPLETE

- Added new generic usage-events persistence model with table `app_usage_event` via JPA entity
  `src/main/java/com/ande/pubquizzz/database/entities/UsageEvent.java`.
- Stored authentication success events as `AUTH_SUCCESS` with requested username string + timestamp via
  `UsageEventService` and listener integration.
- Wired login success path in `AuthenticationEventListener` to persist usage rows without changing login behavior.
- Added tests for persistence and event flow:
  - `UsageEventPersistenceTest`
  - `UsageEventServiceTest`
  - `AuthenticationEventListenerTest`
  - `AuthenticationUsageEventPersistenceTest`
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 69: Directional Top Navigation on Leaderboards ✅ COMPLETE

- Added a second top navigation row under `&larr; Startseite` on leaderboard pages with directional neighboring links.
- Implemented exact flow requested:
  - `points-leaderboard.html`: right link `Medaillenspiegel &rarr;`
  - `medal-leaderboard.html`: left link `&larr; Punkterangliste` and right link `Durchschnittsrangliste &rarr;`
  - `average-leaderboard.html`: left link `&larr; Medaillenspiegel`
- Kept existing visual style/classes and responsive layout behavior unchanged.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test`.

### Phase 68: `register_user` Switched to Public-Template Layout Style ✅ COMPLETE

- Reworked `src/main/webapp/src/admin/register_user.html` to use the same modern card/container layout style as the
  non-admin/public pages (`bg-gray-50`, centered responsive container, card section blocks).
- Added top contextual link `&larr; Admin Bereich`, favicon, and standardized page title styling consistent with recent
  admin pages using the same template language.
- Kept existing register workflow contract unchanged by preserving all relevant element IDs and actions
  (`username`, `password`, `role`, `registerUserBtn`, `backBtn`, `message`) used by `register_user.ts`.
- Kept UI text in German and aligned input placeholders/buttons with German wording.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 67A: Remove `changed` from UI/API Contract (DB Column Kept for Safe Rollout) ✅ COMPLETE

- Removed visual changed-marker usage from `src/main/webapp/src/js/admin_results.ts` so result points render without
  appended `*` markers.
- Removed `changed` from shared frontend and backend answer DTO contracts:
  `src/main/webapp/src/js/types.ts` and `src/main/java/com/ande/pubquizzz/dto/AnswerScoreDTO.java`.
- Updated backend mapping/serialization to stop exposing `changed` in API responses:
  `src/main/java/com/ande/pubquizzz/mapper/ResultMapper.java` and
  `src/main/java/com/ande/pubquizzz/service/ResultService.java`.
- Updated impacted controller/service tests to remove `changed` setter/assertion expectations while preserving behavior
  coverage (`UserQuizControllerTest`, `UserTeamControllerTest`, `ResultServiceDeleteUpdateTest`,
  `ResultServiceTeamResultsTest`).
- Kept persistence field/DB column unchanged intentionally for safe phased rollout (Phase B will remove entity field +
  DB
  column/migration).
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 66: Same-Date Results Sorted by Higher Total Points First ✅ COMPLETE

- Updated `compareResultsNewestFirst` in `src/main/webapp/src/js/admin_results.ts` so sorting now applies tie-breakers
  in this order: `quizDate` DESC, then `totalPoints` DESC, then `resultsId` DESC.
- Added robust total-points fallback (`undefined`/non-number -> `0`) so ordering remains deterministic.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 65: Full-Width Per-Result Points Mini-Table (No Clipped Q/Gesamt Columns) ✅ COMPLETE

- Refactored `src/main/webapp/src/js/admin_results.ts` result block rendering to keep top-level rows at 3 columns
  (`Team`, `Quiz Datum`, `Aktionen`) and render Q1-Q8/Gesamt in a nested full-width points table below each block.
- Removed mixed 3+9-column row layout pressure so points headers/values no longer compete with top-level column widths.
- Updated `src/main/webapp/src/css/styles.css` with dedicated nested points-table styles (`result-points-*`) including
  full-width layout, compact centered numeric columns, and horizontal overflow handling only inside the points section.
- Updated `src/main/webapp/src/admin/results.html` to remove the forced top-level table min width so desktop layout can
  fit naturally while preserving mobile resilience.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 64: Per-Result Repeated Subheader Row in Admin Results Table ✅ COMPLETE

- Changed `src/main/webapp/src/admin/results.html` to keep only the first header row (`Team`, `Quiz Datum`, `Aktionen`)
  in `thead`.
- Updated `src/main/webapp/src/js/admin_results.ts` rendering so each result block now repeats a local second header row
  (`Q1`-`Q8`, `Gesamt`) directly in `tbody` before the corresponding points row.
- Updated empty-state colspan handling for the new first-level header-only table structure.
- Added subheader row styling in `src/main/webapp/src/css/styles.css` to keep grouped blocks readable and stable.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 63: Fix Grouped Results Table Column Sizing so Q1-Q8 Values Render ✅ COMPLETE

- Fixed missing Q1-Q8 value rendering on `src/main/webapp/src/admin/results.html` by changing
  `.results-table-grouped` table layout from fixed to automatic sizing in `src/main/webapp/src/css/styles.css`.
- Kept grouped two-row entry UX and existing filters/actions unchanged while restoring visible points columns.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 62: Admin Results Two-Row Entry Layout (`Gesamt` with Q1-Q8) + Clear Group Borders ✅ COMPLETE

- Reworked `src/main/webapp/src/admin/results.html` table header and structure so each result renders as two rows:
  summary row (`Team`, `Quiz Datum`, `Aktionen`) plus detail row (`Q1`-`Q8` and `Gesamt`).
- Updated `src/main/webapp/src/js/admin_results.ts` row rendering to output grouped two-row entries while preserving
  existing newest-first sorting, cascading filter behavior, and edit/delete actions.
- Replaced packed compact styling with clearer grouped-row styling in `src/main/webapp/src/css/styles.css` using
  `results-table-grouped` classes and visible top/bottom borders to show both rows belong together.
- Kept mobile horizontal scrolling behavior and desktop readability expectations aligned with requested UX.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 61: Contextual Back-to-Results Navigation + Locked Select Styling on Create/Edit Result ✅ COMPLETE

- Added a second conditional button `Zurück zur Ergebnisliste` on `src/main/webapp/src/admin/create_result.html` that is
  shown only when the page was opened from the results list context.
- Updated `src/main/webapp/src/js/admin_results.ts` edit navigation to include context/query parameters (`from=results`,
  `quizId`, `team`) and updated `src/main/webapp/src/js/create_result.ts` to route back to `results.html` with preserved
  filters.
- Kept the existing `Zurück zum Admin Bereich` button unchanged to preserve direct admin navigation behavior.
- Styled locked quiz/team dropdowns in edit mode with a light-gray disabled appearance via
  `select.locked-select:disabled`
  in `src/main/webapp/src/css/styles.css` and applied the class in create_result edit mode.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 59: Admin Results as Dedicated Page (No Modal) + Visible Quiz Filter ✅ COMPLETE

- Replaced modal-based results listing with dedicated page `src/main/webapp/src/admin/results.html` in the same card
  layout style as the non-admin/public templates.
- Added page script `src/main/webapp/src/js/admin_results.ts` to load, sort (newest first by `quizDate` and tie-break by
  `resultsId`), filter by quiz, and handle edit/delete actions.
- Added visible quiz filter dropdown (`Alle Quizze` + newest-first quiz options), persisted selection in URL query
  parameter (`quizId`), and reloaded results on filter changes.
- Rewired `viewResultsBtn` in `src/main/webapp/src/js/admin_functions.ts` to navigate to `results.html` and removed
  obsolete modal-only results code/state (`viewResults`, result delete/edit modal handlers, stale filter cache field).
- Added new Vite entry `results` in `src/main/webapp/vite.config.ts` for the new admin results page.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 58: Complexity/Duplication Cleanup (Shared HTML + Table Toggle Helpers, Dead Code Removal, Service/Test Simplification) ✅ COMPLETE

- Added shared frontend helper modules `src/main/webapp/src/js/html-utils.ts` and
  `src/main/webapp/src/js/results-table-common.ts`; adopted shared HTML escaping in `quizzes.ts`, `quiz-details.ts`,
  and leaderboard utilities.
- Refactored `quiz.ts` and `team.ts` to reuse shared medal/toggle/badge helpers and switched row detail expansion from
  global inline handlers to delegated event handling (removed global `toggleDetail` exposure).
- Removed unused frontend code and globals: dead team cache + stale add-result function in `admin_functions.ts`, and
  unnecessary `window` exports in `register_user.ts` and `create_quiz.ts`.
- Simplified `ResultService` internals with shared score-comparison helpers, map-based answer updates in
  `updateResult`, removal of unused average-stat field, and inlined one-use result loading/log suffix helpers.
- Reduced test duplication via new `ResultServiceTestData` helper and parameterized duplicate points-leaderboard tests.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 57: Maintainability Refactor (Shared Helpers + Dead Code Cleanup + Validation Dedup) ✅ COMPLETE

- Added shared frontend quiz helper module `src/main/webapp/src/js/quiz-utils.ts` and adopted it in
  `create_result.ts`, `quiz-details.ts`, and `quizzes.ts` for consistent newest-first sorting, finished filtering,
  and display-title behavior.
- Simplified `create_result.ts` question input rendering and create->edit success path without changing UX behavior
  (first save remains on page, switches to edit mode, and locks quiz/team selection).
- Removed unused admin result modal remnants from `admin_functions.ts` (`buildAddResultForm`, `onSaveAddResult`, and
  stale caches) and cleaned the `editResult` signature.
- Consolidated duplicated result answer validation in `ResultService` into a shared internal validator while
  preserving validation rules and exception messages.
- Removed unused repository method `findAverageLeaderboardRaw` from `ResultRepository`.
- Verification passed: `npm run type-check` (webapp), `npm run build` (webapp), and `./mvnw.cmd test` (`BUILD
  SUCCESS`, 206 tests, 0 failures, 0 errors, 0 skipped).

### Phase 55: Remove Deprecated User Endpoints (`/api/is-admin`, `/api/version`) ✅ COMPLETE

- Removed unused mapped endpoints `/api/is-admin` and `/api/version` from `UserController`; kept only
  `/api/bootstrap` with unchanged payload and cache behavior.
- Kept admin-role evaluation as an internal helper method without exposing a dedicated endpoint.
- Updated `UserControllerTest` to remove old endpoint tests and keep bootstrap-focused coverage.
- Verified there are no remaining source references to `/api/is-admin` or `/api/version`.
- Verification passed: `npm run type-check`, `npm run build`, `./mvnw.cmd -Dtest=UserControllerTest test`,
  `./mvnw.cmd test` (`BUILD SUCCESS`, 201 tests, 0 failures).

### Phase 54: Bootstrap Endpoint with 1-Hour HTTP Cache (No Browser Storage) ✅ COMPLETE

- Added `GET /api/bootstrap` in `UserController` returning both `isAdmin` and `version` via new DTO
  `BootstrapResponse`.
- Configured response caching with `Cache-Control: max-age=3600, must-revalidate, private` to use HTTP caching for one
  hour without `sessionStorage`.
- Reworked index bootstrap logic in `index.ts` to remove `sessionStorage` keys and fetch only `/api/bootstrap` for admin
  card visibility and version badge.
- Added controller tests for bootstrap endpoint payload, authentication behavior, and cache header.
- Verification passed: `npm run type-check`, `npm run build`, `./mvnw.cmd -Dtest=UserControllerTest test`,
  `./mvnw.cmd test` (`BUILD SUCCESS`, 205 tests, 0 failures).

### Phase 53: Tighten Unauthenticated Access to Login + Favicon Only ✅ COMPLETE

- Updated `SecurityConfig` to keep only `/favicon.ico` as `permitAll`; all other paths now require authentication unless
  separately constrained by role.
- Updated `SecurityAccessTest` to assert unauthenticated requests to `/assets/**`, `/static/**`, and `/uploads/**`
  redirect to `/login`.
- Kept existing checks that protected API/admin paths redirect unauthenticated users and remain forbidden for non-admin
  authenticated users.
- Verification passed: `./mvnw.cmd test` -> `BUILD SUCCESS` (202 tests, 0 failures, 0 errors, 0 skipped).

### Phase 52: Remove Spring Security Ignore Warnings for Static Paths ✅ COMPLETE

- Removed `WebSecurityCustomizer` ignore configuration from `SecurityConfig` to follow Spring Security guidance and
  eliminate startup warnings from `WebSecurity.performBuild`.
- Kept static/public paths in `HttpSecurity.authorizeHttpRequests(...).permitAll(...)` and added `/static/**` there so
  all previously ignored startup-warning paths remain explicitly permitted.
- Extended `SecurityAccessTest` with a `/static/**` unauthenticated access check (no redirect to `/login`).
- Verification passed after setting `JAVA_HOME` in the shell session:
  - `./mvnw.cmd test` -> `BUILD SUCCESS` (202 tests, 0 failures, 0 errors, 0 skipped)
  - no `WebSecurity.performBuild` warnings found in the Maven test output.

### Phase 50: Create-Quiz Save Flow Switches to Update + No Redirect on Edit Save ✅ COMPLETE

- Changed `POST /admin/create-quiz` to return created `QuizDTO` so frontend can capture `quizId` after first save.
- Updated `create_quiz.ts` save handling so first save in create mode switches page into edit mode, later saves use
  update endpoint, and edit save no longer navigates away.
- Updated `AdminQuizControllerTest` create endpoint tests to validate JSON response payload (`quizId`).
- Verification: `npm run type-check`, `npm run build` passed; `.\mvnw.cmd test` blocked because `JAVA_HOME` is not
  defined correctly in this environment.

### Phase 49: Stable Quiz-Details Header Height (No Creator Jump) ✅ COMPLETE

- Reserved fixed visual space for title + creator subtitle in quiz-details header to prevent layout jump when creator
  text appears.
- Switched creator subtitle toggling from `display` changes to `visibility` changes so layout height remains stable.
- Verification passed: `npm run type-check`, `npm run build`, `mvn.cmd test`.

### Phase 48: Dynamic Quiz-Details Header with Creator ✅ COMPLETE

- Replaced static quiz-details heading with dynamic title handling: default `Quiz ansehen`, selected quiz title when a
  quiz is chosen.
- Added optional smaller subtitle `erstellt von <creator>` when detail payload contains a creator.
- Reset heading and subtitle to default when selection is cleared or detail loading fails.
- Verification passed: `npm run type-check`, `npm run build`, `mvn.cmd test`.

### Phase 47: Optional Quiz Creator (`Urheber`) in Backend + Admin Form ✅ COMPLETE

- Added optional `creator` to quiz domain/API flow (`Quiz`, `CreateQuizRequest`, `QuizDTO`, `QuizDetailDTO`) and
  persisted it in create/full-update service paths.
- Implemented admin create/edit form field labeled `Urheber (optional)` and wired payload + edit prefill in
  `create_quiz.ts`.
- Applied requested behavior where clearing `Urheber` in edit mode stores it as empty (`null`) by sending trimmed empty
  values as `null`.
- Updated unit/controller coverage for creator in service and quiz endpoints.
- Verification passed: `npm run type-check`, `npm run build`, `mvn.cmd test`.

### Phase 46: Informative Admin Controller Call Logging ✅ COMPLETE

- Archived rollout of per-endpoint admin controller call logging with `@Slf4j` alignment and successful verification.

### Phase 45: Session-Cached Admin Visibility on Index ✅ COMPLETE

- Archived index admin-card session-cache behavior for `/api/is-admin` with safe hidden fallback and successful
  verification.

### Phase 42: Session-Cached Version Badge ✅ COMPLETE

- Archived index version badge session-cache behavior with fallback fetch (`cache: 'no-store'`) and successful
  verification.

### Phase 41: Smoother Page-to-Page Transitions ✅ COMPLETE

- Archived global scrollbar-gutter/body fade transitions and index vertical spacing normalization with shared page
  transition module rollout and verification.

### Phase 40: Public Desktop Width Consistency (`sm:max-w-3xl`) ✅ COMPLETE

- Archived desktop container width standardization to `sm:max-w-3xl` with verification.

### Phase 39: Archive Format Alignment ✅ COMPLETE

- Reworked archive structure to match `progress.md` style with concise, phase-based sections.

### Phase 38: Detailed History Migration ✅ COMPLETE

- Archived removed detailed history from `progress.md` into this file.

### Phase 34: Quiz-Details Iterative Enhancements (Archived Follow-up Stream) ✅ COMPLETE

- Consolidated the prior Phase 34 follow-up stream (UI reveal behavior, title derivation, modal/actions, and repeated
  verification) into one archived phase summary.

### Phase 33: Team Ranking Table Refinements ✅ COMPLETE

- Archived Team table split, medal rank display, service/DTO fixture fixes, and successful verification.

### Phase 32: Additional Overall Leaderboards + Follow-up Refinements ✅ COMPLETE

- Archived medals/average leaderboard implementation plus endpoint cleanup, tie-rule/ranking refinements, UI updates,
  and repeated full verification.

### Phase 31: Quizzes Sorted by `pubDate` DESC ✅ COMPLETE

- Archived frontend sorting update for quiz listing (newest first) with verification.

### Phase 30: Legacy Backup Schema Compatibility ✅ COMPLETE

- Archived compatibility fixes for legacy restore (`question.answer_image_url`, `quiz_document`) with regression
  coverage.

### Phase 29: Backup/Restore FK Fix for `quiz_document` ✅ COMPLETE

- Archived foreign-key restore order and backup table coverage fix.

### Phase 28: Image Answers for Questions 5-8 ✅ COMPLETE

- Archived support for text/image answers in questions 5-8 across backend, frontend, and tests.

### Phase 24: Winner Column on Quiz Archive Page ✅ COMPLETE

- Archived winner column addition for the quiz archive page.

### Phase 22: Orphaned Image Cleanup ✅ COMPLETE

- Archived fix for orphaned image file handling.

### Phase 21: `hint_text` NOT NULL / Flyway Removal Fix ✅ COMPLETE

- Archived schema/data fix tied to `hint_text` nullability and Flyway removal.

### Phase 20: Admin Mobile Responsiveness ✅ COMPLETE

- Archived admin section mobile-friendly improvements.

### Phase 19: Quiz Archive Page ✅ COMPLETE

- Archived implementation of the quiz archive page.

### Phase 18: Team Detail Page ✅ COMPLETE

- Archived implementation of team detail view.

### Phase 17: Quiz Draft Saving + Finished Indicator ✅ COMPLETE

- Archived quiz draft persistence and finished-state indicator.

### Phase 16: Backup/Restore ✅ COMPLETE

- Archived initial backup/restore implementation.

### Phase 15: Two Hint Images (`imageUrlAtStart` + `imageUrlAsHint`) ✅ COMPLETE

- Archived dual hint-image support for quiz questions.

### Phase 14: Optional Quiz Title Field ✅ COMPLETE

- Archived optional title field support for quizzes.

### Phase 13: Quiz Delete FK Violation + Confirmation ✅ COMPLETE

- Archived quiz delete FK violation fix and danger confirmation flow.

### Phase 12: Team Delete FK Violation + Confirmation ✅ COMPLETE

- Archived team delete FK violation fix and danger confirmation flow.

### Phase 11: Rename Team + Edit/Delete Result ✅ COMPLETE

- Archived team renaming and result edit/delete improvements in admin.

### Phase 10: Max 5 Points Per Question ✅ COMPLETE

- Archived enforcement of per-question 5-point maximum.

### Phase 9: BigIntegrationTest DB Seeder ✅ COMPLETE

- Archived manual DB seeder setup for integration testing.

### Phase 8: In-Memory H2 for Tests ✅ COMPLETE

- Archived migration of tests to in-memory H2 setup.

### Phase 7: Remove Export/Leaderboard from Admin Panel ✅ COMPLETE

- Archived admin panel cleanup removing export/leaderboard entries.

### Phase 6: Style Unification (Less Color) ✅ COMPLETE

- Archived UI style harmonization toward a less colorful theme.

### Phase 5: User All-Time Leaderboard ✅ COMPLETE

- Archived user-facing all-time leaderboard implementation.

### Phase 4: Refactoring (7-PR Plan) ✅ COMPLETE

- Archived broad refactoring phase tracked through the original 7-PR plan.

### Phase 3: Test Fixes ✅ COMPLETE

- Archived baseline test stabilization work.

### Phase 2: Full Backend Refactoring ✅ COMPLETE

- Archived full backend refactor milestone.

### Phase 1: TypeScript/Tailwind/Vite Migration ✅ COMPLETE

- Archived frontend migration to TypeScript, Tailwind CSS, and Vite.

Note: Phase numbering reflects original historical labels where applicable.

# Archived Progress

### Top 10 Desktop Width Alignment

- [x] Changed the Top 10 results desktop container from `sm:max-w-4xl` to `sm:max-w-3xl`, matching the other leaderboard
  pages.
- [x] Made all leaderboard and quiz-result tables fit mobile viewports through fixed-width layouts, compact columns,
  wrapped team names, and responsive column rebalancing.
- [x] Replaced shared result-detail text toggles with compact accessible glyph controls and aligned mobile typography
  across result pages.
- [x] Removed the unused quiz rank from the Top 10 UI, API, calculation, and tests.
- [x] Ran the full frontend and Maven verification suite after the changes.
- Blockers: none.

# Archived Progress

## Dependency Maintenance: Vite and Security Patch

- Updated Vite from 8.3.4 to 8.3.5 and regenerated the npm lockfile.
- Applied the audited `follow-redirects` 1.16.1 security patch; `npm audit` reported zero vulnerabilities.
- Maven verification passed: production frontend build, TypeScript check, 22-file/97-test Vitest suite, and 333 backend
  unit and integration tests.

## Reproducible Frontend Build

- Retained npm install for reliable local Maven builds after npm ci encountered a Windows file lock.
- Added the existing frontend TypeScript check to Maven verification.
- Full Maven verification passed with the TypeScript check, 333 backend tests, and 22 frontend files / 97 tests.

## Dependency Maintenance

- Audited direct Maven and npm dependencies and updated the managed Node, frontend, and Jackson dependencies.
- Frontend type check, tests, production build, Maven verification, and npm audit passed.

## Punkte-Rangliste Mobile Columns

- Reduced mobile Punkte and Teiln. column widths while retaining desktop widths.
- Full frontend and Maven verification passed.

## Quiz Title Link Weight

- Applied `font-medium` to Top 10 and team-detail quiz title links with regression coverage.
- Full frontend and Maven verification passed.
