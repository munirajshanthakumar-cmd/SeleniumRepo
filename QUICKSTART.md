# Quick Start Guide

Get up and running with the Selenium POM Framework in 5 minutes!

## ⚡ Prerequisites Check

Before starting, verify you have:

```bash
# Check Java (need 11+)
java -version

# Check Maven (need 3.6+)
mvn -version

# Check Git
git --version
```

If any are missing, install them first:
- **Java**: [Download JDK 11+](https://www.oracle.com/java/technologies/downloads/)
- **Maven**: [Download Maven](https://maven.apache.org/download.cgi)
- **Git**: [Download Git](https://git-scm.com/downloads)

## 🚀 5-Minute Setup

### Step 1: Clone the Repository (30 seconds)

```bash
git clone <repository-url>
cd selenium-pom-framework
```

### Step 2: Install Dependencies (2 minutes)

```bash
mvn clean install -DskipTests
```

This downloads all required libraries (Selenium, TestNG, etc.)

### Step 3: Run Your First Test (2 minutes)

#### Option A: Using Scripts (Easiest)

**Windows:**
```bash
run-tests.bat
```

**Mac/Linux:**
```bash
chmod +x run-tests.sh
./run-tests.sh
```

#### Option B: Using Maven Commands

```bash
# Run all tests
mvn clean test

# Run specific test
mvn test -Dtest=LoginTest#testValidLogin
```

### Step 4: View Results (30 seconds)

Open the test report:
```bash
# Windows
start target\surefire-reports\index.html

# Mac
open target/surefire-reports/index.html

# Linux
xdg-open target/surefire-reports/index.html
```

## 🎯 What Just Happened?

You just ran automated tests that:
1. ✅ Opened a Chrome browser
2. ✅ Navigated to a test website
3. ✅ Performed login operations
4. ✅ Verified the results
5. ✅ Generated a detailed report

## 📝 Common Commands

### Run Different Test Suites

```bash
# All tests
mvn clean test

# Only login tests
mvn test -Dtest=LoginTest

# Only dashboard tests
mvn test -Dtest=DashboardTest

# Specific test method
mvn test -Dtest=LoginTest#testValidLogin
```

### Run with Different Browsers

```bash
# Chrome (default)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Edge
mvn test -Dbrowser=edge
```

### Run in Headless Mode

Edit `src/test/resources/config.properties`:
```properties
headless.mode=true
```

Then run:
```bash
mvn clean test
```

## 🔧 Quick Configuration

Edit `src/test/resources/config.properties` to customize:

```properties
# Change browser
browser=chrome              # Options: chrome, firefox, edge

# Change timeouts
implicit.wait=10           # Seconds
explicit.wait=20           # Seconds

# Enable/disable features
headless.mode=false        # true for headless
maximize.window=true       # true to maximize
screenshot.on.failure=true # true to capture screenshots
```

## 📊 Understanding Test Results

After running tests, you'll see:

### Console Output
```
========================================
Test Suite Started: Regression Tests
========================================

>>> Test Started: testValidLogin
✓ Test Passed: testValidLogin
Execution Time: 3245ms

>>> Test Started: testInvalidUsername
✓ Test Passed: testInvalidUsername
Execution Time: 2156ms
```

### HTML Report
- Location: `target/surefire-reports/index.html`
- Shows: Pass/Fail status, execution time, error details

### Screenshots (on failure)
- Location: `screenshots/`
- Named: `testName_timestamp.png`

## 🎓 Next Steps

### 1. Explore the Code

```
src/main/java/com/automation/
├── pages/              # Page Object classes
│   ├── BasePage.java
│   ├── LoginPage.java
│   └── DashboardPage.java
└── utils/              # Utility classes
    ├── ConfigReader.java
    ├── WebDriverFactory.java
    └── TestListener.java
```

### 2. Run Individual Tests

```bash
# Test valid login
mvn test -Dtest=LoginTest#testValidLogin

# Test invalid password
mvn test -Dtest=LoginTest#testInvalidPassword

# Test logout
mvn test -Dtest=DashboardTest#testLogout
```

### 3. Modify a Test

Open `src/test/java/com/automation/tests/LoginTest.java` and try:

```java
@Test
public void testMyCustomScenario() {
    logStep("Navigate to login page");
    loginPage.navigateToLoginPage();
    
    logStep("Enter credentials");
    loginPage.enterUsername("student");
    loginPage.enterPassword("Password123");
    
    logStep("Click submit");
    dashboardPage = loginPage.clickSubmit();
    
    logStep("Verify success");
    Assert.assertTrue(dashboardPage.isDashboardPageLoaded());
}
```

### 4. Create a New Page Object

```java
public class MyNewPage extends BasePage {
    // Define locators
    private final By myElement = By.id("elementId");
    
    // Define actions
    public void clickMyElement() {
        click(myElement);
    }
    
    // Define verifications
    public boolean isMyElementDisplayed() {
        return isElementDisplayed(myElement);
    }
}
```

## 🐛 Troubleshooting

### Tests Fail Immediately

**Problem**: WebDriver not found
**Solution**: Check internet connection (WebDriverManager needs to download drivers)

### Browser Doesn't Open

**Problem**: Browser not installed
**Solution**: Install Chrome, Firefox, or Edge

### Timeout Errors

**Problem**: Elements not loading in time
**Solution**: Increase timeouts in `config.properties`:
```properties
implicit.wait=20
explicit.wait=30
```

### Maven Build Fails

**Problem**: Dependencies not downloaded
**Solution**: 
```bash
mvn clean install -U
```

## 📚 Learn More

- **Full Documentation**: See [README.md](README.md)
- **Architecture Details**: See [PLAN.md](PLAN.md)
- **Contributing**: See [CONTRIBUTING.md](CONTRIBUTING.md)

## 💡 Tips

1. **Start Simple**: Run existing tests first
2. **Read the Code**: Understand the Page Object pattern
3. **Modify Gradually**: Change one thing at a time
4. **Check Logs**: Console output shows what's happening
5. **Use Screenshots**: They help debug failures

## 🎉 Success!

You're now ready to:
- ✅ Run automated tests
- ✅ Understand test results
- ✅ Modify existing tests
- ✅ Create new tests
- ✅ Customize the framework

## 🆘 Need Help?

- Check [README.md](README.md) for detailed documentation
- Review existing test examples
- Check console logs for error messages
- Look at screenshots for visual debugging

---

**Happy Testing! 🚀**