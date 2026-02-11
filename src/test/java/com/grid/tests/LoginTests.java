package com.grid.tests;

import com.grid.base.BaseTest;
import com.grid.pages.DashboardPage;
import com.grid.pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM - Authentication")
@Feature("Login Functionality")
public class LoginTests extends BaseTest {

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    @Description("This test verifies that a user can successfully login with valid credentials")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Valid Login")
    public void testSuccessfulLogin() {
        logger.info("Starting testSuccessfulLogin");

        LoginPage loginPage = new LoginPage(getDriver());
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");

        DashboardPage dashboardPage = loginPage.login(
                config.orangehrmUsername(),
                config.orangehrmPassword()
        );

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login");
        Assert.assertEquals(dashboardPage.getDashboardTitle(), "Dashboard", "Dashboard title should match");
        Assert.assertTrue(dashboardPage.isUserLoggedIn(), "User should be logged in");

        logger.info("testSuccessfulLogin completed successfully");
    }

    @Test(priority = 2, description = "Verify login with invalid credentials")
    @Description("This test verifies that login fails with invalid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Invalid Login")
    public void testInvalidLogin() {
        logger.info("Starting testInvalidLogin");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername("InvalidUser");
        loginPage.enterPassword("InvalidPassword");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertEquals(errorMsg, "Invalid credentials", "Error message should match");

        logger.info("testInvalidLogin completed successfully");
    }

    @Test(priority = 3, description = "Verify login with empty credentials")
    @Description("This test verifies that login fails when credentials are empty")
    @Severity(SeverityLevel.NORMAL)
    @Story("Empty Credentials Login")
    public void testEmptyCredentialsLogin() {
        logger.info("Starting testEmptyCredentialsLogin");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();

        // Form validation should prevent submission
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Should remain on login page");

        logger.info("testEmptyCredentialsLogin completed successfully");
    }

    @Test(priority = 4, description = "Verify successful logout")
    @Description("This test verifies that a user can successfully logout")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Logout")
    public void testSuccessfulLogout() {
        logger.info("Starting testSuccessfulLogout");

        LoginPage loginPage = new LoginPage(getDriver());
        DashboardPage dashboardPage = loginPage.login(
                config.orangehrmUsername(),
                config.orangehrmPassword()
        );

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");

        LoginPage logoutPage = dashboardPage.clickLogout();
        Assert.assertTrue(logoutPage.isLoginPageDisplayed(), "Should be redirected to login page after logout");

        logger.info("testSuccessfulLogout completed successfully");
    }

    @Test(priority = 5, description = "Verify login with valid username and invalid password")
    @Description("This test verifies that login fails with valid username but invalid password")
    @Severity(SeverityLevel.NORMAL)
    @Story("Invalid Password")
    public void testInvalidPassword() {
        logger.info("Starting testInvalidPassword");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterUsername(config.orangehrmUsername());
        loginPage.enterPassword("WrongPassword123");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials", "Error message should match");

        logger.info("testInvalidPassword completed successfully");
    }
}
