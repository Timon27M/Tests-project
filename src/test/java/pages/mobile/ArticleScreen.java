package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ArticleScreen {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By pageWebView = By.id("org.wikipedia:id/page_web_view");
    private final By pageToolbar = By.id("org.wikipedia:id/page_toolbar");
    private final By pageSaveButton = By.id("org.wikipedia:id/page_save");

    public ArticleScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isArticleDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(pageWebView)).isDisplayed()
                    && wait.until(ExpectedConditions.visibilityOfElementLocated(pageToolbar)).isDisplayed();
        } catch (Exception e) {
            System.out.println("[ArticleScreen] page_web_view not found. Current activity: "
                    + driver.currentActivity());
            System.out.println("[ArticleScreen] Current URL: " + driver.getCurrentUrl());
            // Выводим все resource-id на экране
            List<WebElement> all = driver.findElements(By.xpath("//*[@resource-id]"));
            System.out.println("[ArticleScreen] resource-id count: " + all.size());
            for (WebElement el : all) {
                String id = el.getAttribute("resource-id");
                if (id != null && !id.isEmpty()) {
                    System.out.println("[ArticleScreen]   id=" + id);
                }
            }
            return false;
        }
    }

    public boolean isSaveButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageSaveButton)).isDisplayed();
    }
}