# OrangeHRM Selenium Grid Test Automation Framework

A comprehensive test automation framework for OrangeHRM using Selenium Grid with multi-browser support, parallel execution, and advanced reporting.

## 🏗️ Project Structure

```
SeleniumGridTest/
├── src/
│   ├── main/
│   │   ├── java/com/grid/
│   │   │   ├── config/          # Configuration management
│   │   │   │   └── ConfigReader.java
│   │   │   ├── driver/          # WebDriver management
│   │   │   │   └── DriverManager.java
│   │   │   ├── listeners/       # TestNG listeners
│   │   │   │   ├── TestListener.java
│   │   │   │   └── RetryListener.java
│   │   │   ├── pages/           # Page Object Model
│   │   │   │   ├── BasePage.java
│   │   │   │   ├── LoginPage.java
│   │   │   │   ├── DashboardPage.java
│   │   │   │   └── PIMPage.java
│   │   │   ├── reports/         # Report management
│   │   │   │   └── ExtentReportManager.java
│   │   │   └── utils/           # Utility classes
│   │   │       ├── ScreenshotUtils.java
│   │   │       └── TestDataGenerator.java
│   │   └── resources/
│   │       ├── config.properties
│   │       └── log4j2.xml
│   └── test/
│       ├── java/com/grid/
│       │   ├── base/            # Base test classes
│       │   │   └── BaseTest.java
│       │   └── tests/           # Test cases
│       │       ├── LoginTests.java
│       │       ├── DashboardTests.java
│       │       └── PIMTests.java
│       └── resources/
│           ├── testdata/        # Test data files
│           └── suites/          # TestNG suite files
├── pom.xml
├── testng.xml
├── testng-single-browser.xml
├── testng-smoke.xml
├── docker-compose.yml
├── run-tests.bat
├── run-tests.sh
└── README.md
```

## ✨ Features

- ✅ **OrangeHRM Test Coverage** - Login, Dashboard, PIM modules
- ✅ **Page Object Model** - Clean and maintainable code structure
- ✅ **Selenium Grid Support** - Local and remote execution
- ✅ **Multi-browser Testing** - Chrome, Firefox, Edge
- ✅ **Parallel Execution** - TestNG parallel testing across browsers
- ✅ **Dual Reporting** - ExtentReports + Allure
- ✅ **Screenshot on Failure** - Automatic capture and attachment
- ✅ **Test Data Generation** - JavaFaker integration
- ✅ **Retry Mechanism** - Failed test retry
- ✅ **Logging** - Log4j2 integration
- ✅ **Docker Support** - Grid setup via Docker Compose
- ✅ **CI/CD Ready** - Maven Surefire integration

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.6+
- Selenium Grid (optional)

### Installation

1. Clone the repository
```bash
git clone <repository-url>
cd SeleniumGridTest
```

2. Install dependencies
```bash
mvn clean install -DskipTests
```

### Configuration

The framework is pre-configured for OrangeHRM. Edit `src/main/resources/config.properties` if needed:

```properties
# OrangeHRM Application
app.url=https://opensource-demo.orangehrmlive.com/
orangehrm.username=Admin
orangehrm.password=admin123

# Selenium Grid
grid.enabled=true
grid.hub.url=http://localhost:4444

# Browser
browser=chrome
headless=false
```

## 🧪 Running Tests

### Using Scripts (Recommended)

**Windows:**
```bash
run-tests.bat
```

**Linux/Mac:**
```bash
chmod +x run-tests.sh
./run-tests.sh
```

The script provides options to:
1. Run all tests on all browsers (Chrome, Firefox, Edge)
2. Run tests on Chrome only
3. Run smoke tests
4. Start/Stop Selenium Grid
5. Generate Allure reports

### Using Maven Directly

**All Browsers (Chrome, Firefox, Edge):**
```bash
mvn clean test
```

**Single Browser (Chrome Only):**
```bash
mvn clean test -DsuiteXmlFile=testng-single-browser.xml
```

**Smoke Tests:**
```bash
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

**Local Execution (No Grid):**
```bash
mvn clean test -Dgrid.enabled=false
```

## 📊 Reports

### ExtentReports
- Location: `target/extent-reports/TestReport_<timestamp>.html`
- Open in browser after test execution

### Allure Reports
```bash
# Generate report
mvn allure:serve

