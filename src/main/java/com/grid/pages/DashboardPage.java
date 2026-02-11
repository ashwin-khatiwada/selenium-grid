package com.grid.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    @FindBy(xpath = "//span[contains(@class,'oxd-userdropdown-tab')]")
    private WebElement userDropdown;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutLink;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    @FindBy(xpath = "//span[text()='Recruitment']")
    private WebElement recruitmentMenu;

    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//p[contains(@class,'oxd-userdropdown-name')]")
    private WebElement loggedInUserName;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify dashboard is displayed")
    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeader);
    }

    @Step("Get dashboard title")
    public String getDashboardTitle() {
        return getText(dashboardHeader);
    }

    @Step("Click on user dropdown")
    public DashboardPage clickUserDropdown() {
        click(userDropdown);
        return this;
    }

    @Step("Click logout")
    public LoginPage clickLogout() {
        clickUserDropdown();
        click(logoutLink);
        return new LoginPage(driver);
    }

    @Step("Navigate to PIM module")
    public PIMPage navigateToPIM() {
        click(pimMenu);
        return new PIMPage(driver);
    }

    @Step("Navigate to Leave module")
    public DashboardPage navigateToLeave() {
        click(leaveMenu);
        return this;
    }

    @Step("Navigate to Admin module")
    public DashboardPage navigateToAdmin() {
        click(adminMenu);
        return this;
    }

    @Step("Get logged in user name")
    public String getLoggedInUserName() {
        return getText(loggedInUserName);
    }

    @Step("Verify user is logged in")
    public boolean isUserLoggedIn() {
        return isDisplayed(userDropdown);
    }
}
