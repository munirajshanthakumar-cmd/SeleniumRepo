package com.automation.pages;

import org.openqa.selenium.By;

/**
 * LoginPage class representing the login page of the application
 * Contains all elements and actions related to login functionality
 */
public class LoginPage extends BasePage {
    
    // Page URL
    private static final String LOGIN_PAGE_URL = "https://practicetestautomation.com/practice-test-login/";
    
    // Locators
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By submitButton = By.id("submit");
    private final By errorMessage = By.id("error");
    private final By pageHeader = By.xpath("//h2[contains(text(),'Test login')]");
    
    /**
     * Constructor
     */
    public LoginPage() {
        super();
    }
    
    /**
     * Navigate to login page
     * @return LoginPage instance for method chaining
     */
    public LoginPage navigateToLoginPage() {
        navigateTo(LOGIN_PAGE_URL);
        waitForPageLoad();
        return this;
    }
    
    /**
     * Enter username
     * @param username Username to enter
     * @return LoginPage instance for method chaining
     */
    public LoginPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }
    
    /**
     * Enter password
     * @param password Password to enter
     * @return LoginPage instance for method chaining
     */
    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }
    
    /**
     * Click submit button
     * @return DashboardPage instance after successful login
     */
    public DashboardPage clickSubmit() {
        click(submitButton);
        waitForPageLoad();
        return new DashboardPage();
    }
    
    /**
     * Click submit button expecting to stay on login page (for negative scenarios)
     * @return LoginPage instance
     */
    public LoginPage clickSubmitExpectingError() {
        click(submitButton);
        return this;
    }
    
    /**
     * Perform login with username and password
     * @param username Username
     * @param password Password
     * @return DashboardPage instance after successful login
     */
    public DashboardPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickSubmit();
    }
    
    /**
     * Perform login expecting error (for negative test cases)
     * @param username Username
     * @param password Password
     * @return LoginPage instance
     */
    public LoginPage loginExpectingError(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickSubmitExpectingError();
    }
    
    /**
     * Check if username field is displayed
     * @return true if username field is displayed
     */
    public boolean isUsernameFieldDisplayed() {
        return isElementDisplayed(usernameField);
    }
    
    /**
     * Check if password field is displayed
     * @return true if password field is displayed
     */
    public boolean isPasswordFieldDisplayed() {
        return isElementDisplayed(passwordField);
    }
    
    /**
     * Check if submit button is displayed
     * @return true if submit button is displayed
     */
    public boolean isSubmitButtonDisplayed() {
        return isElementDisplayed(submitButton);
    }
    
    /**
     * Check if submit button is enabled
     * @return true if submit button is enabled
     */
    public boolean isSubmitButtonEnabled() {
        return isElementEnabled(submitButton);
    }
    
    /**
     * Check if error message is displayed
     * @return true if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return waitForElementVisible(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get error message text
     * @return Error message text
     */
    public String getErrorMessage() {
        return getText(errorMessage);
    }
    
    /**
     * Check if page header is displayed
     * @return true if page header is displayed
     */
    public boolean isPageHeaderDisplayed() {
        return isElementDisplayed(pageHeader);
    }
    
    /**
     * Get page header text
     * @return Page header text
     */
    public String getPageHeaderText() {
        return getText(pageHeader);
    }
    
    /**
     * Verify login page is loaded
     * @return true if login page is loaded
     */
    public boolean isLoginPageLoaded() {
        return isPageHeaderDisplayed() && 
               isUsernameFieldDisplayed() && 
               isPasswordFieldDisplayed() && 
               isSubmitButtonDisplayed();
    }
    
    /**
     * Clear username field
     * @return LoginPage instance for method chaining
     */
    public LoginPage clearUsername() {
        waitForElementVisible(usernameField).clear();
        return this;
    }
    
    /**
     * Clear password field
     * @return LoginPage instance for method chaining
     */
    public LoginPage clearPassword() {
        waitForElementVisible(passwordField).clear();
        return this;
    }
    
    /**
     * Get username field placeholder text
     * @return Placeholder text
     */
    public String getUsernamePlaceholder() {
        return getAttribute(usernameField, "placeholder");
    }
    
    /**
     * Get password field placeholder text
     * @return Placeholder text
     */
    public String getPasswordPlaceholder() {
        return getAttribute(passwordField, "placeholder");
    }
    
    /**
     * Get submit button text
     * @return Submit button text
     */
    public String getSubmitButtonText() {
        return getAttribute(submitButton, "value");
    }
}

// Made with Bob
