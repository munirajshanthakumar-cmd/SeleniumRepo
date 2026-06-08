# Selenium Page Object Model Framework - POC

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.9.0-red.svg)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)](https://maven.apache.org/)

## 📋 Overview

This is a **Proof of Concept (POC)** demonstrating how a Git repository can be accessed and analyzed through GenAI tools. The project showcases a well-structured Selenium automation framework using the **Page Object Model (POM)** design pattern for testing a simple web application login scenario.

## 🎯 Purpose

- Demonstrate GenAI integration with Git repositories
- Showcase best practices in Selenium automation
- Implement Page Object Model design pattern
- Provide a reusable framework template for automation projects

## 🏗️ Framework Architecture

```
selenium-pom-framework/
├── src/
│   ├── main/java/com/automation/
│   │   ├── pages/              # Page Object classes
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   └── DashboardPage.java
│   │   └── utils/              # Utility classes
│   │       ├── ConfigReader.java
│   │       ├── WebDriverFactory.java
│   │       └── TestListener.java
│   └── test/
│       ├── java/com/automation/tests/
│       │   ├── BaseTest.java
│       │   ├── LoginTest.java
│       │   └── DashboardTest.java
│       └── resources/
│           ├── config.properties
│           └── testng.xml
├── pom.xml
├── .gitignore
├── PLAN.md
└── README.md
```

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 11+ | Programming Language |
| Maven | 3.6+ | Build & Dependency Management |
| Selenium WebDriver | 4.18.1 | Browser Automation |
| TestNG | 7.9.0 | Testing Framework |
| WebDriverManager | 5.7.0 | Automatic Driver Management |
| ExtentReports | 5.1.1 | Test Reporting |
| Log4j | 2.23.0 | Logging |

## ✨ Key Features

### 1. Page Object Model (POM)
- **Separation of Concerns**: Test logic separated from page structure
- **Reusability**: Page objects reused across multiple tests
- **Maintainability**: UI changes require updates only in page objects
- **Readability**: Tests are business-focused and easy to understand

### 2. Framework Capabilities
- ✅ Cross-browser support (Chrome, Firefox, Edge)
- ✅ Automatic WebDriver management
- ✅ Configurable via external properties file
- ✅ Screenshot capture on test failure
- ✅ Detailed test execution logs
- ✅ TestNG HTML reports
- ✅ Parallel test execution support
- ✅ Custom test listeners
- ✅ Explicit and fluent wait mechanisms

### 3. Best Practices Implemented
- ✅ DRY (Don't Repeat Yourself) principle
- ✅ Single Responsibility Principle
- ✅ Proper exception handling
- ✅ Comprehensive logging
- ✅ Clean code structure
- ✅ Detailed documentation

## 📦 Prerequisites

Before running the tests, ensure you have the following installed:

1. **Java Development Kit (JDK) 11 or higher**
   ```bash
   java -version
   ```

2. **Apache Maven 3.6 or higher**
   ```bash
   mvn -version
   ```

3. **Git** (for cloning the repository)
   ```bash
   git --version
   ```

4. **Internet Connection** (for WebDriverManager to download browser drivers)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd selenium-pom-framework
```

### 2. Install Dependencies

```bash
mvn clean install -DskipTests
```

### 3. Configure Test Settings

Edit `src/test/resources/config.properties` to customize:

```properties
# Browser Configuration
browser=chrome                    # Options: chrome, firefox, edge

# Application URL
app.url=https://practicetestautomation.com/practice-test-login/

# Timeout Configuration (in seconds)
implicit.wait=10
explicit.wait=20
page.load.timeout=30

# Test Credentials
valid.username=student
valid.password=Password123

# Other Settings
headless.mode=false              # Set to true for headless execution
maximize.window=true
screenshot.on.failure=true
```

## 🧪 Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Test Class

```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=DashboardTest
```

### Run Specific Test Method

```bash
mvn test -Dtest=LoginTest#testValidLogin
```

### Run with Specific Browser

```bash
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Run in Headless Mode

Update `config.properties`:
```properties
headless.mode=true
```

Then run:
```bash
mvn clean test
```

### Run Tests via TestNG XML

```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

## 📊 Test Reports

### TestNG HTML Reports

After test execution, reports are generated at:
```
target/surefire-reports/index.html
```

Open in browser:
```bash
# Windows
start target/surefire-reports/index.html

# Mac/Linux
open target/surefire-reports/index.html
```

### Screenshots

Failed test screenshots are saved to:
```
screenshots/
```

### Console Logs

Detailed execution logs are printed to console during test execution.

## 📝 Test Scenarios

### Login Tests (LoginTest.java)

| Test Case | Description | Priority |
|-----------|-------------|----------|
| testValidLogin | Verify login with valid credentials | 1 |
| testInvalidUsername | Verify error for invalid username | 2 |
| testInvalidPassword | Verify error for invalid password | 3 |
| testEmptyUsername | Verify validation for empty username | 4 |
| testEmptyPassword | Verify validation for empty password | 5 |
| testEmptyCredentials | Verify validation for empty fields | 6 |
| testLoginPageElements | Verify all login page elements | 7 |
| testCaseSensitiveUsername | Verify username case sensitivity | 8 |

### Dashboard Tests (DashboardTest.java)

| Test Case | Description | Priority |
|-----------|-------------|----------|
| testDashboardAccess | Verify dashboard access after login | 1 |
| testDashboardPageHeader | Verify dashboard page header | 2 |
| testLogout | Verify logout functionality | 3 |
| testDashboardUrl | Verify dashboard URL | 4 |
| testDashboardTitle | Verify dashboard page title | 5 |
| testSuccessMessage | Verify success message display | 6 |
| testCongratulationsText | Verify congratulations text | 7 |
| testLoginSuccessText | Verify login success text | 8 |
| testCompleteLoginLogoutFlow | Verify complete user journey | 9 |

## 🔧 Framework Components

### Page Objects

#### BasePage.java
Base class containing common WebDriver operations:
- Element wait mechanisms (explicit, fluent)
- Click, type, getText operations
- JavaScript execution
- Alert handling
- Navigation methods

#### LoginPage.java
Login page object with methods:
- `navigateToLoginPage()`: Navigate to login page
- `enterUsername(String)`: Enter username
- `enterPassword(String)`: Enter password
- `clickSubmit()`: Click submit button
- `login(String, String)`: Complete login flow
- `getErrorMessage()`: Get error message text

#### DashboardPage.java
Dashboard page object with methods:
- `isDashboardPageLoaded()`: Check if dashboard loaded
- `clickLogout()`: Perform logout
- `verifySuccessfulLogin()`: Verify login success
- `getDashboardUrl()`: Get current URL

### Utilities

#### ConfigReader.java
- Reads configuration from properties file
- Provides getter methods for all config values
- Implements Singleton pattern

#### WebDriverFactory.java
- Creates WebDriver instances
- Supports multiple browsers
- Automatic driver management via WebDriverManager
- ThreadLocal for parallel execution

#### TestListener.java
- Implements TestNG ITestListener
- Captures screenshots on failure
- Logs test execution details
- Generates custom reports

## 🤖 GenAI Integration Points

This framework demonstrates several ways GenAI tools can interact with Git repositories:

1. **Code Analysis**: Analyze page objects and suggest improvements
2. **Test Generation**: Generate new test cases based on existing patterns
3. **Documentation**: Auto-generate documentation from code
4. **Code Review**: Review code for best practices and potential issues
5. **Refactoring**: Suggest refactoring opportunities
6. **Bug Detection**: Identify potential bugs in test code
7. **Test Data Generation**: Generate test data for various scenarios

## 📚 Additional Resources

- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/documentation-main.html)
- [Maven Documentation](https://maven.apache.org/guides/)
- [Page Object Model Pattern](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)

## 🐛 Troubleshooting

### Common Issues

1. **WebDriver not found**
   - Ensure internet connection is available
   - WebDriverManager will automatically download drivers

2. **Tests failing due to timeouts**
   - Increase timeout values in `config.properties`
   - Check internet connection speed

3. **Browser not launching**
   - Verify browser is installed
   - Try different browser in config

4. **Maven build fails**
   - Run `mvn clean install -U` to update dependencies
   - Check Java and Maven versions

## 🤝 Contributing

This is a POC project. For improvements:
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## 📄 License

This project is created for educational and demonstration purposes.

## 👥 Author

Created as a POC for demonstrating GenAI integration with Git repositories.

## 📞 Support

For questions or issues, please create an issue in the repository.

---

**Note**: This framework uses a public test website for demonstration. For production use, update the configuration to point to your application.