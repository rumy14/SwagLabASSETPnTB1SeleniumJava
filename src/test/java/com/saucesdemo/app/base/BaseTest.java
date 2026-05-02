package com.saucesdemo.app.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;

import java.time.Duration;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Logger;
import java.util.logging.Level;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final Logger logger = Logger.getLogger(BaseTest.class.getName());
    
    @BeforeMethod
    public void setUp() {
        logger.info("Setting up WebDriver...");
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");
        
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        logger.info("WebDriver setup completed successfully");
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            logger.info("Closing WebDriver...");
            driver.quit();
            logger.info("WebDriver closed successfully");
        }
    }
    
    private void createScreenshotsDirectory() {
        File screenshotDir = new File("./screenshots");
        if (!screenshotDir.exists()) {
            boolean created = screenshotDir.mkdirs();
            if (created) {
                logger.info("Created screenshots directory: " + screenshotDir.getAbsolutePath());
            } else {
                logger.warning("Failed to create screenshots directory");
            }
        }
    }
    
    protected String captureScreenshot(String testName) {
        String screenshotPath = null;
        try {
            // Ensure directory exists before capturing
            createScreenshotsDirectory();
            
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File source = screenshot.getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            File destination = new File("./screenshots/" + fileName);
            FileUtils.copyFile(source, destination);
            screenshotPath = destination.getAbsolutePath();
            logger.info("Screenshot captured: " + screenshotPath);
        } catch (Exception e) {
            logger.log(Level.WARNING, "Failed to capture screenshot: " + e.getMessage());
        }
        return screenshotPath;
    }
}