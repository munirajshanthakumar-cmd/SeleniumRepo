package com.automation.pages;

import com.automation.utils.ConfigReader;
import com.automation.utils.WebDriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * BasePage class containing common WebDriver operations
 * All page objects should extend this class
 */
public class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected ConfigReader config;
    
    /**
     * Constructor to initialize WebDriver and WebDriverWait
     */
    public BasePage() {
        this.driver = WebDriverFactory.getDriver();
        this.config = ConfigReader.getInstance();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(config.getExplicitWait()));
    }
    
    /**
     * Navigate to specified URL
     * @param url URL to navigate to
     */
    protected void navigateTo(String url) {
        driver.get(url);
        System.out.println("Navigated to: " + url);
    }
    
    /**
     * Get current page URL
     * @return Current URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Get current page title
     * @return Page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Wait for element to be visible
     * @param locator Element locator
     * @return WebElement
     */
    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    /**
     * Wait for element to be clickable
     * @param locator Element locator
     * @return WebElement
     */
    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    /**
     * Wait for element to be present in DOM
     * @param locator Element locator
     * @return WebElement
     */
    protected WebElement waitForElementPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    
    /**
     * Wait for all elements to be visible
     * @param locator Element locator
     * @return List of WebElements
     */
    protected List<WebElement> waitForElementsVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }
    
    /**
     * Wait for element to be invisible
     * @param locator Element locator
     * @return true if element is invisible
     */
    protected boolean waitForElementInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
    
    /**
     * Fluent wait for element with custom polling and timeout
     * @param locator Element locator
     * @param timeoutSeconds Timeout in seconds
     * @param pollingSeconds Polling interval in seconds
     * @return WebElement
     */
    protected WebElement fluentWait(By locator, int timeoutSeconds, int pollingSeconds) {
        FluentWait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofSeconds(pollingSeconds))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
        
        return fluentWait.until(driver -> driver.findElement(locator));
    }
    
    /**
     * Click on element
     * @param locator Element locator
     */
    protected void click(By locator) {
        waitForElementClickable(locator).click();
        System.out.println("Clicked on element: " + locator);
    }
    
    /**
     * Type text into element
     * @param locator Element locator
     * @param text Text to type
     */
    protected void type(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
        System.out.println("Typed '" + text + "' into element: " + locator);
    }
    
    /**
     * Get text from element
     * @param locator Element locator
     * @return Element text
     */
    protected String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }
    
    /**
     * Get attribute value from element
     * @param locator Element locator
     * @param attribute Attribute name
     * @return Attribute value
     */
    protected String getAttribute(By locator, String attribute) {
        return waitForElementVisible(locator).getAttribute(attribute);
    }
    
    /**
     * Check if element is displayed
     * @param locator Element locator
     * @return true if element is displayed
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    /**
     * Check if element is enabled
     * @param locator Element locator
     * @return true if element is enabled
     */
    protected boolean isElementEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    /**
     * Check if element is selected
     * @param locator Element locator
     * @return true if element is selected
     */
    protected boolean isElementSelected(By locator) {
        try {
            return driver.findElement(locator).isSelected();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    /**
     * Select dropdown option by visible text
     * @param locator Dropdown locator
     * @param text Visible text to select
     */
    protected void selectByVisibleText(By locator, String text) {
        Select select = new Select(waitForElementVisible(locator));
        select.selectByVisibleText(text);
        System.out.println("Selected '" + text + "' from dropdown: " + locator);
    }
    
    /**
     * Select dropdown option by value
     * @param locator Dropdown locator
     * @param value Value to select
     */
    protected void selectByValue(By locator, String value) {
        Select select = new Select(waitForElementVisible(locator));
        select.selectByValue(value);
        System.out.println("Selected value '" + value + "' from dropdown: " + locator);
    }
    
    /**
     * Execute JavaScript
     * @param script JavaScript to execute
     * @param args Arguments for the script
     * @return Result of script execution
     */
    protected Object executeJavaScript(String script, Object... args) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return js.executeScript(script, args);
    }
    
    /**
     * Scroll to element
     * @param locator Element locator
     */
    protected void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        executeJavaScript("arguments[0].scrollIntoView(true);", element);
        System.out.println("Scrolled to element: " + locator);
    }
    
    /**
     * Switch to alert and accept
     */
    protected void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        System.out.println("Alert accepted");
    }
    
    /**
     * Switch to alert and dismiss
     */
    protected void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().dismiss();
        System.out.println("Alert dismissed");
    }
    
    /**
     * Get alert text
     * @return Alert text
     */
    protected String getAlertText() {
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert().getText();
    }
    
    /**
     * Wait for page to load completely
     */
    protected void waitForPageLoad() {
        wait.until(driver -> 
            executeJavaScript("return document.readyState").equals("complete")
        );
    }
    
    /**
     * Refresh current page
     */
    protected void refreshPage() {
        driver.navigate().refresh();
        System.out.println("Page refreshed");
    }
    
    /**
     * Navigate back
     */
    protected void navigateBack() {
        driver.navigate().back();
        System.out.println("Navigated back");
    }
    
    /**
     * Navigate forward
     */
    protected void navigateForward() {
        driver.navigate().forward();
        System.out.println("Navigated forward");
    }
}

// Made with Bob
