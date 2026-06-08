# Contributing to Selenium POM Framework

Thank you for your interest in contributing to this Selenium Page Object Model Framework POC!

## 🎯 Purpose

This project serves as a Proof of Concept (POC) demonstrating:
- GenAI integration with Git repositories
- Best practices in Selenium automation
- Page Object Model design pattern implementation

## 🤝 How to Contribute

### Reporting Issues

If you find a bug or have a suggestion:

1. **Check existing issues** to avoid duplicates
2. **Create a new issue** with:
   - Clear, descriptive title
   - Detailed description
   - Steps to reproduce (for bugs)
   - Expected vs actual behavior
   - Environment details (OS, Java version, browser)
   - Screenshots if applicable

### Suggesting Enhancements

For feature requests:

1. **Describe the enhancement** clearly
2. **Explain the use case** and benefits
3. **Provide examples** if possible
4. **Consider backward compatibility**

### Code Contributions

#### Getting Started

1. **Fork the repository**
   ```bash
   git clone https://github.com/your-username/selenium-pom-framework.git
   cd selenium-pom-framework
   ```

2. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

3. **Make your changes**
   - Follow existing code style
   - Add tests for new features
   - Update documentation

4. **Test your changes**
   ```bash
   mvn clean test
   ```

5. **Commit your changes**
   ```bash
   git add .
   git commit -m "Add: Brief description of changes"
   ```

6. **Push to your fork**
   ```bash
   git push origin feature/your-feature-name
   ```

7. **Create a Pull Request**
   - Provide clear description
   - Reference related issues
   - Include test results

## 📝 Coding Standards

### Java Code Style

- Use **4 spaces** for indentation (no tabs)
- Follow **Java naming conventions**:
  - Classes: `PascalCase`
  - Methods: `camelCase`
  - Constants: `UPPER_SNAKE_CASE`
  - Variables: `camelCase`
- Add **JavaDoc comments** for public methods
- Keep methods **focused and small**
- Use **meaningful variable names**

### Example:

```java
/**
 * Navigate to login page and verify it loads successfully
 * @return LoginPage instance for method chaining
 */
public LoginPage navigateToLoginPage() {
    navigateTo(LOGIN_PAGE_URL);
    waitForPageLoad();
    return this;
}
```

### Test Writing Guidelines

1. **Test Method Naming**
   - Use descriptive names: `testValidLogin()`, `testInvalidPassword()`
   - Prefix with `test`

2. **Test Structure**
   - Follow Arrange-Act-Assert pattern
   - Use `logStep()` for clarity
   - Add meaningful assertions

3. **Test Independence**
   - Each test should be independent
   - Don't rely on test execution order
   - Clean up after tests

### Example Test:

```java
@Test(priority = 1, description = "Verify login with valid credentials")
public void testValidLogin() {
    // Arrange
    logStep("Navigate to login page");
    loginPage.navigateToLoginPage();
    
    // Act
    logStep("Perform login");
    dashboardPage = loginPage.login(username, password);
    
    // Assert
    logStep("Verify dashboard is loaded");
    Assert.assertTrue(dashboardPage.isDashboardPageLoaded());
}
```

## 🧪 Testing Requirements

### Before Submitting PR

- [ ] All existing tests pass
- [ ] New tests added for new features
- [ ] Code follows project style
- [ ] Documentation updated
- [ ] No compiler warnings
- [ ] Screenshots work correctly

### Running Tests

```bash
# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=LoginTest

# Run with different browser
mvn test -Dbrowser=firefox
```

## 📚 Documentation

### Update Documentation When:

- Adding new features
- Changing existing functionality
- Adding new configuration options
- Modifying test scenarios

### Documentation Files to Update:

- `README.md` - Main documentation
- `PLAN.md` - Architecture and design
- JavaDoc comments in code
- `config.properties` comments

## 🔍 Code Review Process

### What We Look For:

1. **Code Quality**
   - Clean, readable code
   - Proper error handling
   - No code duplication

2. **Testing**
   - Adequate test coverage
   - Tests pass consistently
   - Edge cases covered

3. **Documentation**
   - Clear comments
   - Updated README
   - JavaDoc for public methods

4. **Best Practices**
   - Follows POM pattern
   - Uses framework utilities
   - Proper wait mechanisms

## 🚀 Areas for Contribution

### High Priority

- [ ] Add more test scenarios
- [ ] Implement data-driven testing
- [ ] Add API testing support
- [ ] Enhance reporting capabilities
- [ ] Add CI/CD pipeline configuration

### Medium Priority

- [ ] Add more page objects
- [ ] Implement database utilities
- [ ] Add performance testing
- [ ] Create test data generators
- [ ] Add mobile testing support

### Low Priority

- [ ] Add more browser support
- [ ] Implement visual testing
- [ ] Add accessibility testing
- [ ] Create video recording on failure
- [ ] Add Docker support

## 📋 Pull Request Checklist

Before submitting your PR, ensure:

- [ ] Code compiles without errors
- [ ] All tests pass
- [ ] New tests added for new features
- [ ] Code follows project style
- [ ] Documentation updated
- [ ] Commit messages are clear
- [ ] Branch is up to date with main
- [ ] No merge conflicts
- [ ] Screenshots captured on failure work

## 🐛 Bug Fix Guidelines

When fixing bugs:

1. **Create an issue** first (if not exists)
2. **Write a failing test** that reproduces the bug
3. **Fix the bug**
4. **Verify the test passes**
5. **Update documentation** if needed
6. **Submit PR** referencing the issue

## 💡 Feature Development Guidelines

When adding features:

1. **Discuss in an issue** first
2. **Design the solution**
3. **Implement incrementally**
4. **Add comprehensive tests**
5. **Update documentation**
6. **Submit PR** with examples

## 🔒 Security

If you discover a security vulnerability:

1. **Do NOT** create a public issue
2. **Email** the maintainers directly
3. **Provide details** about the vulnerability
4. **Wait for response** before disclosure

## 📞 Getting Help

Need help contributing?

- Check existing documentation
- Review closed issues and PRs
- Ask questions in issues
- Contact maintainers

## 🙏 Recognition

Contributors will be:
- Listed in project documentation
- Mentioned in release notes
- Credited in commit history

## 📄 License

By contributing, you agree that your contributions will be licensed under the same license as the project.

---

Thank you for contributing to make this framework better! 🎉