#!/bin/bash

# Shell script to run Selenium tests on Mac/Linux

echo "========================================"
echo "Selenium POM Framework - Test Runner"
echo "========================================"
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven is not installed or not in PATH"
    echo "Please install Maven and add it to your PATH"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java JDK 11+ and add it to your PATH"
    exit 1
fi

echo "Maven and Java found!"
echo ""

# Function to show results
show_results() {
    echo ""
    echo "========================================"
    echo "Test execution completed!"
    echo "========================================"
    echo ""
    echo "Test reports available at:"
    echo "- target/surefire-reports/index.html"
    echo "- Screenshots (if any): screenshots/"
    echo ""
    
    read -p "Do you want to open the test report? (y/n): " open_report
    if [[ $open_report == "y" || $open_report == "Y" ]]; then
        if [[ "$OSTYPE" == "darwin"* ]]; then
            # macOS
            open target/surefire-reports/index.html
        else
            # Linux
            xdg-open target/surefire-reports/index.html 2>/dev/null || echo "Please open target/surefire-reports/index.html manually"
        fi
    fi
    echo ""
}

# Main menu loop
while true; do
    echo "Select an option:"
    echo "1. Run all tests"
    echo "2. Run Login tests only"
    echo "3. Run Dashboard tests only"
    echo "4. Run tests with Chrome"
    echo "5. Run tests with Firefox"
    echo "6. Run tests with Edge"
    echo "7. Clean and run all tests"
    echo "8. Exit"
    echo ""
    
    read -p "Enter your choice (1-8): " choice
    
    case $choice in
        1)
            echo ""
            echo "Running all tests..."
            echo ""
            mvn clean test
            show_results
            ;;
        2)
            echo ""
            echo "Running Login tests..."
            echo ""
            mvn test -Dtest=LoginTest
            show_results
            ;;
        3)
            echo ""
            echo "Running Dashboard tests..."
            echo ""
            mvn test -Dtest=DashboardTest
            show_results
            ;;
        4)
            echo ""
            echo "Running tests with Chrome browser..."
            echo ""
            mvn test -Dbrowser=chrome
            show_results
            ;;
        5)
            echo ""
            echo "Running tests with Firefox browser..."
            echo ""
            mvn test -Dbrowser=firefox
            show_results
            ;;
        6)
            echo ""
            echo "Running tests with Edge browser..."
            echo ""
            mvn test -Dbrowser=edge
            show_results
            ;;
        7)
            echo ""
            echo "Cleaning and running all tests..."
            echo ""
            mvn clean install
            mvn test
            show_results
            ;;
        8)
            echo ""
            echo "Thank you for using Selenium POM Framework!"
            echo ""
            exit 0
            ;;
        *)
            echo "Invalid choice. Please try again."
            echo ""
            ;;
    esac
    
    read -p "Do you want to run more tests? (y/n): " continue
    if [[ $continue != "y" && $continue != "Y" ]]; then
        echo ""
        echo "Thank you for using Selenium POM Framework!"
        echo ""
        exit 0
    fi
    echo ""
done

# Made with Bob
