package tests.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.*;
import utils.ConfigReader;

public class WebTests extends BaseWebTest {

    // 1. Открытие главной
    @Test(description = "Главная страница открывается, title и ключевые элементы отображаются")
    public void testHomePageOpens() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(driver.getTitle().contains("Чемпионат"),
                "Title должен содержать 'Чемпионат', а получили: " + driver.getTitle());
        Assert.assertTrue(home.isLogoDisplayed(), "Логотип должен отображаться");
        Assert.assertTrue(home.isNavMenuDisplayed(), "Меню навигации должно отображаться");
    }

    // 2. Переход в раздел "Футбол" по меню
    @Test(description = "Клик по пункту меню 'Футбол' открывает корректный раздел")
    public void testFootballMenuNavigation() {
        HomePage home = new HomePage(driver);
        home.clickFootballMenu();

        Assert.assertTrue(driver.getCurrentUrl().contains("/football/"),
                "URL должен содержать '/football/', а получили: " + driver.getCurrentUrl());

        SectionPage section = new SectionPage(driver);
        Assert.assertEquals(section.getBreadcrumbsH1Text().toLowerCase(), "футбол россии и мира",
                "Заголовок раздела должен быть 'Футбол России и мира' (без учёта регистра)");
    }

    // 3. Переход в раздел "Хоккей" по меню
    @Test(description = "Клик по пункту меню 'Хоккей' открывает корректный раздел")
    public void testHockeyMenuNavigation() {
        HomePage home = new HomePage(driver);
        home.clickHockeyMenu();

        Assert.assertTrue(driver.getCurrentUrl().contains("/hockey/"),
                "URL должен содержать '/hockey/', а получили: " + driver.getCurrentUrl());

        SectionPage section = new SectionPage(driver);
        Assert.assertTrue(section.isBreadcrumbsH1Displayed(),
                "Заголовок раздела должен отображаться");
        Assert.assertFalse(section.getBreadcrumbsH1Text().isEmpty(),
                "Заголовок раздела не должен быть пустым");
    }

    // 4. Открытие новости из ленты на главной
    @Test(description = "Клик по первой новости в разделе 'Футбол' открывает страницу новости с заголовком")
    public void testOpenNewsFromFeed() {
        HomePage home = new HomePage(driver);
        home.clickFootballMenu();
        Assert.assertTrue(driver.getCurrentUrl().contains("/football/"),
                "Должны были перейти в раздел 'Футбол'");

        home.closePopupsIfPresent();

        // --- ОТЛАДКА ---
        System.out.println("[DEBUG] URL: " + driver.getCurrentUrl());
        System.out.println("[DEBUG] top-news count: " + driver.findElements(By.cssSelector("div.top-news")).size());
        System.out.println("[DEBUG] news-item count: " + driver.findElements(By.cssSelector("li.news-item")).size());
        System.out.println("[DEBUG] news-item__title count: " + driver.findElements(By.cssSelector("a.news-item__title")).size());
        System.out.println("[DEBUG] top-news innerHTML (first 500 chars): "
                + driver.findElement(By.cssSelector("div.top-news")).getAttribute("innerHTML").substring(0, Math.min(500,
                driver.findElement(By.cssSelector("div.top-news")).getAttribute("innerHTML").length())));

        String firstNewsTitle = home.getFirstNewsTitle();
        Assert.assertFalse(firstNewsTitle.isEmpty(), "Заголовок первой новости не должен быть пустым");

        home.clickFirstNews();

        Assert.assertTrue(driver.getCurrentUrl().contains("/news-"),
                "URL новости должен содержать '/news-', а получили: " + driver.getCurrentUrl());

        NewsPage news = new NewsPage(driver);
        Assert.assertTrue(news.isH1Displayed(), "H1 на странице новости должен отображаться");
        Assert.assertFalse(news.getH1Text().isEmpty(), "H1 не должен быть пустым");
    }

    // 5. Навигация "назад"
    @Test(description = "После перехода в раздел и нажатия 'назад' возвращаемся на главную")
    public void testBackNavigation() {
        HomePage home = new HomePage(driver);
        home.clickFootballMenu();
        Assert.assertTrue(driver.getCurrentUrl().contains("/football/"),
                "Должны были перейти в раздел 'Футбол'");

        driver.navigate().back();

        Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.get("web.base.url"),
                "После 'назад' должны вернуться на главную");
        Assert.assertTrue(new HomePage(driver).isLogoDisplayed(),
                "Логотип на главной должен быть виден");
    }

    // 6. Отображение ключевых элементов главной
    @Test(description = "На главной отображаются логотип, меню, блок новостей и хотя бы одна новость")
    public void testHomeKeyElementsDisplayed() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isLogoDisplayed(), "Логотип должен отображаться");
        Assert.assertTrue(home.isNavMenuDisplayed(), "Меню навигации должно отображаться");
        Assert.assertTrue(home.isTopNewsBlockDisplayed(), "Блок новостей должен отображаться");
        Assert.assertFalse(home.getNewsItems().isEmpty(), "В ленте должна быть хотя бы одна новость");
    }

    // 7. Переход в матч-центр и открытие матча
    @Test(description = "Из раздела 'Футбол' переходим в матч-центр по вкладке 'Сегодня' и открываем первый матч")
    public void testOpenMatchFromMatchCenter() {
        HomePage home = new HomePage(driver);

        // Given: перешли в раздел "Футбол"
        home.clickFootballMenu();
        Assert.assertTrue(driver.getCurrentUrl().contains("/football/"),
                "Должны были перейти в раздел 'Футбол'");

        home.closePopupsIfPresent();

        // When: кликаем вкладку "Сегодня" в блоке матч-центра
        home.clickLivetableTodayTab();

        // Then: открылась страница матч-центра, есть матчи
        MatchCenterPage matchCenter = new MatchCenterPage(driver);
        Assert.assertTrue(matchCenter.hasMatches(),
                "На странице матч-центра должны быть матчи");

        // When: кликаем первый матч
        matchCenter.clickFirstMatch();

        System.out.println("[Test] After clickFirstMatch, URL = " + driver.getCurrentUrl());
        System.out.println("[Test] Window handles = " + driver.getWindowHandles());

        // Then: открылась страница матча, есть h1
        Assert.assertTrue(driver.getCurrentUrl().contains("/match/"),
                "URL должен содержать '/match/', а получили: " + driver.getCurrentUrl());

        MatchPage matchPage = new MatchPage(driver);
        Assert.assertTrue(matchPage.isH1Displayed(), "H1 на странице матча должен отображаться");
        Assert.assertFalse(matchPage.getH1Text().isEmpty(), "H1 не должен быть пустым");
    }
}