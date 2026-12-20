package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MatchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Заголовок страницы матча (h1 или заголовок с названиями команд)
    private final By h1 = By.cssSelector("h1");

    public MatchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isH1Displayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(h1)).isDisplayed();
    }

    public String getH1Text() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(h1)).getText().trim();
    }
}