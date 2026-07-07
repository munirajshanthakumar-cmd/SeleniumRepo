package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LoginTest class containing test cases for login functionality
 * Tests both positive and negative login scenarios
 */
public class LoginTest extends BaseTest {
    
    /**
     * Test valid login with correct credentials
     * Verifies user can successfully login and is redirected to dashboard
     */
    @Test(priority = 1, description = "Verify login with valid credentials")
    public void testValidLogin() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Verify login page is loaded");
        Assert.assertTrue(loginPage.isLoginPageLoaded(), 
            "Login page should be loaded successfully- good job");
        
        logStep("Enter valid username");
        String username = config.getValidUsername();
        loginPage.enterUsername(username);
                
        logStep("Enter valid password");
        String password = config.getValidPassword();
        loginPage.enterPassword(password);
        
        logStep("Click submit button");
        dashboardPage = loginPage.clickSubmit();
        
        logStep("Verify dashboard page is loaded");
        Assert.assertTrue(dashboardPage.isDashboardPageLoaded(), 
            "Dashboard page should be loaded after successful login");
        
        logStep("Verify logout button is displayed");
        Assert.assertTrue(dashboardPage.isLogoutButtonDisplayed(), 
            "Logout button should be visible on dashboard");
        
        logStep("Verify URL contains 'logged-in-successfully'");
        Assert.assertTrue(dashboardPage.verifyUrlContains("logged-in-successfully"), 
            "URL should contain 'logged-in-successfully' after login");
        
        logInfo("Valid login test completed successfully");
    }
    
    /**
     * Test login with invalid username
     * Verifies appropriate error message is displayed
     */
    @Test(priority = 2, description = "Verify login with invalid username")
    public void testInvalidUsername() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Enter invalid username");
        loginPage.enterUsername("invalidUser123");
        
        logStep("Enter valid password");
        loginPage.enterPassword(config.getValidPassword());
        
        logStep("Click submit button");
        loginPage.clickSubmitExpectingError();
        
        logStep("Verify error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for invalid username");
        
        logStep("Verify error message text");
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Your username is invalid"), 
            "Error message should indicate invalid username. Actual: " + errorMessage);
        
        logInfo("Invalid username test completed successfully");
    }
    
    /**
     * Test login with invalid password
     * Verifies appropriate error message is displayed
     */
    @Test(priority = 3, description = "Verify login with invalid password")
    public void testInvalidPassword() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Enter valid username");
        loginPage.enterUsername(config.getValidUsername());
        
        logStep("Enter invalid password");
        loginPage.enterPassword("wrongPassword123");
        
        logStep("Click submit button");
        loginPage.clickSubmitExpectingError();
        
        logStep("Verify error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for invalid password");
        
        logStep("Verify error message text");
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Your password is invalid"), 
            "Error message should indicate invalid password. Actual: " + errorMessage);
        
        logInfo("Invalid password test completed successfully");
    }
    
    /**
     * Test login with empty username
     * Verifies validation for empty username field
     */
    @Test(priority = 4, description = "Verify login with empty username")
    public void testEmptyUsername() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Leave username field empty");
        loginPage.enterUsername("");
        
        logStep("Enter valid password");
        loginPage.enterPassword(config.getValidPassword());
        
        logStep("Click submit button");
        loginPage.clickSubmitExpectingError();
        
        logStep("Verify error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for empty username");
        
        logInfo("Empty username test completed successfully");
    }
    
    /**
     * Test login with empty password
     * Verifies validation for empty password field
     */
    @Test(priority = 5, description = "Verify login with empty password")
    public void testEmptyPassword() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Enter valid username");
        loginPage.enterUsername(config.getValidUsername());
        
        logStep("Leave password field empty");
        loginPage.enterPassword("");
        
        logStep("Click submit button");
        loginPage.clickSubmitExpectingError();
        
        logStep("Verify error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for empty password");
        
        logInfo("Empty password test completed successfully");
    }
    
    /**
     * Test login with both empty credentials
     * Verifies validation for both empty fields
     */
    @Test(priority = 6, description = "Verify login with empty credentials")
    public void testEmptyCredentials() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Leave both username and password fields empty");
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        
        logStep("Click submit button");
        loginPage.clickSubmitExpectingError();
        
        logStep("Verify error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for empty credentials");
        
        logInfo("Empty credentials test completed successfully");
    }
    
    /**
     * Test login page elements visibility
     * Verifies all required elements are present on login page
     */
    @Test(priority = 7, description = "Verify login page elements are displayed")
    public void testLoginPageElements() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Verify page header is displayed");
        Assert.assertTrue(loginPage.isPageHeaderDisplayed(), 
            "Page header should be displayed");
        
        logStep("Verify username field is displayed");
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), 
            "Username field should be displayed");
        
        logStep("Verify password field is displayed");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), 
            "Password field should be displayed");
        
        logStep("Verify submit button is displayed");
        Assert.assertTrue(loginPage.isSubmitButtonDisplayed(), 
            "Submit button should be displayed");
        
        logStep("Verify submit button is enabled");
        Assert.assertTrue(loginPage.isSubmitButtonEnabled(), 
            "Submit button should be enabled");
        
        logInfo("Login page elements test completed successfully");
    }
    
    /**
     * Test login with case-sensitive username
     * Verifies username is case-sensitive
     */
    @Test(priority = 8, description = "Verify username is case-sensitive")
    public void testCaseSensitiveUsername() {
        logStep("Navigate to login page");
        loginPage.navigateToLoginPage();
        
        logStep("Enter username in uppercase");
        String username = config.getValidUsername().toUpperCase();
        loginPage.enterUsername(username);
        
        logStep("Enter valid password");
        loginPage.enterPassword(config.getValidPassword());
        
        logStep("Click submit button");
        loginPage.clickSubmitExpectingError();
        
        logStep("Verify error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), 
            "Error message should be displayed for case-sensitive username mismatch");
        
        logInfo("Case-sensitive username test completed successfully");
    }
}

// Made with Bob
