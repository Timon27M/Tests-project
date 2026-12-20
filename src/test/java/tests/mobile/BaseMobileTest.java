package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.AppiumDriverFactory;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        driver = AppiumDriverFactory.createDriver();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}