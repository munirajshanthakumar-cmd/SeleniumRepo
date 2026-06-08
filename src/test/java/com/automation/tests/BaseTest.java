package com.automation.tests;

import com.automation.pages.DashboardPage;
import com.automation.pages.LoginPage;
import com.automation.utils.ConfigReader;
import com.automation.utils.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

/**
 * BaseTest class containing common setup and teardown methods
 * All test classes should extend this class
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected ConfigReader config;
    protected LoginPage loginPage;
    protected DashboardPage dashboardPage;
    
    /**
     * Setup method to initialize WebDriver and page objects before each test
     * @param browser Browser name (optional parameter from TestNG XML)
     */
    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void setUp(@Optional String browser) {
        System.out.println("\n========================================");
        System.out.println("Setting up test environment...");
        System.out.println("========================================");
        
        // Initialize configuration
        config = ConfigReader.getInstance();
        
        // Initialize WebDriver
        if (browser != null && !browser.isEmpty()) {
            driver = WebDriverFactory.initializeDriver(browser);
            System.out.println("Browser parameter from TestNG: " + browser);
        } else {
            driver = WebDriverFactory.initializeDriver();
            System.out.println("Using default browser from config: " + config.getBrowser());
        }
        
        // Initialize page objects
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
        
        System.out.println("Test environment setup completed successfully");
        System.out.println("========================================\n");
    }
    
    /**
     * Teardown method to quit WebDriver after each test
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("\n========================================");
        System.out.println("Tearing down test environment...");
        System.out.println("========================================");
        
        // Quit WebDriver
        WebDriverFactory.quitDriver();
        
        System.out.println("Test environment teardown completed");
        System.out.println("========================================\n");
    }
    
    /**
     * Navigate to application URL
     */
    protected void navigateToApplication() {
        String appUrl = config.getAppUrl();
        driver.get(appUrl);
        System.out.println("Navigated to application: " + appUrl);
    }
    
    /**
     * Perform login with valid credentials from config
     * @return DashboardPage instance
     */
    protected DashboardPage performValidLogin() {
        String username = config.getValidUsername();
        String password = config.getValidPassword();
        
        System.out.println("Performing login with valid credentials...");
        loginPage.navigateToLoginPage();
        return loginPage.login(username, password);
    }
    
    /**
     * Perform login with custom credentials
     * @param username Username
     * @param password Password
     * @return DashboardPage instance
     */
    protected DashboardPage performLogin(String username, String password) {
        System.out.println("Performing login with username: " + username);
        loginPage.navigateToLoginPage();
        return loginPage.login(username, password);
    }
    
    /**
     * Perform login expecting error
     * @param username Username
     * @param password Password
     * @return LoginPage instance
     */
    protected LoginPage performLoginExpectingError(String username, String password) {
        System.out.println("Performing login expecting error with username: " + username);
        loginPage.navigateToLoginPage();
        return loginPage.loginExpectingError(username, password);
    }
    
    /**
     * Wait for specified seconds
     * @param seconds Seconds to wait
     */
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Wait interrupted: " + e.getMessage());
        }
    }
    
    /**
     * Log test step
     * @param step Step description
     */
    protected void logStep(String step) {
        System.out.println("STEP: " + step);
    }
    
    /**
     * Log test info
     * @param info Information to log
     */
    protected void logInfo(String info) {
        System.out.println("INFO: " + info);
    }
}

// Made with Bob
