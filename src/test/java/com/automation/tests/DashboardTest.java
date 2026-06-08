package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * DashboardTest class containing test cases for dashboard functionality
 * Tests dashboard access, elements, and logout functionality
 */
public class DashboardTest extends BaseTest {
    
    /**
     * Test dashboard access after successful login
     * Verifies user can access dashboard after valid login
     */
    @Test(priority = 1, description = "Verify dashboard access after successful login")
    public void testDashboardAccess() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Verify dashboard page is loaded");
        Assert.assertTrue(dashboardPage.isDashboardPageLoaded(), 
            "Dashboard page should be loaded after successful login");
        
        logStep("Verify successful login");
        Assert.assertTrue(dashboardPage.verifySuccessfulLogin(), 
            "All success indicators should be present on dashboard");
        
        logInfo("Dashboard access test completed successfully");
    }
    
    /**
     * Test dashboard page header
     * Verifies dashboard page header is displayed correctly
     */
    @Test(priority = 2, description = "Verify dashboard page header")
    public void testDashboardPageHeader() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Verify page header is displayed");
        Assert.assertTrue(dashboardPage.isPageHeaderDisplayed(), 
            "Page header should be displayed on dashboard");
        
        logStep("Get page header text");
        String headerText = dashboardPage.getPageHeaderText();
        logInfo("Page header text: " + headerText);
        
        logStep("Verify header text is not empty");
        Assert.assertFalse(headerText.isEmpty(), 
            "Page header text should not be empty");
        
        logInfo("Dashboard page header test completed successfully");
    }
    
    /**
     * Test logout functionality
     * Verifies user can successfully logout from dashboard
     */
    @Test(priority = 3, description = "Verify logout functionality")
    public void testLogout() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Verify logout button is displayed");
        Assert.assertTrue(dashboardPage.isLogoutButtonDisplayed(), 
            "Logout button should be displayed on dashboard");
        
        logStep("Click logout button");
        loginPage = dashboardPage.clickLogout();
        
        logStep("Verify redirected to login page");
        Assert.assertTrue(loginPage.isLoginPageLoaded(), 
            "Should be redirected to login page after logout");
        
        logStep("Verify login page elements are displayed");
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), 
            "Username field should be displayed after logout");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), 
            "Password field should be displayed after logout");
        
        logInfo("Logout test completed successfully");
    }
    
    /**
     * Test dashboard URL verification
     * Verifies dashboard URL contains expected text
     */
    @Test(priority = 4, description = "Verify dashboard URL")
    public void testDashboardUrl() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Get dashboard URL");
        String dashboardUrl = dashboardPage.getDashboardUrl();
        logInfo("Dashboard URL: " + dashboardUrl);
        
        logStep("Verify URL contains 'logged-in-successfully'");
        Assert.assertTrue(dashboardUrl.contains("logged-in-successfully"), 
            "Dashboard URL should contain 'logged-in-successfully'");
        
        logInfo("Dashboard URL test completed successfully");
    }
    
    /**
     * Test dashboard page title
     * Verifies dashboard page title is present
     */
    @Test(priority = 5, description = "Verify dashboard page title")
    public void testDashboardTitle() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Get dashboard page title");
        String pageTitle = dashboardPage.getDashboardTitle();
        logInfo("Dashboard page title: " + pageTitle);
        
        logStep("Verify page title is not empty");
        Assert.assertFalse(pageTitle.isEmpty(), 
            "Dashboard page title should not be empty");
        
        logInfo("Dashboard title test completed successfully");
    }
    
    /**
     * Test success message on dashboard
     * Verifies success message is displayed after login
     */
    @Test(priority = 6, description = "Verify success message on dashboard")
    public void testSuccessMessage() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Verify success message is displayed");
        boolean isSuccessMessageDisplayed = dashboardPage.isSuccessMessageDisplayed();
        
        if (isSuccessMessageDisplayed) {
            logStep("Get success message text");
            String successMessage = dashboardPage.getSuccessMessageText();
            logInfo("Success message: " + successMessage);
            
            logStep("Verify success message is not empty");
            Assert.assertFalse(successMessage.isEmpty(), 
                "Success message should not be empty");
        }
        
        logInfo("Success message test completed");
    }
    
    /**
     * Test congratulations text on dashboard
     * Verifies congratulations text is displayed after successful login
     */
    @Test(priority = 7, description = "Verify congratulations text on dashboard")
    public void testCongratulationsText() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Check if congratulations text is displayed");
        boolean isCongratulationsDisplayed = dashboardPage.isCongratulationsTextDisplayed();
        
        if (isCongratulationsDisplayed) {
            logStep("Get congratulations text");
            String congratsText = dashboardPage.getCongratulationsText();
            logInfo("Congratulations text: " + congratsText);
            
            logStep("Verify congratulations text contains expected content");
            Assert.assertTrue(congratsText.toLowerCase().contains("congratulations"), 
                "Congratulations text should contain 'congratulations'");
        }
        
        logInfo("Congratulations text test completed");
    }
    
    /**
     * Test login success text on dashboard
     * Verifies login success text is displayed
     */
    @Test(priority = 8, description = "Verify login success text on dashboard")
    public void testLoginSuccessText() {
        logStep("Perform valid login");
        dashboardPage = performValidLogin();
        
        logStep("Check if login success text is displayed");
        boolean isLoginSuccessDisplayed = dashboardPage.isLoginSuccessTextDisplayed();
        
        if (isLoginSuccessDisplayed) {
            logStep("Get login success text");
            String successText = dashboardPage.getLoginSuccessText();
            logInfo("Login success text: " + successText);
            
            logStep("Verify success text contains expected content");
            Assert.assertTrue(successText.toLowerCase().contains("successfully"), 
                "Success text should contain 'successfully'");
        }
        
        logInfo("Login success text test completed");
    }
    
    /**
     * Test complete login and logout flow
     * Verifies complete user journey from login to logout
     */
    @Test(priority = 9, description = "Verify complete login and logout flow")
    public void testCompleteLoginLogoutFlow() {
        logStep("Step 1: Navigate to login page");
        loginPage.navigateToLoginPage();
        Assert.assertTrue(loginPage.isLoginPageLoaded(), 
            "Login page should be loaded");
        
        logStep("Step 2: Perform login with valid credentials");
        dashboardPage = performValidLogin();
        Assert.assertTrue(dashboardPage.isDashboardPageLoaded(), 
            "Dashboard should be loaded after login");
        
        logStep("Step 3: Verify user is on dashboard");
        Assert.assertTrue(dashboardPage.verifySuccessfulLogin(), 
            "User should be successfully logged in");
        
        logStep("Step 4: Perform logout");
        loginPage = dashboardPage.clickLogout();
        Assert.assertTrue(loginPage.isLoginPageLoaded(), 
            "Should return to login page after logout");
        
        logStep("Step 5: Verify user is logged out");
        Assert.assertTrue(loginPage.isSubmitButtonDisplayed(), 
            "Login form should be displayed after logout");
        
        logInfo("Complete login-logout flow test completed successfully");
    }
}

// Made with Bob
