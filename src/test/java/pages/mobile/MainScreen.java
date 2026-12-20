package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainScreen {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Нижняя навигация
    private final By navBar = By.id("org.wikipedia:id/main_nav_bar");
    private final By searchTab = By.xpath("//*[@text='Search']");
    private final By homeTab = By.xpath("//*[@text='Home']");
    private final By savedTab = By.xpath("//*[@text='Saved']");

    // Контент ленты
    private final By forYouTab = By.xpath("//*[@text='For you']");
    private final By communityTab = By.xpath("//*[@text='Community']");
    private final By topRead = By.xpath("//*[@text='Top read']");
    private final By languageButton = By.xpath("//*[@text='EN']");

    public MainScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navBar)).isDisplayed();
    }

    public boolean isSearchTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchTab)).isDisplayed();
    }

    public boolean isForYouTabDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(forYouTab)).isDisplayed();
    }

    public boolean isTopReadDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(topRead)).isDisplayed();
    }

    public String getLanguageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(languageButton)).getText().trim();
    }

    public void clickSearchTab() {
        wait.until(ExpectedConditions.elementToBeClickable(searchTab)).click();
    }

    public void clickHomeTab() {
        wait.until(ExpectedConditions.elementToBeClickable(homeTab)).click();
    }

    public void clickLanguageButton() {
        wait.until(ExpectedConditions.elementToBeClickable(languageButton)).click();
    }
}