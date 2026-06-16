# Dashboard Frontend Backend Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build the dashboard frontend and connect it to real backend endpoints without mock or seed data.

**Architecture:** Add a Spring Boot dashboard module with XML-backed MyBatis queries that return empty/zero values from the real database. Replace the Vite starter screen with a Vue 3 + Element Plus operations dashboard that calls `/api/health` and `/api/dashboard/overview` through a Vite `/api` proxy.

**Tech Stack:** Vue 3, Vite, Element Plus, Axios, Spring Boot 3.x, MyBatis XML, MySQL 8, JUnit 5, MockMvc.

---

### Task 1: Backend Dashboard Contract

**Files:**
- Create: `src/test/java/com/example/test_platform/dashboard/service/DashboardServiceTest.java`
- Create: `src/test/java/com/example/test_platform/dashboard/controller/DashboardControllerTest.java`
- Create: `src/main/java/com/example/test_platform/dashboard/vo/DashboardOverviewVO.java`
- Create: `src/main/java/com/example/test_platform/dashboard/vo/RecentOrderVO.java`
- Create: `src/main/java/com/example/test_platform/dashboard/mapper/DashboardMapper.java`
- Create: `src/main/java/com/example/test_platform/dashboard/service/DashboardService.java`
- Create: `src/main/java/com/example/test_platform/dashboard/controller/DashboardController.java`
- Create: `src/main/resources/mapper/dashboard/DashboardMapper.xml`

- [ ] Write service tests proving null mapper results become zero totals and empty recent orders.
- [ ] Write controller tests proving `/api/dashboard/overview` returns `Result<DashboardOverviewVO>`.
- [ ] Run targeted tests and verify red failure.
- [ ] Implement VO, mapper, service, controller, and XML queries.
- [ ] Run targeted tests and verify green success.

### Task 2: Standalone Dashboard SQL

**Files:**
- Create: `sql/02_dashboard_queries.sql`

- [ ] Add the dashboard count, revenue, and recent-order SQL separately from Java code.
- [ ] Keep SQL read-only and do not insert seed data.

### Task 3: Frontend App Shell and API Wiring

**Files:**
- Modify: `frontend/package.json`
- Modify: `frontend/vite.config.js`
- Modify: `frontend/src/main.js`
- Replace: `frontend/src/App.vue`
- Replace: `frontend/src/style.css`
- Create: `frontend/src/api/request.js`
- Create: `frontend/src/api/health.js`
- Create: `frontend/src/api/dashboard.js`
- Create: `frontend/src/components/AppShell.vue`
- Create: `frontend/src/components/StatCard.vue`
- Create: `frontend/src/components/EmptyState.vue`
- Create: `frontend/src/views/DashboardView.vue`

- [ ] Add Element Plus, icons, and Axios dependencies.
- [ ] Configure Vite `/api` proxy to `http://localhost:8080`.
- [ ] Register Element Plus and render dashboard shell.
- [ ] Build the dashboard with real API loading, error, empty, and refresh states.
- [ ] Use no frontend mock data; all displayed values come from backend responses or safe empty defaults.

### Task 4: Verification

**Files:**
- All changed files

- [ ] Run `cmd.exe /c mvnw.cmd "-Dtest=DashboardServiceTest,DashboardControllerTest" test`.
- [ ] Run `cmd.exe /c mvnw.cmd test`.
- [ ] Run `npm install` in `frontend`.
- [ ] Run `npm run build` in `frontend`.
- [ ] If possible, start backend and frontend dev servers and verify the UI in browser.
