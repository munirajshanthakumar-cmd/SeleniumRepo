package com.automation.pages;

import org.openqa.selenium.By;

/**
 * DashboardPage class representing the dashboard/home page after successful login
 * Contains all elements and actions related to dashboard functionality
 */
public class DashboardPage extends BasePage {
    
    // Locators
    private final By pageHeader = By.xpath("//h1[contains(@class,'post-title')]");
    private final By successMessage = By.xpath("//p[@class='has-text-align-center']");
    private final By logoutButton = By.xpath("//a[contains(text(),'Log out')]");
    private final By congratulationsText = By.xpath("//strong[contains(text(),'Congratulations')]");
    private final By loginSuccessText = By.xpath("//p[contains(text(),'successfully logged in')]");
    
    /**
     * Constructor
     */
    public DashboardPage() {
        super();
    }
    
    /**
     * Check if dashboard page is loaded
     * @return true if dashboard page is loaded
     */
    public boolean isDashboardPageLoaded() {
        try {
            waitForElementVisible(pageHeader);
            return isPageHeaderDisplayed();
        } catch (Exception e) {
            return false;
        }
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
     * Check if success message is displayed
     * @return true if success message is displayed
     */
    public boolean isSuccessMessageDisplayed() {
        return isElementDisplayed(successMessage);
    }
    
    /**
     * Get success message text
     * @return Success message text
     */
    public String getSuccessMessageText() {
        return getText(successMessage);
    }
    
    /**
     * Check if logout button is displayed
     * @return true if logout button is displayed
     */
    public boolean isLogoutButtonDisplayed() {
        return isElementDisplayed(logoutButton);
    }
    
    /**
     * Click logout button
     * @return LoginPage instance after logout
     */
    public LoginPage clickLogout() {
        click(logoutButton);
        waitForPageLoad();
        return new LoginPage();
    }
    
    /**
     * Check if congratulations text is displayed
     * @return true if congratulations text is displayed
     */
    public boolean isCongratulationsTextDisplayed() {
        return isElementDisplayed(congratulationsText);
    }
    
    /**
     * Get congratulations text
     * @return Congratulations text
     */
    public String getCongratulationsText() {
        return getText(congratulationsText);
    }
    
    /**
     * Check if login success text is displayed
     * @return true if login success text is displayed
     */
    public boolean isLoginSuccessTextDisplayed() {
        return isElementDisplayed(loginSuccessText);
    }
    
    /**
     * Get login success text
     * @return Login success text
     */
    public String getLoginSuccessText() {
        return getText(loginSuccessText);
    }
    
    /**
     * Verify successful login by checking multiple elements
     * @return true if all success indicators are present
     */
    public boolean verifySuccessfulLogin() {
        return isDashboardPageLoaded() && 
               isLogoutButtonDisplayed() && 
               (isCongratulationsTextDisplayed() || isLoginSuccessTextDisplayed());
    }
    
    /**
     * Get current page URL
     * @return Current URL
     */
    public String getDashboardUrl() {
        return getCurrentUrl();
    }
    
    /**
     * Verify URL contains expected text
     * @param expectedText Expected text in URL
     * @return true if URL contains expected text
     */
    public boolean verifyUrlContains(String expectedText) {
        return getCurrentUrl().contains(expectedText);
    }
    
    /**
     * Get page title
     * @return Page title
     */
    public String getDashboardTitle() {
        return getPageTitle();
    }
}

// Made with Bob
