# 🚀 Quick Start Guide - OrangeHRM Selenium Grid Tests

## Prerequisites Check
- ✅ Java 21+ installed
- ✅ Maven installed
- ✅ Docker installed (for Grid)
- ✅ Git installed

## Step 1: Setup Project

```bash
cd SeleniumGridTest
mvn clean install -DskipTests
```

## Step 2: Start Selenium Grid

```bash
docker-compose up -d
```

Wait 10 seconds, then verify Grid is running:
- Open browser: `http://localhost:4444`

## Step 3: Run Tests

### Option A: Use Script (Easy!)

**Windows:**
```bash
run-tests.bat
```

**Linux/Mac:**
```bash
chmod +x run-tests.sh
./run-tests.sh
```

### Option B: Use Maven Commands

**All browsers:**
```bash
mvn clean test
```

**Chrome only:**
```bash
mvn clean test -DsuiteXmlFile=testng-single-browser.xml
```

**Smoke tests:**
```bash
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

## Step 4: View Reports

### ExtentReports (HTML)
```bash
# Open in browser
target/extent-reports/TestReport_[timestamp].html
```

### Allure Reports (Interactive)
```bash
mvn allure:serve
```

## 🎯 Test Execution Summary

| Suite | Browsers | Tests | Time |
|-------|----------|-------|------|
| Full Suite | Chrome, Firefox, Edge | 17 tests × 3 browsers = 51 tests | ~10-15 min |
| Single Browser | Chrome | 17 tests | ~5 min |
| Smoke | Chrome | 3 tests | ~1 min |

## 📊 Test Coverage

- **Login Module**: 5 test cases
- **Dashboard Module**: 7 test cases
- **PIM Module**: 5 test cases
- **Total**: 17 test cases per browser

## 🔧 Configuration

### Local Execution (No Grid)
Edit `config.properties`:
```properties
grid.enabled=false
```

### Headless Mode
```properties
headless=false
```

### Different Browser
```properties
browser=firefox  # or chrome, edge
```

## 🐛 Troubleshooting

### Grid not starting?
```bash
docker-compose down
docker-compose up -d
```

### Maven not found?
Install Maven: `choco install maven` (Windows)

### Tests failing?
1. Check Grid is running: `http://localhost:4444`
2. Check OrangeHRM is accessible: `https://opensource-demo.orangehrmlive.com/`
3. Check logs: `logs/automation.log`

## 📝 Example Test Execution

```bash
# 1. Start Grid
docker-compose up -d

# 2. Run smoke tests to verify setup
mvn clean test -DsuiteXmlFile=testng-smoke.xml

# 3. If smoke tests pass, run full suite
mvn clean test

# 4. View reports
mvn allure:serve

# 5. Stop Grid when done
docker-compose down
```

## 🎓 Next Steps

1. ✅ Add more test cases in `src/test/java/com/grid/tests/`
2. ✅ Add more pages in `src/main/java/com/grid/pages/`
3. ✅ Customize `testng.xml` for your needs
4. ✅ Integrate with CI/CD (GitHub Actions, Jenkins, etc.)

## 📞 Support

- Check logs: `logs/automation.log`
- Check screenshots: `target/screenshots/`
- Review reports: `target/extent-reports/`

## ⚡ Quick Commands Reference

```bash
# Start Grid
docker-compose up -d

# Stop Grid
docker-compose down

# Run all tests
mvn clean test

# Run smoke tests
mvn clean test -DsuiteXmlFile=testng-smoke.xml

# View reports
mvn allure:serve

# Clean project
mvn clean

# Install dependencies
mvn clean install -DskipTests
```

---

**Happy Testing! 🎉**
