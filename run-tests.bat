@echo off
echo ========================================
echo OrangeHRM Selenium Grid Test Execution
echo ========================================
echo.

:menu
echo Select Test Suite to Run:
echo 1. Run All Tests (All Browsers - Chrome, Firefox, Edge)
echo 2. Run Single Browser Tests (Chrome Only)
echo 3. Run Smoke Tests
echo 4. Start Selenium Grid (Docker)
echo 5. Stop Selenium Grid (Docker)
echo 6. View Grid Console (Open Browser)
echo 7. Generate Allure Report
echo 8. Exit
echo.

set /p choice="Enter your choice (1-8): "

if "%choice%"=="1" goto all_tests
if "%choice%"=="2" goto single_browser
if "%choice%"=="3" goto smoke_tests
if "%choice%"=="4" goto start_grid
if "%choice%"=="5" goto stop_grid
if "%choice%"=="6" goto view_console
if "%choice%"=="7" goto allure_report
if "%choice%"=="8" goto end

echo Invalid choice. Please try again.
goto menu

:all_tests
echo.
echo Running all tests on Chrome, Firefox, and Edge...
mvn clean test -DsuiteXmlFile=testng.xml
goto menu

:single_browser
echo.
echo Running tests on Chrome only...
mvn clean test -DsuiteXmlFile=testng-single-browser.xml
goto menu

:smoke_tests
echo.
echo Running smoke tests...
mvn clean test -DsuiteXmlFile=testng-smoke.xml
goto menu

:start_grid
echo.
echo Starting Selenium Grid with Docker...
docker-compose up -d
echo.
echo Waiting for Grid to start...
timeout /t 10
echo Grid started! Access at http://localhost:4444
goto menu

:stop_grid
echo.
echo Stopping Selenium Grid...
docker-compose down
echo Grid stopped!
goto menu

:view_console
echo.
echo Opening Grid Console in browser...
start http://localhost:4444
goto menu

:allure_report
echo.
echo Generating Allure Report...
mvn allure:serve
goto menu

:end
echo.
echo Exiting...
exit
