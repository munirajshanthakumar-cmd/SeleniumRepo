package com.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader class to read configuration properties from config.properties file
 * Implements Singleton pattern to ensure only one instance exists
 */
public class ConfigReader {
    
    private static ConfigReader instance;
    private Properties properties;
    private static final String CONFIG_FILE_PATH = "src/test/resources/config.properties";
    
    /**
     * Private constructor to prevent instantiation
     * Loads properties from config file
     */
    private ConfigReader() {
        properties = new Properties();
        loadProperties();
    }
    
    /**
     * Get singleton instance of ConfigReader
     * @return ConfigReader instance
     */
    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }
    
    /**
     * Load properties from config file
     */
    private void loadProperties() {
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH)) {
            properties.load(fis);
            System.out.println("Configuration loaded successfully from: " + CONFIG_FILE_PATH);
        } catch (IOException e) {
            System.err.println("Error loading configuration file: " + e.getMessage());
            throw new RuntimeException("Failed to load configuration file", e);
        }
    }
    
    /**
     * Get property value by key
     * @param key Property key
     * @return Property value
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            System.err.println("Property '" + key + "' not found in configuration file");
        }
        return value;
    }
    
    /**
     * Get property value with default fallback
     * @param key Property key
     * @param defaultValue Default value if key not found
     * @return Property value or default value
     */
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * Get browser type from configuration
     * @return Browser name (chrome, firefox, edge)
     */
    public String getBrowser() {
        return getProperty("browser", "chrome").toLowerCase();
    }
    
    /**
     * Get application URL from configuration
     * @return Application URL
     */
    public String getAppUrl() {
        return getProperty("app.url");
    }
    
    /**
     * Get implicit wait timeout
     * @return Implicit wait in seconds
     */
    public int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait", "10"));
    }
    
    /**
     * Get explicit wait timeout
     * @return Explicit wait in seconds
     */
    public int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait", "20"));
    }
    
    /**
     * Get page load timeout
     * @return Page load timeout in seconds
     */
    public int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout", "30"));
    }
    
    /**
     * Check if headless mode is enabled
     * @return true if headless mode is enabled
     */
    public boolean isHeadlessMode() {
        return Boolean.parseBoolean(getProperty("headless.mode", "false"));
    }
    
    /**
     * Check if window should be maximized
     * @return true if window should be maximized
     */
    public boolean shouldMaximizeWindow() {
        return Boolean.parseBoolean(getProperty("maximize.window", "true"));
    }
    
    /**
     * Get valid username for testing
     * @return Valid username
     */
    public String getValidUsername() {
        return getProperty("valid.username");
    }
    
    /**
     * Get valid password for testing
     * @return Valid password
     */
    public String getValidPassword() {
        return getProperty("valid.password");
    }
    
    /**
     * Get screenshot path
     * @return Screenshot directory path
     */
    public String getScreenshotPath() {
        return getProperty("screenshot.path", "screenshots/");
    }
    
    /**
     * Check if screenshot should be taken on failure
     * @return true if screenshot on failure is enabled
     */
    public boolean shouldTakeScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("screenshot.on.failure", "true"));
    }
}

// Made with Bob
