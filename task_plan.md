# Project 02: Selenium Framework Ricepot - Task Plan

## Phase 0: Discovery & Setup [/]
- [ ] Answer discovery questions and finalize parameters.
- [ ] Approve Technical Blueprint.

## Phase 1: Framework Architecture [ ]
- [ ] Initialize Maven project structure.
- [ ] Configure `pom.xml` with dependencies (Selenium, TestNG, WebDriverManager).
- [ ] Set up BaseTest class for setup/teardown logic.

## Phase 2: Page Object Development [ ]
- [ ] Create `LoginPage` POM class using Xpath and PageFactory.
- [ ] Implement reusable action methods with exception handling.

## Phase 3: Test Script Implementation [ ]
- [ ] Develop `ValidLoginTest` script.
- [ ] Develop `InvalidLoginTest` script.
- [ ] Implement TestNG annotations and assertions.

## Phase 4: Verification & Refinement [ ]
- [ ] Run scripts to verify zero-failure execution.
- [ ] Perform code cleanup (ensure no comments/bad practices).

---

# Technical Blueprint: Selenium Java Enterprise Framework

## 1. Project Structure (Maven)
```text
Project_02_SeleniumFramework_Ricepot/
├── src/
│   ├── main/java/
│   │   └── com/salesforce/automation/
│   │       ├── pages/           # Page Object Classes
│   │       │   └── LoginPage.java
│   │       └── utils/           # Framework Utilities (explicit waits)
│   └── test/java/
│       └── com/salesforce/automation/
│           ├── base/           # Base Test (lifecycle management)
│           │   └── BaseTest.java
│           └── tests/          # Functional Test Scripts
│               ├── ValidLoginTest.java
│               └── InvalidLoginTest.java
├── pom.xml                     # Maven Dependencies & Compiler Plugin
└── testng.xml                  # Test Execution Suite Configuration
```

## 2. Framework Components

### POM (Page Object Model)
- **LoginPage.java**: Uses `PageFactory`. All locators MUST use `@FindBy(xpath = "...")`. No other selector types allowed. Reusable action methods with `try-catch` blocks.

### BaseTest
- **Setup**: Initializes `ChromeDriver` using `WebDriverManager`. Sets implicit waits and page load timeouts.
- **Teardown**: Properly quits the driver session.

### Test Scripts
- **ValidLoginTest.java**: `@Test` for successful login.
- **InvalidLoginTest.java**: `@Test` for failed login using credentials `jant@gmail` / `jan123`.
- **Validation**: Uses TestNG `Assert` for expected results.

## 3. Implementation Rules
- No CSS selectors.
- No `Thread.sleep`. Use `WebDriverWait`.
- Zero comments in the code.
- Java 21 features where applicable.
