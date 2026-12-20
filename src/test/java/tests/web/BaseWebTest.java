package tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.web.HomePage;
import utils.ConfigReader;
import utils.WebDriverFactory;

import java.time.Duration;

public abstract class BaseWebTest {

    protected WebDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        driver = WebDriverFactory.createDriver();
    }

    @BeforeMethod(alwaysRun = true)
    public void openHome() {
        driver.get(ConfigReader.get("web.base.url"));
        // Ждём, пока редирект на Sber ID завершится и мы вернёмся на championat
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(d -> d.getCurrentUrl().contains("championat.com"));
        // Закрываем cookie и рекламу, чтобы не мешали
        new HomePage(driver).closePopupsIfPresent();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}