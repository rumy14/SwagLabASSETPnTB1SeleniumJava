package com.saucesdemo.app.test_case;

import com.saucesdemo.app.base.BaseTest;
import com.saucesdemo.app.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.logging.Logger;
import java.util.logging.Level;

public class LoginwithErrorLogTest extends BaseTest {
    
    private static final Logger logger = Logger.getLogger(LoginTest.class.getName());
    
    @Test(priority = 1)
    public void testLoginWithInvalidCred() {
        logger.info("Starting test: testLoginWithInvalidCred");
        String screenshotPath = null;
        
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            logger.info("Navigated to SauceDemo website");
            
            loginPage.enterUsername("invalid_user");
            loginPage.enterPassword("invalid_pass");
            logger.info("Entered invalid credentials");
            
            loginPage.clickBtn();
            logger.info("Clicked login button");
            
            String expectedString = "Epic sadface: Username and password do not match any user in this service";
            String actualString = loginPage.getTextErr();
            
            logger.info("Expected error: " + expectedString);
            logger.info("Actual error: " + actualString);
            
            screenshotPath = captureScreenshot("testLoginWithInvalidCred_Failed");
            logger.info("Screenshot saved at: " + screenshotPath);
            
            Assert.assertTrue(actualString.contains(expectedString), 
                "Error message doesn't match expected. Actual: " + actualString);
            
            logger.info("Test passed: Invalid credentials test completed successfully");
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: " + e.getMessage(), e);
            // Capture screenshot on failure
            screenshotPath = captureScreenshot("testLoginWithInvalidCred_Failed");
            logger.info("Screenshot saved at: " + screenshotPath);
            Assert.fail("Test execution failed: " + e.getMessage() + " | Screenshot: " + screenshotPath);
        }
    }
    
    @Test(priority = 2)
    public void testLoginWithValidCred() {
        logger.info("Starting test: testLoginWithValidCred");
        String screenshotPath = null;
        
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            logger.info("Navigated to SauceDemo website");
            
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            logger.info("Entered valid credentials");
            
            loginPage.clickBtn();
            logger.info("Clicked login button");
            
            String currentUrl = driver.getCurrentUrl();
            logger.info("Current URL after login: " + currentUrl);
            
            Assert.assertTrue(currentUrl.contains("inventory.html"), 
                "Login failed. Current URL: " + currentUrl);
            
            logger.info("Test passed: Valid credentials test completed successfully");
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: " + e.getMessage(), e);
            // Capture screenshot on failure
            screenshotPath = captureScreenshot("testLoginWithValidCred_Failed");
            logger.info("Screenshot saved at: " + screenshotPath);
            Assert.fail("Test execution failed: " + e.getMessage() + " | Screenshot: " + screenshotPath);
        }
    }
}