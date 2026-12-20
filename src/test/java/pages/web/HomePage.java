package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By logoLink = By.cssSelector(".header-logo__link");
    private final By navMenu = By.cssSelector(".header-nav");
    private final By footballMenuItem = By.cssSelector("ul.header-menu > li._football > a.header-menu-item__link");
    private final By hockeyMenuItem = By.cssSelector("ul.header-menu > li._hockey > a.header-menu-item__link");
    private final By topNewsBlock = By.cssSelector("div.top-news");
    private final By newsItems = By.cssSelector("div.top-news li.news-item");
    private final By newsTitles = By.cssSelector("div.top-news li.news-item a.news-item__title");
    private final By livetableTodayTab = By.xpath(
            "//div[contains(@class,'livetable-bar')]//a[contains(@class,'tabs-item')][.//span[contains(text(),'Сегодня')]]");

    // Попапы
    private final By cookieCloseBtn = By.cssSelector("div.cookie-popup__btn.js-cookie-popup-close");
    private final By fullscreenCloseBtn = By.cssSelector("div.fullscreen-banner button.fullscreen-bar__close-btn");
    private final By fullscreenBanner = By.cssSelector("div.fullscreen-banner");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Закрывает cookie-баннер и рекламные попапы, если они есть. */
    public void closePopupsIfPresent() {
        // 1. Cookie-баннер
        try {
            WebElement cookieBtn = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(cookieCloseBtn));
            cookieBtn.click();
        } catch (Exception ignored) { }

        // 2. Fullscreen-реклама: ждём кнопку закрытия (она появляется по таймеру),
        //    если не появилась за 5 сек — скрываем баннер через JS
        try {
            WebElement closeBtn = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(fullscreenCloseBtn));
            closeBtn.click();
        } catch (Exception ignored) {
            hideAdContainersViaJs();
        }

        // 3. На всякий случай скрываем оставшиеся рекламные контейнеры через JS
        hideAdContainersViaJs();
    }

    private void hideAdContainersViaJs() {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(
                    "document.querySelectorAll('.fullscreen-wrapper, .fullscreen-banner, " +
                            ".js-bp-popup, .js-bp-fullscreen, .js-bpm-fullscreen, .js-bpm-supertop')" +
                            ".forEach(e => e.style.display='none');"
            );
        } catch (Exception ignored) { }
    }

    public boolean isLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoLink)).isDisplayed();
    }

    public boolean isNavMenuDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(navMenu)).isDisplayed();
    }

    public boolean isTopNewsBlockDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(topNewsBlock)).isDisplayed();
    }

    public List<WebElement> getNewsItems() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(newsItems));
        return driver.findElements(newsItems).stream()
                .filter(WebElement::isDisplayed)
                .toList();
    }

    public String getFirstNewsTitle() {
        // Ждём, пока появятся все новости (включая скрытые вкладки)
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(newsTitles));
        // Берём первую ВИДИМУЮ новость
        List<WebElement> titles = driver.findElements(newsTitles);
        for (WebElement t : titles) {
            if (t.isDisplayed()) {
                return t.getText().trim();
            }
        }
        throw new RuntimeException("Не найдено ни одной видимой новости в div.top-news");
    }

    public void clickFootballMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(footballMenuItem)).click();
    }

    public void clickHockeyMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(hockeyMenuItem)).click();
    }

    public void clickLivetableTodayTab() {
        wait.until(ExpectedConditions.elementToBeClickable(livetableTodayTab)).click();
    }

    public void clickFirstNews() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(newsTitles));
        List<WebElement> titles = driver.findElements(newsTitles);
        for (WebElement t : titles) {
            if (t.isDisplayed()) {
                t.click();
                return;
            }
        }
        throw new RuntimeException("Не найдено ни одной видимой новости для клика");
    }
}