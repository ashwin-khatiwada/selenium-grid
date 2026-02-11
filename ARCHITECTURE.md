# 🏛️ Framework Architecture

## High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    Test Execution Layer                      │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │ LoginTests   │  │DashboardTests│  │  PIMTests    │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
│           │                 │                 │              │
│           └─────────────────┴─────────────────┘              │
│                          │                                   │
└──────────────────────────┼───────────────────────────────────┘
                           │
┌──────────────────────────┼───────────────────────────────────┐
│                   Base Test Layer                            │
│              ┌────────────▼────────────┐                     │
│              │      BaseTest.java      │                     │
│              │  - setUp()              │                     │
│              │  - tearDown()           │                     │
│              │  - getDriver()          │                     │
│              └────────────┬────────────┘                     │
└───────────────────────────┼──────────────────────────────────┘
                            │
┌───────────────────────────┼──────────────────────────────────┐
│                   Page Object Layer                          │
│   ┌────────────┐  ┌──────────────┐  ┌──────────────┐       │
│   │ LoginPage  │  │DashboardPage │  │   PIMPage    │       │
│   └────────────┘  └──────────────┘  └──────────────┘       │
│            │              │                  │               │
│            └──────────────┴──────────────────┘               │
│                          │                                   │
│              ┌───────────▼───────────┐                       │
│              │    BasePage.java      │                       │
│              │  - click()            │                       │
│              │  - sendKeys()         │                       │
│              │  - getText()          │                       │
│              └───────────┬───────────┘                       │
└──────────────────────────┼───────────────────────────────────┘
                           │
┌──────────────────────────┼───────────────────────────────────┐
│                  Core Framework Layer                         │
│                                                               │
│  ┌────────────────┐  ┌─────────────────┐  ┌──────────────┐ │
│  │ DriverManager  │  │  ConfigReader   │  │TestListener  │ │
│  │ - getDriver()  │  │  - properties   │  │- onTestStart │ │
│  │ - setDriver()  │  │  - methods      │  │- onTestFail  │ │
│  │ - quitDriver() │  │                 │  │- onTestPass  │ │
│  └───────┬────────┘  └─────────────────┘  └──────────────┘ │
│          │                                                   │
│          └──────────┬─────────────────────┬────────────────┐│
│                     │                     │                ││
│         ┌───────────▼──────┐  ┌──────────▼──────────┐    ││
│         │  LocalDriver     │  │  RemoteDriver       │    ││
│         │  - Chrome        │  │  - Selenium Grid    │    ││
│         │  - Firefox       │  │  - Hub: 4444        │    ││
│         │  - Edge          │  │  - Nodes: 3         │    ││
│         └──────────────────┘  └─────────────────────┘    ││
└───────────────────────────────────────────────────────────────┘
                           │
┌──────────────────────────┼───────────────────────────────────┐
│              Selenium Grid Infrastructure                     │
│                                                               │
│              ┌───────────▼───────────┐                       │
│              │    Selenium Hub       │                       │
│              │   (Port 4444)         │                       │
│              └───────────┬───────────┘                       │
│                          │                                   │
│      ┌───────────────────┼───────────────────┐              │
│      │                   │                   │              │
│  ┌───▼────┐         ┌────▼────┐        ┌────▼────┐         │
│  │ Chrome │         │Firefox  │        │  Edge   │         │
│  │  Node  │         │  Node   │        │  Node   │         │
│  └────────┘         └─────────┘        └─────────┘         │
│                                                              │
└──────────────────────────────────────────────────────────────┘
                           │
┌──────────────────────────┼───────────────────────────────────┐
│                  Reporting Layer                              │
│                                                               │
│  ┌────────────────┐              ┌──────────────────┐       │
│  │ ExtentReports  │              │ Allure Reports   │       │
│  │ - HTML Report  │              │ - Interactive    │       │
│  │ - Screenshots  │              │ - Trends         │       │
│  │ - Logs         │              │ - History        │       │
│  └────────────────┘              └──────────────────┘       │
└───────────────────────────────────────────────────────────────┘
```

## Test Execution Flow

```
1. TestNG Suite (testng.xml)
        ↓
2. TestListener.onStart()
        ↓
3. ExtentReport Initialization
        ↓
4. BaseTest.setUp()
        ↓
5. DriverManager.setDriver(browser)
        ↓
6. Check grid.enabled in config
        ↓
    ┌───────────────┴──────────────┐
    │                              │
7a. Local Driver              7b. Remote Driver
    (WebDriverManager)            (Selenium Grid)
    │                              │
    └───────────────┬──────────────┘
                    ↓
8. Navigate to app.url
        ↓
9. Test Execution (Page Objects)
        ↓
10. Assertions & Validations
        ↓
11. Screenshot on Failure
        ↓
12. TestListener.onFinish()
        ↓
