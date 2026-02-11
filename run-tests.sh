#!/bin/bash

echo "========================================"
echo "OrangeHRM Selenium Grid Test Execution"
echo "========================================"
echo ""

show_menu() {
    echo "Select Test Suite to Run:"
    echo "1. Run All Tests (All Browsers - Chrome, Firefox, Edge)"
    echo "2. Run Single Browser Tests (Chrome Only)"
    echo "3. Run Smoke Tests"
    echo "4. Start Selenium Grid (Docker)"
    echo "5. Stop Selenium Grid (Docker)"
    echo "6. View Grid Console (Open Browser)"
    echo "7. Generate Allure Report"
    echo "8. Exit"
    echo ""
}

while true; do
    show_menu
    read -p "Enter your choice (1-8): " choice

    case $choice in
        1)
            echo ""
            echo "Running all tests on Chrome, Firefox, and Edge..."
            mvn clean test -DsuiteXmlFile=testng.xml
            ;;
        2)
            echo ""
            echo "Running tests on Chrome only..."
            mvn clean test -DsuiteXmlFile=testng-single-browser.xml
            ;;
        3)
            echo ""
            echo "Running smoke tests..."
            mvn clean test -DsuiteXmlFile=testng-smoke.xml
            ;;
        4)
            echo ""
            echo "Starting Selenium Grid with Docker..."
            docker-compose up -d
            echo ""
            echo "Waiting for Grid to start..."
            sleep 10
            echo "Grid started! Access at http://localhost:4444"
            ;;
        5)
            echo ""
            echo "Stopping Selenium Grid..."
            docker-compose down
            echo "Grid stopped!"
            ;;
        6)
            echo ""
            echo "Opening Grid Console in browser..."
            if [[ "$OSTYPE" == "linux-gnu"* ]]; then
                xdg-open http://localhost:4444
            elif [[ "$OSTYPE" == "darwin"* ]]; then
                open http://localhost:4444
            fi
            ;;
        7)
            echo ""
            echo "Generating Allure Report..."
            mvn allure:serve
            ;;
        8)
            echo ""
            echo "Exiting..."
            exit 0
            ;;
        *)
            echo "Invalid choice. Please try again."
            ;;
    esac
    echo ""
done
