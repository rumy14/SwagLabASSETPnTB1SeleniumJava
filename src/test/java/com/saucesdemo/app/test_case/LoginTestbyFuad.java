package com.saucesdemo.app.test_case;

import com.saucesdemo.app.base.BaseTest;
import com.saucesdemo.app.pages.LoginPage;

import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTestbyFuad extends BaseTest {

    // ==============================
    // INVALID LOGIN TEST
    // ==============================

    @Test(priority = 1)
    public void testLoginwithInValidCred() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();

        loginPage.enterUsername("admin@gmail.com");
        loginPage.enterPassword("123456");
        loginPage.clickBtn();

        String expectedString =
                "Epic sadface: Username and password do not match any user in this service";

        String actualString = loginPage.getTextErr();

        Assert.assertTrue(
                actualString.contains(expectedString),
                "Invalid login error message mismatch");

        System.out.println("Invalid Login Test Passed");
    }

    // ==============================
    // VALID LOGIN TEST
    // ==============================

    @Test(priority = 2)
    public void testLoginwithValidCred() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickBtn();

        // Verify successful login using inventory page title/logo

        String expectedTitle = "Swag Labs";

        String actualTitle = loginPage.getAppLogoText();

        Assert.assertEquals(
                actualTitle,
                expectedTitle,
                "Login failed or Inventory page not loaded");

        System.out.println("Valid Login Test Passed");
    }

    // ==============================
    // LOCKED USER TEST
    // ==============================

    @Test(priority = 3)
    public void loginWithLockedUser() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();

        loginPage.enterUsername("locked_out_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickBtn();

        String expectedString =
                "Epic sadface: Sorry, this user has been locked out.";

        String actualString = loginPage.getTextErr();

        Assert.assertTrue(
                actualString.contains(expectedString),
                "Locked user validation failed");

        System.out.println("Locked User Test Passed");
    }

    // ==============================
    // PROBLEM USER TEST
    // ==============================

    @Test(priority = 4)
    public void loginwithProblemUser() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();

        loginPage.enterUsername("problem_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickBtn();

        String expectedTitle = "Swag Labs";

        String actualTitle = loginPage.getAppLogoText();

        Assert.assertEquals(
                actualTitle,
                expectedTitle,
                "Problem user login failed");

        System.out.println("Problem User Login Passed");
    }

    // ==============================
    // PERFORMANCE GLITCH USER TEST
    // ==============================

    @Test(priority = 5)
    public void loginwithPerformanceGlitchUser() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();

        loginPage.enterUsername("performance_glitch_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickBtn();

        String expectedTitle = "Swag Labs";

        String actualTitle = loginPage.getAppLogoText();

        Assert.assertEquals(
                actualTitle,
                expectedTitle,
                "Performance glitch user login failed");

        System.out.println("Performance Glitch User Login Passed");
    }

    // ==============================
    // PAGE REFRESH SESSION TEST
    // ==============================

    @Test(priority = 6)
    public void sessionRemainsActiveAfterPageRefresh() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickBtn();

        driver.navigate().refresh();

        String expectedTitle = "Swag Labs";

        String actualTitle = loginPage.getAppLogoText();

        Assert.assertEquals(
                actualTitle,
                expectedTitle,
                "Session expired after refresh");

        System.out.println("Session Active After Refresh Test Passed");
    }
}