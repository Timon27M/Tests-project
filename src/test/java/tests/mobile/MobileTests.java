package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.ArticleScreen;
import pages.mobile.MainScreen;
import pages.mobile.SearchScreen;

public class MobileTests extends BaseMobileTest {

    // 1. Главный экран отображается
    @Test(description = "Главный экран Wikipedia отображается: нижняя навигация и вкладки")
    public void testMainScreenDisplayed() {
        MainScreen main = new MainScreen(driver);
        Assert.assertTrue(main.isDisplayed(), "Нижняя навигация должна отображаться");
        Assert.assertTrue(main.isSearchTabDisplayed(), "Вкладка 'Search' должна отображаться");
        Assert.assertTrue(main.isForYouTabDisplayed(), "Вкладка 'For you' должна отображаться");
    }

    // 2. Поиск статьи и открытие результата
    @Test(description = "Поиск статьи по запросу и открытие первого результата")
    public void testSearchAndOpenArticle() {
        MainScreen main = new MainScreen(driver);
        main.clickSearchTab();

        SearchScreen search = new SearchScreen(driver);
        Assert.assertTrue(search.isSearchTextViewDisplayed(),
                "Экран поиска должен отображаться ('Search Wikipedia')");

        search.clickSearchTextView();
        Assert.assertTrue(search.isSearchInputDisplayed(),
                "Поле ввода поиска должно отображаться");

        search.enterSearchQuery("Java");

        String firstResult = search.getFirstResultTitle();
        Assert.assertFalse(firstResult.isEmpty(), "Заголовок первого результата не должен быть пустым");
        System.out.println("[MobileTest] First result title: " + firstResult);

        // Кликаем именно по заголовку первого результата
        search.clickResultByTitle(firstResult);

        ArticleScreen article = new ArticleScreen(driver);
        Assert.assertTrue(article.isArticleDisplayed(),
                "Экран статьи должен отображаться (WebView + тулбар)");
        Assert.assertTrue(article.isSaveButtonDisplayed(),
                "Кнопка 'Save' на статье должна отображаться");
    }
    // 3. Проверка языка на главном экране
    @Test(description = "На главном экране отображается текущий язык (EN)")
    public void testLanguageDisplayed() {
        MainScreen main = new MainScreen(driver);
        String lang = main.getLanguageText();
        Assert.assertFalse(lang.isEmpty(), "Текст языка не должен быть пустым");
        Assert.assertTrue(lang.equalsIgnoreCase("EN") || lang.length() >= 2,
                "Язык должен быть указан (например, EN), а получили: " + lang);
    }
}