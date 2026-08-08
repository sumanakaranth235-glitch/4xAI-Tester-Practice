package com.salesforce.login.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//input[@type='email' or @type='text']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@type='submit' or @value='Log In' or @value='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@type='checkbox']")
    private WebElement rememberMe;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void open(String url) {
        try {
            driver.get(url);
            wait.until(ExpectedConditions.visibilityOf(usernameInput));
            wait.until(ExpectedConditions.visibilityOf(passwordInput));
        } catch (Exception e) {
            throw new RuntimeException("Unable to open login page", e);
        }
    }

    public void login(String usernameValue, String passwordValue) {
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameInput));
            usernameInput.clear();
            usernameInput.sendKeys(usernameValue);
            passwordInput.clear();
            passwordInput.sendKeys(passwordValue);
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            loginButton.click();
        } catch (Exception e) {
            throw new RuntimeException("Login operation failed", e);
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            By errorLocator = By.xpath("//*[contains(@class,'error') or contains(@class,'alert') or contains(@class,'slds-form-element__help') or contains(text(),'Please check your username and password') or contains(text(),'This username') or contains(text(),'password') or contains(text(),'username')] ");
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorLocator)) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickRememberMe() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(rememberMe));
            rememberMe.click();
        } catch (Exception e) {
            throw new RuntimeException("Remember me action failed", e);
        }
    }

    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(usernameInput)) != null
                    && wait.until(ExpectedConditions.visibilityOf(passwordInput)) != null;
        } catch (Exception e) {
            return false;
        }
    }
}
