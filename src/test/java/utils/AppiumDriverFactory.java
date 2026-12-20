package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

public class AppiumDriverFactory {

    public static AndroidDriver createDriver() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(ConfigReader.get("appium.platformName"));
        options.setDeviceName(ConfigReader.get("appium.deviceName"));
        options.setAppPackage(ConfigReader.get("appium.appPackage"));
        options.setAppActivity(ConfigReader.get("appium.appActivity"));
        options.setAutomationName(ConfigReader.get("appium.automationName"));
        options.setNoReset(ConfigReader.getBoolean("appium.noReset"));
        options.setNewCommandTimeout(Duration.ofSeconds(120));

        URL serverUrl;
        try {
            serverUrl = URI.create(ConfigReader.get("appium.server.url")).toURL();
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URL", e);
        }

        AndroidDriver driver = new AndroidDriver(serverUrl, options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO); // только явные ожидания
        return driver;
    }
}