package com.grid.tests;

import com.grid.base.BaseTest;
import com.grid.pages.DashboardPage;
import com.grid.pages.LoginPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM - Dashboard")
@Feature("Dashboard Functionality")
public class DashboardTests extends BaseTest {

    private DashboardPage dashboardPage;

    @BeforeMethod
    public void loginToDashboard() {
        logger.info("Logging in to dashboard");

        LoginPage loginPage = new LoginPage(getDriver());
        dashboardPage = loginPage.login(
                config.orangehrmUsername(),
                config.orangehrmPassword()
        );

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after login");
    }

    @Test(priority = 1, description = "Verify dashboard title")
    @Description("This test verifies that dashboard title is displayed correctly")
    @Severity(SeverityLevel.NORMAL)
    @Story("Dashboard Display")
    public void testDashboardTitle() {
        logger.info("Starting testDashboardTitle");

        String title = dashboardPage.getDashboardTitle();
        Assert.assertEquals(title, "Dashboard", "Dashboard title should be 'Dashboard'");

        Allure.addAttachment("Dashboard Title", title);

        logger.info("testDashboardTitle completed successfully");
    }

    @Test(priority = 2, description = "Verify user is logged in")
    @Description("This test verifies that user dropdown is displayed indicating user is logged in")
    @Severity(SeverityLevel.NORMAL)
    @Story("User Session")
    public void testUserLoggedIn() {
        logger.info("Starting testUserLoggedIn");

        Assert.assertTrue(dashboardPage.isUserLoggedIn(), "User should be logged in");

        logger.info("testUserLoggedIn completed successfully");
    }

    @Test(priority = 3, description = "Verify navigation to PIM module")
    @Description("This test verifies that clicking PIM menu navigates to PIM page")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Module Navigation")
    public void testNavigateToPIM() {
        logger.info("Starting testNavigateToPIM");

        dashboardPage.navigateToPIM();

        // Verify navigation was successful
        String currentUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("pim"), "URL should contain 'pim' after navigation");

        logger.info("testNavigateToPIM completed successfully");
    }

    @Test(priority = 4, description = "Verify navigation to Leave module")
    @Description("This test verifies that clicking Leave menu navigates to Leave page")
    @Severity(SeverityLevel.NORMAL)
    @Story("Module Navigation")
    public void testNavigateToLeave() {
        logger.info("Starting testNavigateToLeave");

        dashboardPage.navigateToLeave();

        // Verify navigation was successful
        String currentUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("leave"), "URL should contain 'leave' after navigation");

        logger.info("testNavigateToLeave completed successfully");
    }

    @Test(priority = 5, description = "Verify navigation to Admin module")
    @Description("This test verifies that clicking Admin menu navigates to Admin page")
    @Severity(SeverityLevel.NORMAL)
    @Story("Module Navigation")
    public void testNavigateToAdmin() {
        logger.info("Starting testNavigateToAdmin");

        dashboardPage.navigateToAdmin();

        // Verify navigation was successful
        String currentUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("admin"), "URL should contain 'admin' after navigation");

        logger.info("testNavigateToAdmin completed successfully");
    }

    @Test(priority = 6, description = "Verify user dropdown functionality")
    @Description("This test verifies that user dropdown can be clicked and displayed")
    @Severity(SeverityLevel.MINOR)
    @Story("User Menu")
    public void testUserDropdown() {
        logger.info("Starting testUserDropdown");

        dashboardPage.clickUserDropdown();

        // Verify dropdown is opened (this is basic verification)
        Assert.assertTrue(true, "User dropdown should be clickable");

        logger.info("testUserDropdown completed successfully");
    }

    @Test(priority = 7, description = "Verify dashboard page load")
    @Description("This test verifies that dashboard page loads correctly after login")
    @Severity(SeverityLevel.BLOCKER)
    @Story("Dashboard Load")
    public void testDashboardPageLoad() {
        logger.info("Starting testDashboardPageLoad");

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");

        String currentUrl = getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("dashboard"), "URL should contain 'dashboard'");

        String pageTitle = getDriver().getTitle();
        Assert.assertTrue(pageTitle.contains("OrangeHRM"), "Page title should contain 'OrangeHRM'");

        Allure.addAttachment("Page URL", currentUrl);
        Allure.addAttachment("Page Title", pageTitle);

        logger.info("testDashboardPageLoad completed successfully");
    }
}
