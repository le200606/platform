# Shop Product Nested Module Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build shop management as the primary module and product management as a nested shop-level workflow.

**Architecture:** Add `shop` backend APIs for shop list/detail and nested product CRUD APIs under `/api/shops/{shopId}`. The frontend routes `/shops` to shop management and `/shops/:shopId/products` to product management for the selected shop, keeping order and dashboard modules unchanged.

**Tech Stack:** Spring Boot 3.x, MyBatis XML, MySQL 8, Vue 3, Vite, Element Plus, Axios, Vue Router.

---

### Task 1: Backend RED Tests

**Files:**
- Create: `src/test/java/com/example/test_platform/shop/service/ShopServiceTest.java`
- Create: `src/test/java/com/example/test_platform/shop/controller/ShopControllerTest.java`
- Create: `src/test/java/com/example/test_platform/product/service/ShopProductServiceTest.java`
- Create: `src/test/java/com/example/test_platform/product/controller/ShopProductControllerTest.java`

- [ ] **Step 1: Write failing service tests**

Cover empty shop pagination, selected shop detail, product pagination scoped by shop, product create/update/status/delete service calls, and category options.

- [ ] **Step 2: Write failing controller tests**

Cover `GET /api/shops/page`, `GET /api/shops/{id}`, `GET /api/shops/{shopId}/products/page`, `POST /api/shops/{shopId}/products`, `PUT /api/shops/{shopId}/products/{productId}`, `PATCH /api/shops/{shopId}/products/{productId}/status`, `DELETE /api/shops/{shopId}/products/{productId}`, and `GET /api/shops/{shopId}/categories`.

- [ ] **Step 3: Verify RED**

Run: `cmd.exe /c mvnw.cmd "-Dtest=ShopServiceTest,ShopControllerTest,ShopProductServiceTest,ShopProductControllerTest" test`

Expected: compilation fails because `shop` and `product` module classes do not exist.

### Task 2: Shop Backend

**Files:**
- Create: `src/main/java/com/example/test_platform/shop/dto/ShopPageQuery.java`
- Create: `src/main/java/com/example/test_platform/shop/vo/ShopListItemVO.java`
- Create: `src/main/java/com/example/test_platform/shop/vo/ShopDetailVO.java`
- Create: `src/main/java/com/example/test_platform/shop/mapper/ShopMapper.java`
- Create: `src/main/java/com/example/test_platform/shop/service/ShopService.java`
- Create: `src/main/java/com/example/test_platform/shop/controller/ShopController.java`
- Create: `src/main/resources/mapper/shop/ShopMapper.xml`

- [ ] **Step 1: Implement shop query DTO**

Include `pageNum`, `pageSize`, `shopName`, `status`, `businessStatus`, and computed `offset`; normalize page size to 1-50.

- [ ] **Step 2: Implement shop list/detail mapper and XML**

Read `t_shop`, left join `t_merchant`, filter by `deleted = 0`, and return product/category counts with subqueries.

- [ ] **Step 3: Implement shop service and controller**

Return `Result<PageResult<ShopListItemVO>>` and `Result<ShopDetailVO>`.

### Task 3: Nested Product Backend

**Files:**
- Create: `src/main/java/com/example/test_platform/product/dto/ProductPageQuery.java`
- Create: `src/main/java/com/example/test_platform/product/dto/ProductSaveRequest.java`
- Create: `src/main/java/com/example/test_platform/product/dto/ProductStatusRequest.java`
- Create: `src/main/java/com/example/test_platform/product/vo/ProductListItemVO.java`
- Create: `src/main/java/com/example/test_platform/product/vo/ProductDetailVO.java`
- Create: `src/main/java/com/example/test_platform/product/vo/ProductCategoryOptionVO.java`
- Create: `src/main/java/com/example/test_platform/product/mapper/ShopProductMapper.java`
- Create: `src/main/java/com/example/test_platform/product/service/ShopProductService.java`
- Create: `src/main/java/com/example/test_platform/product/controller/ShopProductController.java`
- Create: `src/main/resources/mapper/product/ShopProductMapper.xml`

- [ ] **Step 1: Implement product DTOs**

Use nested shop scope from the path and request body fields `categoryId`, `productName`, `image`, `description`, `price`, `stock`, `status`.

- [ ] **Step 2: Implement product mapper and XML**

Read and mutate `t_product` only when `shop_id = #{shopId}` and `deleted = 0`.

- [ ] **Step 3: Implement product service validation**

Verify shop exists before product operations, verify category belongs to the shop for create/update, and throw `BusinessException` on invalid references.

- [ ] **Step 4: Implement nested product controller**

Expose product APIs under `/api/shops/{shopId}/products` plus `/api/shops/{shopId}/categories`.

### Task 4: SQL Output

**Files:**
- Create: `sql/04_shop_product_management_queries.sql`

- [ ] **Step 1: Output standalone shop/product SQL**

Include read-only shop list/detail queries, product list/detail queries, category option query, and commented mutation templates for insert/update/status/delete.

### Task 5: Frontend

**Files:**
- Create: `frontend/src/api/shop.js`
- Create: `frontend/src/api/shopProduct.js`
- Create: `frontend/src/views/ShopManageView.vue`
- Create: `frontend/src/views/ShopProductManageView.vue`
- Modify: `frontend/src/router/index.js`
- Modify: `frontend/src/components/AppShell.vue`
- Modify: `frontend/src/style.css`

- [ ] **Step 1: Add API clients**

Map Axios calls to the new backend endpoints without mock data.

- [ ] **Step 2: Add shop list page**

Show filters, empty state, pagination, and `管理商品` navigation.

- [ ] **Step 3: Add nested product page**

Show selected shop summary, category/product filters, product table, create/edit drawer, status switch, and delete confirmation.

- [ ] **Step 4: Update navigation**

Make shop management the main entry and remove product as a primary nav item.

### Task 6: Verification

**Files:**
- Existing test/build files.

- [ ] **Step 1: Run backend tests**

Run: `cmd.exe /c mvnw.cmd test`

Expected: all tests pass.

- [ ] **Step 2: Run frontend build**

Run: `npm.cmd run build` in `frontend`.

Expected: Vite build exits 0.

- [ ] **Step 3: Execute SQL file**

Run: `cmd.exe /c "mysql -hlocalhost -P3306 -uroot -p123456 platform < sql\04_shop_product_management_queries.sql"`

Expected: SQL executes against empty data and returns zero-row/zero-count results.

- [ ] **Step 4: Runtime verify on 8080**

Start backend on port 8080, request shop and nested product endpoints, then stop the process and confirm `8080` is not listening.
