package com.grid.tests;

import com.grid.base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Sample Test Suite")
@Feature("Basic Functionality")
public class SampleTest extends BaseTest {

    @Test(description = "Verify page title")
    @Description("This test verifies that the page title is not empty")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Page Title Verification")
    public void verifyPageTitle() {
        logger.info("Executing verifyPageTitle test");

        String title = getDriver().getTitle();
        logger.info("Page title: " + title);

        Assert.assertFalse(title.isEmpty(), "Page title should not be empty");

        Allure.step("Verified page title: " + title);
    }

    @Test(description = "Verify current URL")
    @Description("This test verifies that the current URL matches expected URL")
    @Severity(SeverityLevel.NORMAL)
    @Story("URL Verification")
    public void verifyCurrentUrl() {
        logger.info("Executing verifyCurrentUrl test");

        String currentUrl = getDriver().getCurrentUrl();
        logger.info("Current URL: " + currentUrl);

        Assert.assertEquals(currentUrl, config.appUrl(), "URL should match configured app URL");

        Allure.step("Verified current URL: " + currentUrl);
    }
}