# Or generate static report
mvn allure:report
```

## 🐳 Docker Setup for Selenium Grid

### Start Selenium Grid

```bash
docker-compose up -d
```

This will start:
- Selenium Hub on `http://localhost:4444`
- Chrome Node
- Firefox Node
- Edge Node

### View Grid Console

Open browser: `http://localhost:4444`

### Stop Grid

```bash
docker-compose down
```

## 📋 Test Scenarios Covered

### Login Tests (LoginTests.java)
1. ✅ Successful login with valid credentials
2. ✅ Login with invalid credentials
3. ✅ Login with empty credentials
4. ✅ Successful logout
5. ✅ Login with invalid password

### Dashboard Tests (DashboardTests.java)
1. ✅ Verify dashboard title
2. ✅ Verify user is logged in
3. ✅ Navigate to PIM module
4. ✅ Navigate to Leave module
5. ✅ Navigate to Admin module
6. ✅ User dropdown functionality
7. ✅ Dashboard page load

### PIM Tests (PIMTests.java)
1. ✅ Add new employee with full details
2. ✅ Add employee with minimal data
3. ✅ PIM page navigation
4. ✅ Add employee button functionality
5. ✅ Employee ID auto-generation

## 🧰 Tech Stack Details

### Dependencies
- **Selenium WebDriver 4.27.0** - Browser automation
- **TestNG 7.10.2** - Testing framework
- **ExtentReports 5.1.2** - HTML reporting
- **Allure 2.29.0** - Advanced reporting
- **Log4j2 2.24.3** - Logging
- **WebDriverManager 5.9.2** - Driver management
- **JavaFaker 1.0.2** - Test data generation
- **Owner 1.0.12** - Configuration management
- **Commons IO 2.18.0** - File utilities

### TestNG Suites

**testng.xml** - All browsers, all tests
- Runs tests on Chrome, Firefox, and Edge in parallel
- Thread count: 3 (one per browser)

**testng-single-browser.xml** - Chrome only
- Faster execution
- Good for development

**testng-smoke.xml** - Critical tests only
- Quick validation
- Login and basic dashboard tests

## 🔧 Docker Grid Architecture

```yaml
selenium-hub:4.27.0
    ports:
      - "4444:4444"

  chrome:
    image: selenium/node-chrome:latest
    depends_on:
      - selenium-hub
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
      - SE_EVENT_BUS_PUBLISH_PORT=4442
      - SE_EVENT_BUS_SUBSCRIBE_PORT=4443

  firefox:
    image: selenium/node-firefox:latest
    depends_on:
      - selenium-hub
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
      - SE_EVENT_BUS_PUBLISH_PORT=4442
      - SE_EVENT_BUS_SUBSCRIBE_PORT=4443
```

Start Grid:
```bash
docker-compose up -d
```

## 🔧 CI/CD Integration

### GitHub Actions Example

```yaml
name: Test Execution

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - name: Set up JDK 21
        uses: actions/setup-java@v3
        with:
          java-version: '21'
      - name: Run tests
        run: mvn clean test
      - name: Generate Allure Report
        run: mvn allure:report
      - name: Upload Reports
        uses: actions/upload-artifact@v3
        with:
          name: test-reports
          path: target/
```

## 📝 Writing Tests

Extend `BaseTest` class:

```java
public class MyTest extends BaseTest {

    @Test
    @Description("Test description")
    public void myTestCase() {
        getDriver().findElement(By.id("element")).click();
        Assert.assertTrue(condition);
    }
}
```

## 🛠️ Technology Stack

- **Selenium WebDriver 4.27.0** - Browser automation
- **TestNG 7.10.2** - Testing framework
- **ExtentReports 5.1.2** - HTML reporting
- **Allure 2.29.0** - Advanced reporting
- **Log4j2 2.24.3** - Logging
- **WebDriverManager 5.9.2** - Driver management
- **Owner 1.0.12** - Configuration management
- **Maven 3.x** - Build tool

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License.

## 📞 Support

For issues and questions, please create an issue in the repository.
