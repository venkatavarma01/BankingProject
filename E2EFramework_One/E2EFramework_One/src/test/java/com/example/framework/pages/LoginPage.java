package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    final WebDriver driver;

    // Locators - no access modifier (package-private)
    final By usernameField = By.id("username");
    final By passwordField = By.id("password");
    final By loginButton = By.id("submit");
    final By successMessage = By.xpath("//h1[contains(text(),'Logged In Successfully')]");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void navigateToLoginPage() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isLoginSuccessful() {
        return driver.findElement(successMessage).isDisplayed();
    }
}
