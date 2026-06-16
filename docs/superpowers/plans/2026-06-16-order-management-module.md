# Order Management Module Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build the order management module with a real backend paginated API and a Vue + Element Plus frontend page that never uses mock data.

**Architecture:** Add a read-only Spring Boot order module with DTO, VO, service, controller, MyBatis mapper interface, and Mapper XML. Refactor the frontend into a router-based app shell and add an order management page backed by `/api/orders/page`.

**Tech Stack:** Spring Boot 3.x, MyBatis XML, MySQL 8, Vue 3, Vite, Vue Router, Element Plus, Axios, JUnit 5, MockMvc.

---

### Task 1: Backend Order Contract

**Files:**
- Create: `src/test/java/com/example/test_platform/order/service/OrderServiceTest.java`
- Create: `src/test/java/com/example/test_platform/order/controller/OrderControllerTest.java`
- Create: `src/main/java/com/example/test_platform/common/page/PageResult.java`
- Create: `src/main/java/com/example/test_platform/order/dto/OrderPageQuery.java`
- Create: `src/main/java/com/example/test_platform/order/vo/OrderListItemVO.java`
- Create: `src/main/java/com/example/test_platform/order/mapper/OrderMapper.java`
- Create: `src/main/java/com/example/test_platform/order/service/OrderService.java`
- Create: `src/main/java/com/example/test_platform/order/controller/OrderController.java`
- Create: `src/main/resources/mapper/order/OrderMapper.xml`

- [ ] Write service tests for default pagination and empty database values.
- [ ] Write controller tests for `GET /api/orders/page` returning `Result<PageResult<OrderListItemVO>>`.
- [ ] Run targeted tests and verify red failure.
- [ ] Implement common page result and order backend module.
- [ ] Run targeted tests and verify green success.

### Task 2: Standalone SQL

**Files:**
- Create: `sql/03_order_management_queries.sql`

- [ ] Add the order count and page query SQL separately.
- [ ] Keep SQL read-only and do not insert seed data.

### Task 3: Frontend Order Management Page

**Files:**
- Modify: `frontend/package.json`
- Modify: `frontend/src/main.js`
- Modify: `frontend/src/App.vue`
- Modify: `frontend/src/components/AppShell.vue`
- Modify: `frontend/src/views/DashboardView.vue`
- Modify: `frontend/src/style.css`
- Create: `frontend/src/router/index.js`
- Create: `frontend/src/api/order.js`
- Create: `frontend/src/components/PageToolbar.vue`
- Create: `frontend/src/views/OrderManageView.vue`

- [ ] Add Vue Router dependency and register routes.
- [ ] Refactor app shell so navigation highlights the active route.
- [ ] Add order API client for `/api/orders/page`.
- [ ] Build order filters, table, loading, empty state, pagination, and refresh.
- [ ] Use only backend response data and empty defaults.

### Task 4: Verification

**Files:**
- All changed files

- [ ] Run `cmd.exe /c mvnw.cmd "-Dtest=OrderServiceTest,OrderControllerTest" test`.
- [ ] Run `cmd.exe /c mvnw.cmd test`.
- [ ] Run `npm install` in `frontend`.
- [ ] Run `npm run build` in `frontend`.
- [ ] Verify `/api/orders/page` returns an empty page from the real database when no orders exist.
