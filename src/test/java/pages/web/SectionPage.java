package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SectionPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // h1 в хлебных крошках раздела
    private final By breadcrumbsH1 = By.cssSelector("div.breadcrumbs h1");

    public SectionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public String getBreadcrumbsH1Text() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumbsH1))
                .getText().trim();
    }

    public boolean isBreadcrumbsH1Displayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumbsH1)).isDisplayed();
    }
}