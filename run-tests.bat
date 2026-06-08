@echo off
REM Batch script to run Selenium tests on Windows

echo ========================================
echo Selenium POM Framework - Test Runner
echo ========================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven and add it to your PATH
    pause
    exit /b 1
)

REM Check if Java is installed
where java >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java JDK 11+ and add it to your PATH
    pause
    exit /b 1
)

echo Maven and Java found!
echo.

REM Display menu
:menu
echo Select an option:
echo 1. Run all tests
echo 2. Run Login tests only
echo 3. Run Dashboard tests only
echo 4. Run tests with Chrome
echo 5. Run tests with Firefox
echo 6. Run tests with Edge
echo 7. Clean and run all tests
echo 8. Exit
echo.

set /p choice="Enter your choice (1-8): "

if "%choice%"=="1" goto run_all
if "%choice%"=="2" goto run_login
if "%choice%"=="3" goto run_dashboard
if "%choice%"=="4" goto run_chrome
if "%choice%"=="5" goto run_firefox
if "%choice%"=="6" goto run_edge
if "%choice%"=="7" goto clean_run
if "%choice%"=="8" goto end
echo Invalid choice. Please try again.
echo.
goto menu

:run_all
echo.
echo Running all tests...
echo.
mvn clean test
goto show_results

:run_login
echo.
echo Running Login tests...
echo.
mvn test -Dtest=LoginTest
goto show_results

:run_dashboard
echo.
echo Running Dashboard tests...
echo.
mvn test -Dtest=DashboardTest
goto show_results

:run_chrome
echo.
echo Running tests with Chrome browser...
echo.
mvn test -Dbrowser=chrome
goto show_results

:run_firefox
echo.
echo Running tests with Firefox browser...
echo.
mvn test -Dbrowser=firefox
goto show_results

:run_edge
echo.
echo Running tests with Edge browser...
echo.
mvn test -Dbrowser=edge
goto show_results

:clean_run
echo.
echo Cleaning and running all tests...
echo.
mvn clean install
mvn test
goto show_results

:show_results
echo.
echo ========================================
echo Test execution completed!
echo ========================================
echo.
echo Test reports available at:
echo - target\surefire-reports\index.html
echo - Screenshots (if any): screenshots\
echo.
set /p open_report="Do you want to open the test report? (Y/N): "
if /i "%open_report%"=="Y" (
    start target\surefire-reports\index.html
)
echo.
set /p continue="Do you want to run more tests? (Y/N): "
if /i "%continue%"=="Y" goto menu
goto end

:end
echo.
echo Thank you for using Selenium POM Framework!
echo.
pause

@REM Made with Bob
