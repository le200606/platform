# Foundation Framework Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build the backend foundation module for the takeaway order platform without adding business modules.

**Architecture:** Keep the existing Spring Boot project at the repository root. Add common response, exception, MyBatis, and health-check infrastructure under `com.example.test_platform.common`, and keep database SQL in standalone files under `sql/`.

**Tech Stack:** Java 17, Spring Boot 3.x, MyBatis, MySQL 8, JUnit 5, MockMvc.

---

### Task 1: Framework Behavior Tests

**Files:**
- Create: `src/test/java/com/example/test_platform/common/result/ResultTest.java`
- Create: `src/test/java/com/example/test_platform/common/exception/GlobalExceptionHandlerTest.java`

- [ ] **Step 1: Write failing tests for `Result<T>` success and failure factories.**
- [ ] **Step 2: Write failing MockMvc tests for business and system exception JSON responses.**
- [ ] **Step 3: Run targeted tests and verify they fail because framework classes do not exist yet.**

### Task 2: Common Response and Exception Framework

**Files:**
- Create: `src/main/java/com/example/test_platform/common/result/Result.java`
- Create: `src/main/java/com/example/test_platform/common/result/ResultCode.java`
- Create: `src/main/java/com/example/test_platform/common/exception/BusinessException.java`
- Create: `src/main/java/com/example/test_platform/common/exception/GlobalExceptionHandler.java`
- Create: `src/main/java/com/example/test_platform/common/controller/HealthController.java`

- [ ] **Step 1: Implement `ResultCode` with platform response codes.**
- [ ] **Step 2: Implement immutable-style `Result<T>` factory methods.**
- [ ] **Step 3: Implement `BusinessException`.**
- [ ] **Step 4: Implement `GlobalExceptionHandler` returning `Result<T>`.**
- [ ] **Step 5: Add `/api/health` endpoint returning `Result<String>`.**

### Task 3: MyBatis and Runtime Configuration

**Files:**
- Modify: `pom.xml`
- Modify: `src/main/resources/application.properties`
- Create: `src/main/java/com/example/test_platform/common/config/MyBatisConfig.java`
- Create: `src/main/java/com/example/test_platform/common/mapper/SystemMapper.java`
- Create: `src/main/resources/mapper/common/SystemMapper.xml`

- [ ] **Step 1: Align Spring Boot to 3.x and add MyBatis dependencies.**
- [ ] **Step 2: Configure MySQL datasource and mapper XML locations.**
- [ ] **Step 3: Add mapper scanning configuration.**
- [ ] **Step 4: Add XML-backed `SystemMapper` as the base mapper example.**

### Task 4: Standalone SQL

**Files:**
- Create: `sql/01_schema.sql`

- [ ] **Step 1: Create database `platform` if absent.**
- [ ] **Step 2: Create user, address, merchant, shop, product, cart, order, payment, and delivery tables.**
- [ ] **Step 3: Add indexes and foreign-key friendly columns for core relations.**

### Task 5: Verification

**Files:**
- All changed files

- [ ] **Step 1: Run targeted framework tests.**
- [ ] **Step 2: Run full Maven test suite.**
- [ ] **Step 3: Report exact verification output and any environment blockers.**
