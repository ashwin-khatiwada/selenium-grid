package com.grid.config;

import org.aeonbits.owner.Config;

@Config.Sources({"classpath:config.properties"})
public interface ConfigReader extends Config {

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("headless")
    @DefaultValue("true")
    boolean headless();

    @Key("grid.enabled")
    @DefaultValue("false")
    boolean gridEnabled();

    @Key("grid.hub.url")
    @DefaultValue("http://localhost:4444")
    String gridHubUrl();

    @Key("app.url")
    String appUrl();

    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("20")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("30")
    int pageLoadTimeout();

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("extent.report.path")
    @DefaultValue("target/extent-reports")
    String extentReportPath();

    @Key("retry.count")
    @DefaultValue("1")
    int retryCount();

    @Key("thread.count")
    @DefaultValue("3")
    int threadCount();

    @Key("orangehrm.username")
    @DefaultValue("Admin")
    String orangehrmUsername();

    @Key("orangehrm.password")
    @DefaultValue("admin123")
    String orangehrmPassword();
}
