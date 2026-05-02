package com.saucesdemo.app.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Locators using @FindBy annotation
    @FindBy(id = "user-name")
    private WebElement username;
    
    @FindBy(id = "password")
    private WebElement password;
    
    @FindBy(xpath = "/html/body/div/div/div[2]/div[1]/div/div/form/input")
    private WebElement btnLogin;
    
    @FindBy(xpath = "/html/body/div/div/div[2]/div[1]/div/div/form/div[3]/h3")
    private WebElement erroMsg;
    
    //html/body/div/div/div[2]/div[1]/div/div/form/div[3]/h3
    
    @FindBy(xpath = "//img[@alt='Google']")
    private WebElement googleLogo;
    
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    // Page methods
    public void navigateTo() {
        driver.get("https://www.saucedemo.com/");
    }
    
    
    
    public void enterUsername(String username_data) {
        username.clear();
        username.sendKeys(username_data);
    }
    
    public String getTextErr() {
    	return erroMsg.getText();
    }
	
	public void enterPassword(String password_data) {
        password.clear();
        password.sendKeys(password_data);
    }
	
	public void clickBtn() {
        // password.clear();
        btnLogin.click();
    }
    
    
}