13. Generate Reports
```

## Component Interactions

```
┌──────────────────────────────────────────────────────────────┐
│                      Test Class                              │
│  - @Test methods                                             │
│  - Calls Page Object methods                                 │
└────────────────────┬─────────────────────────────────────────┘
                     │
                     ▼
┌──────────────────────────────────────────────────────────────┐
│                    Page Object                               │
│  - WebElement locators (@FindBy)                             │
│  - Business logic methods                                    │
│  - Returns Page Objects (Fluent interface)                   │
└────────────────────┬─────────────────────────────────────────┘
                     │
                     ▼
┌──────────────────────────────────────────────────────────────┐
│                    Base Page                                 │
│  - Common methods (click, sendKeys, getText)                 │
│  - WebDriverWait management                                  │
│  - PageFactory initialization                                │
└────────────────────┬─────────────────────────────────────────┘
                     │
                     ▼
┌──────────────────────────────────────────────────────────────┐
│                  Driver Manager                              │
│  - ThreadLocal<WebDriver>                                    │
│  - Browser initialization                                    │
│  - Grid vs Local decision                                    │
└──────────────────────────────────────────────────────────────┘
```

## Parallel Execution Model

```
TestNG Suite (thread-count=3)
    │
    ├─── Thread 1 (Chrome)
    │       │
    │       ├── LoginTests (5 tests)
    │       ├── DashboardTests (7 tests)
    │       └── PIMTests (5 tests)
    │
    ├─── Thread 2 (Firefox)
    │       │
    │       ├── LoginTests (5 tests)
    │       ├── DashboardTests (7 tests)
    │       └── PIMTests (5 tests)
    │
    └─── Thread 3 (Edge)
            │
            ├── LoginTests (5 tests)
            ├── DashboardTests (7 tests)
            └── PIMTests (5 tests)

Total: 51 tests running in parallel
```

## Data Flow Diagram

```
┌──────────────┐
│config.properties│
└───────┬────────┘
        │
        ▼
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│ConfigReader  │────▶│DriverManager │────▶│  WebDriver   │
└──────────────┘     └──────────────┘     └──────┬───────┘
                                                  │
                                                  ▼
                                          ┌──────────────┐
                                          │   Browser    │
                                          │  (Chrome/    │
                                          │   Firefox/   │
                                          │   Edge)      │
                                          └──────┬───────┘
                                                 │
                                                 ▼
                                          ┌──────────────┐
                                          │  OrangeHRM   │
                                          │  Application │
                                          └──────┬───────┘
                                                 │
                                                 ▼
                                          ┌──────────────┐
                                          │Test Results  │
                                          └──────┬───────┘
                                                 │
                     ┌───────────────────────────┼────────────────────┐
                     │                           │                    │
                     ▼                           ▼                    ▼
              ┌─────────────┐           ┌──────────────┐     ┌──────────────┐
              │ExtentReport │           │AllureReport  │     │  Logs        │
              └─────────────┘           └──────────────┘     └──────────────┘
```

## Key Design Patterns

### 1. Page Object Model (POM)
```
LoginPage.java
    ↓
Contains:
- Locators (@FindBy)
- Page methods (login(), enterUsername())
- Returns Page Objects
```

### 2. Singleton Pattern
```
DriverManager
    ↓
ThreadLocal<WebDriver>
    ↓
One driver instance per thread
```

### 3. Factory Pattern
```
DriverManager.createDriver()
    ↓
switch(browser) {
    case "chrome" → ChromeDriver
    case "firefox" → FirefoxDriver
    case "edge" → EdgeDriver
}
```

### 4. Builder Pattern
```
ChromeOptions options = new ChromeOptions();
options.addArguments("--headless");
options.addArguments("--disable-notifications");
```

### 5. Fluent Interface
```
loginPage
    .enterUsername("Admin")
    .enterPassword("admin123")
    .clickLogin();
```

## CI/CD Integration Points

```
┌──────────────┐
│  Git Push    │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│ GitHub       │
│ Actions /    │
│ Jenkins      │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│ Start Docker │
│ Compose Grid │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│  mvn clean   │
│  test        │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│  Generate    │
│  Reports     │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│  Publish     │
│  Artifacts   │
└──────────────┘
```

## Technology Stack Summary

| Layer | Technology | Purpose |
|-------|-----------|---------|
| Test Framework | TestNG 7.10.2 | Test execution & management |
| Automation | Selenium 4.27.0 | Browser automation |
| Grid | Selenium Grid 4.27.0 | Parallel execution |
| Design Pattern | Page Object Model | Code organization |
| Configuration | Owner 1.0.12 | Property management |
| Reporting | ExtentReports 5.1.2 | HTML reports |
| Reporting | Allure 2.29.0 | Interactive reports |
| Logging | Log4j2 2.24.3 | Logging |
| Data Generation | JavaFaker 1.0.2 | Test data |
| Build Tool | Maven 3.x | Build & dependency management |
| Containerization | Docker | Grid infrastructure |
