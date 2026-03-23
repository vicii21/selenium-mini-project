package com.miniproject.tests;

import com.miniproject.config.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.miniproject.pages.GoogleHomePage;
import com.miniproject.pages.GoogleResultsPage;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    protected GoogleHomePage openGoogleHome() {
        GoogleHomePage homePage = new GoogleHomePage(driver);
        homePage.open();
        return homePage;
    }

    protected GoogleResultsPage searchGoogle(String query) {
        GoogleHomePage homePage = openGoogleHome();
        return homePage.searchFor(query);
    }

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        // Headless mode for CI - set via system property: -Dheadless=true
        if ("true".equals(System.getProperty("headless"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(Config.getImplicitWaitSeconds()));
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(Config.getPageLoadTimeoutSeconds()));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
