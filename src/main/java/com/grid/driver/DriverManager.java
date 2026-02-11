package com.grid.driver;

import com.grid.config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final ConfigReader config = ConfigFactory.create(ConfigReader.class);

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(String browser) {
        WebDriver webDriver;

        if (config.gridEnabled()) {
            webDriver = createRemoteDriver(browser);
        } else {
            webDriver = createLocalDriver(browser);
        }

        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.implicitWait()));
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(config.pageLoadTimeout()));
        webDriver.manage().window().maximize();

        driver.set(webDriver);
    }

    private static WebDriver createLocalDriver(String browser) {
        return switch (browser.toLowerCase()) {
            case "chrome" -> {
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (config.headless()) {
                    chromeOptions.addArguments("--headless=new");
                }
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                yield new ChromeDriver(chromeOptions);
            }
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (config.headless()) {
                    firefoxOptions.addArguments("--headless");
                }
                yield new FirefoxDriver(firefoxOptions);
            }
            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (config.headless()) {
                    edgeOptions.addArguments("--headless");
                }
                yield new EdgeDriver(edgeOptions);
            }
            default -> throw new IllegalArgumentException("Browser not supported: " + browser);
        };
    }

    private static WebDriver createRemoteDriver(String browser) {
        try {
            return switch (browser.toLowerCase()) {
                case "chrome" -> {
                    ChromeOptions chromeOptions = new ChromeOptions();
                    if (config.headless()) {
                        chromeOptions.addArguments("--headless=new");
                    }
                    chromeOptions.addArguments("--disable-notifications");
                    chromeOptions.addArguments("--disable-popup-blocking");
                    yield new RemoteWebDriver(new URL(config.gridHubUrl()), chromeOptions);
                }
                case "firefox" -> {
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    if (config.headless()) {
                        firefoxOptions.addArguments("--headless");
                    }
                    yield new RemoteWebDriver(new URL(config.gridHubUrl()), firefoxOptions);
                }
                case "edge" -> {
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (config.headless()) {
                        edgeOptions.addArguments("--headless");
                    }
                    yield new RemoteWebDriver(new URL(config.gridHubUrl()), edgeOptions);
                }
                default -> throw new IllegalArgumentException("Browser not supported: " + browser);
            };
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Grid Hub URL: " + config.gridHubUrl(), e);
        }
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
