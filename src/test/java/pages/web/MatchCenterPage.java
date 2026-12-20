package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class MatchCenterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By matchLinks = By.cssSelector("a.results-item[href*='/match/']");

    public MatchCenterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean hasMatches() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(matchLinks));
        int count = driver.findElements(matchLinks).size();
        System.out.println("[MatchCenter] match links found: " + count);
        return count > 0;
    }

    public void clickFirstMatch() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(matchLinks));
        List<WebElement> links = driver.findElements(matchLinks);
        System.out.println("[MatchCenter] total match links: " + links.size());

        WebElement target = null;
        for (WebElement link : links) {
            if (link.isDisplayed()) {
                target = link;
                break;
            }
        }
        if (target == null) {
            throw new RuntimeException("Не найдено ни одного видимого матча в матч-центре");
        }

        String href = target.getAttribute("href");
        System.out.println("[MatchCenter] clicking match via JS, href=" + href);

        Set<String> handlesBefore = driver.getWindowHandles();

        // Кликаем через JS — минуя рекламные оверлеи
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", target);

        // Ждём: либо изменился URL, либо открылась новая вкладка
        long deadline = System.currentTimeMillis() + 10_000;
        while (System.currentTimeMillis() < deadline) {
            Set<String> handlesNow = driver.getWindowHandles();
            if (handlesNow.size() > handlesBefore.size()) {
                System.out.println("[MatchCenter] new tab opened, switching...");
                for (String h : handlesNow) {
                    if (!handlesBefore.contains(h)) {
                        driver.switchTo().window(h);
                        System.out.println("[MatchCenter] switched to new tab URL: " + driver.getCurrentUrl());
                        return;
                    }
                }
            }
            if (driver.getCurrentUrl().contains("/match/")) {
                System.out.println("[MatchCenter] URL changed to: " + driver.getCurrentUrl());
                return;
            }
            try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        }
        System.out.println("[MatchCenter] WARNING: URL did not change. Current URL: "
                + driver.getCurrentUrl());
    }
}