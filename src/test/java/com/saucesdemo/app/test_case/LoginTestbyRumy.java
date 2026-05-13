package com.saucesdemo.app.test_case;

import com.saucesdemo.app.base.BaseTest;
import com.saucesdemo.app.pages.LoginPage;
import org.testng.annotations.Test;

import static org.junit.Assert.assertTrue;

import org.testng.Assert;

public class LoginTestbyRumy extends BaseTest {
    
	@Test(priority = 1)
    public void testLoginwithInValidCred() {
		LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();
		
		loginPage.enterUsername("admin@gmail.com");
		loginPage.enterPassword("123456");
		loginPage.clickBtn();
		
		String expectedString = "XEpic sadface: Username and password do not match any user in this service";
		
		String actualString = loginPage.getTextErr();
		
		assertTrue(actualString.contains(expectedString));
		
		//Assert.assertTrue(true);
		driver.quit();
	}
	
	@Test(priority = 1)
    public void testLoginwithValidCred() {
		LoginPage loginPage = new LoginPage(driver);
        loginPage.navigateTo();
		
		loginPage.enterUsername("standard_user");
		loginPage.enterPassword("secret_sauce");
		loginPage.clickBtn();
		
		String expectedString = "Epic sadface: Username and password do not match any user in this service";
		
		String actualString = loginPage.getTextErr();
		
		assertTrue(actualString.contains(expectedString));
		
		//Assert.assertTrue(true);
		driver.quit();
	}
	//@Test(priority = 1) public void LoginWithStanderdUserCredentials() {driver.quit()}
	//@Test(priority = 1) public void VerifyRedirectionToInventoryPage() {driver.quit()}
	//@Test(priority = 1) public void LoginwithProblemUuser() {driver.quit()}
	//@Test(priority = 1) public void LoginwithPerformanceGlitchUser() {driver.quit()}
	//@Test(priority = 1) public void SessionRemainsActiveAfterPageRefresh() {driver.quit()}
}
