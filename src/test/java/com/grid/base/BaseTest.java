package com.grid.base;

import com.grid.config.ConfigReader;
import com.grid.driver.DriverManager;
import io.qameta.allure.Step;
import org.aeonbits.owner.ConfigFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected static final Logger logger = LogManager.getLogger(BaseTest.class);
    protected static final ConfigReader config = ConfigFactory.create(ConfigReader.class);

    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    @Step("Setting up browser: {browser}")
    public void setUp(@Optional String browser) {
        String browserToUse = (browser != null) ? browser : config.browser();
        logger.info("Initializing browser: " + browserToUse);
        DriverManager.setDriver(browserToUse);
        getDriver().get(config.appUrl());
    }

    @AfterMethod(alwaysRun = true)
    @Step("Tearing down browser")
    public void tearDown() {
        logger.info("Quitting browser");
        DriverManager.quitDriver();
    }

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}
