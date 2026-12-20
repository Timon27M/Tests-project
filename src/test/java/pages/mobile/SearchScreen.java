package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchScreen {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By searchTextView = By.id("org.wikipedia:id/search_text_view");
    private final By searchInput = By.id("org.wikipedia:id/search_src_text");
    private final By searchResults = By.id("org.wikipedia:id/fragment_search_results");
    private final By resultTitles = By.xpath(
            "//android.widget.FrameLayout[@resource-id='org.wikipedia:id/fragment_search_results']" +
                    "//android.widget.TextView[@text!='']");

    public SearchScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isSearchTextViewDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchTextView)).isDisplayed();
    }

    public void clickSearchTextView() {
        wait.until(ExpectedConditions.elementToBeClickable(searchTextView)).click();
    }

    public boolean isSearchInputDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).isDisplayed();
    }

    public void enterSearchQuery(String query) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).sendKeys(query);
        wait.until(ExpectedConditions.presenceOfElementLocated(searchResults));
    }

    /** Возвращает текст первого видимого результата (заголовок). */
    public String getFirstResultTitle() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(resultTitles));
        List<WebElement> titles = driver.findElements(resultTitles);
        for (WebElement t : titles) {
            if (t.isDisplayed() && !t.getText().trim().isEmpty()) {
                return t.getText().trim();
            }
        }
        throw new RuntimeException("Не найдено ни одного результата поиска");
    }

    /** Кликает по результату с указанным текстом (заголовку). */
    public void clickResultByTitle(String title) {
        By resultByTitle = By.xpath(
                "//android.widget.FrameLayout[@resource-id='org.wikipedia:id/fragment_search_results']" +
                        "//android.widget.TextView[@text='" + title + "']");
        wait.until(ExpectedConditions.elementToBeClickable(resultByTitle)).click();
    }
}