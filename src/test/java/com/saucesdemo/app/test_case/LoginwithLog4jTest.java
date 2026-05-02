package com.saucesdemo.app.test_case;

import com.saucesdemo.app.base.BaseTest;
import com.saucesdemo.app.pages.LoginPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginwithLog4jTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(LoginTest.class);
    
    @Test(priority = 1)
    public void testLoginWithInvalidCred() {
        logger.info("======= Starting Invalid Credentials Test =======");
        
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            logger.debug("Navigated to SauceDemo website");
            
            String invalidUser = "invalid_user";
            String invalidPass = "invalid_pass";
            loginPage.enterUsername(invalidUser);
            loginPage.enterPassword(invalidPass);
            logger.info("Entered credentials - Username: {}, Password: {}", invalidUser, "********");
            
            loginPage.clickBtn();
            logger.debug("Clicked login button");
            
            String expectedString = "xEpic sadface: Username and password do not match any user in this service";
            String actualString = loginPage.getTextErr();
            
            logger.info("Expected error message: {}", expectedString);
            logger.info("Actual error message: {}", actualString);
            
            if (actualString.contains(expectedString)) {
                logger.info("✓ Test Passed: Error message matched expected");
            } else {
                logger.error("✗ Test Failed: Error message mismatch");
                logger.error("Expected to contain: {}", expectedString);
                logger.error("But got: {}", actualString);
            }
            captureScreenshot("testLoginWithInvalidCred");
            Assert.assertTrue(actualString.contains(expectedString), 
                "Error message doesn't match expected. Actual: " + actualString);
            
            
            logger.info("======= Invalid Credentials Test Completed =======\n");
            
        } catch (Exception e) {
            logger.error("Exception occurred during test execution", e);
            Assert.fail("Test execution failed: " + e.getMessage());
        }
    }
    
    @Test(priority = 2)
    public void testLoginWithValidCred() {
        logger.info("======= Starting Valid Credentials Test =======");
        
        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.navigateTo();
            logger.debug("Navigated to SauceDemo website");
            
            String validUser = "standard_user";
            String validPass = "secret_sauce";
            loginPage.enterUsername(validUser);
            loginPage.enterPassword(validPass);
            logger.info("Entered credentials - Username: {}", validUser);
            
            loginPage.clickBtn();
            logger.debug("Clicked login button");
            
            String currentUrl = driver.getCurrentUrl();
            logger.info("Current URL after login: {}", currentUrl);
            
            if (currentUrl.contains("inventory.html")) {
                logger.info("✓ Test Passed: Successfully logged in and redirected to inventory page");
            } else {
                logger.error("✗ Test Failed: Login unsuccessful");
                logger.error("Expected URL to contain 'inventory.html' but got: {}", currentUrl);
            }
            
            Assert.assertTrue(currentUrl.contains("inventory.html"), 
                "Login failed. Current URL: " + currentUrl);
            
            logger.info("======= Valid Credentials Test Completed =======\n");
            
        } catch (Exception e) {
            logger.error("Exception occurred during test execution", e);
            Assert.fail("Test execution failed: " + e.getMessage());
        }
    }
}