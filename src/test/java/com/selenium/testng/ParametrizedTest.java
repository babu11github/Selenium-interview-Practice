package com.selenium.testng;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class ParametrizedTest {
    private WebDriver driver;

    @Parameters({"browser", "url", "username", "headless"})
    @BeforeMethod
    public void setUp(
            @Optional("chrome") String browserName,
            @Optional("https://example.com") String url,
            @Optional("test.user") String username,
            @Optional("false") String headless
    ) {
        // Normalize inputs
        String browser = browserName.trim().toLowerCase();
        boolean isHeadless = Boolean.parseBoolean(headless.trim());

        switch (browser) {
            case "chrome": {
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                if (isHeadless) {
                    options.addArguments("--headless=new"); // modern headless
                    options.addArguments("--disable-gpu");
                    options.addArguments("--window-size=1920,1080");
                }
                // Hardening / stability flags (optional but useful)
                options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
                driver = new ChromeDriver(options);
                break;
            }
            case "firefox": {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                if (isHeadless) {
                    options.addArguments("-headless");
                }
                driver = new FirefoxDriver(options);
                break;
            }
            case "edge": {
                WebDriverManager.edgedriver().setup();
                EdgeOptions options = new EdgeOptions();
                if (isHeadless) {
                    options.addArguments("--headless");
                    options.addArguments("--disable-gpu");
                    options.addArguments("--window-size=1920,1080");
                }
                driver = new EdgeDriver(options);
                break;
            }
            case "safari": {
                // Safari driver is built-in on macOS (enable 'Allow Remote Automation' in Safari > Develop)
                driver = new SafariDriver();
                if (isHeadless) {
                    System.out.println("Safari headless is not supported; running in headed mode.");
                }
                break;
            }
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName +
                        ". Use chrome|firefox|edge|safari.");
        }

        // Baseline setup
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Navigate to URL and do simple sanity check
        driver.navigate().to(url);
        System.out.printf("Navigated to %s as %s (headless=%s, browser=%s)%n",
                url, username, isHeadless, browser);
        Assert.assertTrue(driver.getTitle() != null, "Page title should not be null");
    }

    @Test
    public void sampleTest() {
        // Put your test steps here
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        Assert.assertFalse(currentUrl.isEmpty(), "URL should be non-empty");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
