package com.automation.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/**
 * WebDriverFactory class to create and manage WebDriver instances
 * Supports Chrome, Firefox, and Edge browsers
 */
public class WebDriverFactory {
    
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ConfigReader config = ConfigReader.getInstance();
    
    /**
     * Private constructor to prevent instantiation
     */
    private WebDriverFactory() {
    }
    
    /**
     * Initialize WebDriver based on browser type from configuration
     * @return WebDriver instance
     */
    public static WebDriver initializeDriver() {
        String browser = config.getBrowser();
        return initializeDriver(browser);
    }
    
    /**
     * Initialize WebDriver for specified browser
     * @param browser Browser name (chrome, firefox, edge)
     * @return WebDriver instance
     */
    public static WebDriver initializeDriver(String browser) {
        if (driver.get() != null) {
            return driver.get();
        }
        
        WebDriver webDriver;
        
        switch (browser.toLowerCase()) {
            case "chrome":
                webDriver = createChromeDriver();
                break;
            case "firefox":
                webDriver = createFirefoxDriver();
                break;
            case "edge":
                webDriver = createEdgeDriver();
                break;
            default:
                System.out.println("Browser '" + browser + "' not supported. Using Chrome as default.");
                webDriver = createChromeDriver();
        }
        
        // Configure timeouts
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.getPageLoadTimeout()));
        webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        
        // Maximize window if configured
        if (config.shouldMaximizeWindow()) {
            webDriver.manage().window().maximize();
        }
        
        // Delete all cookies
        webDriver.manage().deleteAllCookies();
        
        driver.set(webDriver);
        System.out.println("WebDriver initialized successfully for browser: " + browser);
        
        return webDriver;
    }
    
    /**
     * Create Chrome WebDriver with options
     * @return ChromeDriver instance
     */
    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        
        if (config.isHeadlessMode()) {
            options.addArguments("--headless=new");
        }
        
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--remote-allow-origins=*");
        
        return new ChromeDriver(options);
    }
    
    /**
     * Create Firefox WebDriver with options
     * @return FirefoxDriver instance
     */
    private static WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        
        if (config.isHeadlessMode()) {
            options.addArguments("--headless");
        }
        
        options.addArguments("--disable-notifications");
        
        return new FirefoxDriver(options);
    }
    
    /**
     * Create Edge WebDriver with options
     * @return EdgeDriver instance
     */
    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        
        if (config.isHeadlessMode()) {
            options.addArguments("--headless");
        }
        
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        return new EdgeDriver(options);
    }
    
    /**
     * Get current WebDriver instance
     * @return WebDriver instance
     */
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            initializeDriver();
        }
        return driver.get();
    }
    
    /**
     * Quit WebDriver and remove from ThreadLocal
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            try {
                driver.get().quit();
                System.out.println("WebDriver quit successfully");
            } catch (Exception e) {
                System.err.println("Error while quitting WebDriver: " + e.getMessage());
            } finally {
                driver.remove();
            }
        }
    }
}

// Made with Bob
