package com.grid.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[contains(@class,'oxd-alert-content-text')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//h5[text()='Login']")
    private WebElement loginHeader;

    @FindBy(xpath = "//span[contains(@class,'oxd-userdropdown-tab')]")
    private WebElement userDropdown;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        sendKeys(usernameField, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        sendKeys(passwordField, password);
        return this;
    }

    @Step("Click login button")
    public DashboardPage clickLogin() {
        click(loginButton);
        return new DashboardPage(driver);
    }

    @Step("Login with credentials - Username: {username}")
    public DashboardPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }

    @Step("Verify login page is displayed")
    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginHeader);
    }

    @Step("Get error message")
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    @Step("Verify error message is displayed")
    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }
}
