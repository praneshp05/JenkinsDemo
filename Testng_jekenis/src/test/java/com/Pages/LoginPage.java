package com.Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {

    WebDriver driver;

    // Locators
    By userName = By.name("username");
    By password = By.name("password");
    By titleText = By.xpath("//h5[normalize-space()='Login']");
    By login = By.xpath("//button[normalize-space()='Login']");
    By errorMessage = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
    By dashboard = By.xpath("//h6[text()='Dashboard']");

    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Set usernametextbox
    public void setUserName(String strUserName) {
        driver.findElement(userName).sendKeys(strUserName);
    }

    // Set passwordtextbox
    public void setPassword(String strPassword) {
        driver.findElement(password).sendKeys(strPassword);
    }
 // Click on login button
    public void clickLogin() {
        driver.findElement(login).click();
    }

    /* To Check Page Title */
    public void verifyPageTitle() {
        String loginPageTitle = driver.findElement(titleText).getText();
        Assert.assertTrue(loginPageTitle.contains("Login"));
    }

    /* Failed Case - Verify error message when invalid credential is provided */
    public void verifyErrorMessage() {
        String invalidCredentialErrorMessage = driver.findElement(errorMessage).getText();
        Assert.assertTrue(invalidCredentialErrorMessage.contains("Invalid credentials"));
    }

    /* Successful Login Test - Verify Dashboard is displayed on valid credentials */
    public void verifyDashboard() {
        String dashboardText = driver.findElement(dashboard).getText();
        Assert.assertTrue(dashboardText.contains("Dashboard"));
    }
    
 // Entire login method
    public void login(String strUserName, String strPassword) {

        // Fillusername
        this.setUserName(strUserName);

        // Fill password
        this.setPassword(strPassword);

        // Click Login button
        this.clickLogin();
    }
    	
    	
    }
