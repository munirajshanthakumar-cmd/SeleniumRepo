package com.automation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TestListener class implements TestNG ITestListener interface
 * Handles test lifecycle events and captures screenshots on failure
 */
public class TestListener implements ITestListener {
    
    private static ConfigReader config = ConfigReader.getInstance();
    
    @Override
    public void onStart(ITestContext context) {
        System.out.println("========================================");
        System.out.println("Test Suite Started: " + context.getName());
        System.out.println("========================================");
    }
    
    @Override
    public void onFinish(ITestContext context) {
        System.out.println("========================================");
        System.out.println("Test Suite Finished: " + context.getName());
        System.out.println("Total Tests Run: " + context.getAllTestMethods().length);
        System.out.println("Tests Passed: " + context.getPassedTests().size());
        System.out.println("Tests Failed: " + context.getFailedTests().size());
        System.out.println("Tests Skipped: " + context.getSkippedTests().size());
        System.out.println("========================================");
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("\n>>> Test Started: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✓ Test Passed: " + result.getMethod().getMethodName());
        System.out.println("Execution Time: " + (result.getEndMillis() - result.getStartMillis()) + "ms");
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("✗ Test Failed: " + result.getMethod().getMethodName());
        System.out.println("Failure Reason: " + result.getThrowable().getMessage());
        
        // Capture screenshot on failure
        if (config.shouldTakeScreenshotOnFailure()) {
            captureScreenshot(result.getMethod().getMethodName());
        }
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⊘ Test Skipped: " + result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            System.out.println("Skip Reason: " + result.getThrowable().getMessage());
        }
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("Test Failed but within success percentage: " + result.getMethod().getMethodName());
    }
    
    /**
     * Capture screenshot and save to file
     * @param testName Name of the test method
     */
    private void captureScreenshot(String testName) {
        try {
            WebDriver driver = WebDriverFactory.getDriver();
            if (driver == null) {
                System.err.println("WebDriver is null. Cannot capture screenshot.");
                return;
            }
            
            // Take screenshot
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
            
            // Create screenshot directory if not exists
            String screenshotDir = config.getScreenshotPath();
            File directory = new File(screenshotDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            // Generate filename with timestamp
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            File destinationFile = new File(screenshotDir + fileName);
            
            // Copy screenshot to destination
            FileUtils.copyFile(sourceFile, destinationFile);
            
            System.out.println("Screenshot captured: " + destinationFile.getAbsolutePath());
            
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error during screenshot capture: " + e.getMessage());
        }
    }
    
    /**
     * Get formatted timestamp
     * @return Formatted timestamp string
     */
    private String getTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }
}

// Made with Bob
