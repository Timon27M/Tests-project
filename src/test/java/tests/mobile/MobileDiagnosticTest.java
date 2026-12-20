package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.nio.file.Files;
import java.nio.file.Path;

public class MobileDiagnosticTest extends BaseMobileTest {

    @Test(description = "Диагностика: открываем статью и сохраняем page source")
    public void printArticleHierarchy() throws Exception {
        AndroidDriver driver = this.driver;

        // 1. Вкладка Search
        driver.findElement(By.xpath("//*[@text='Search']")).click();
        Thread.sleep(1500);

        // 2. Клик по "Search Wikipedia"
        driver.findElement(By.id("org.wikipedia:id/search_text_view")).click();
        Thread.sleep(1500);

        // 3. Ввод запроса
        driver.findElement(By.id("org.wikipedia:id/search_src_text")).sendKeys("Java");
        Thread.sleep(3000);

        // 4. Клик по первому результату (TextView с текстом "Java" внутри fragment_search_results)
        driver.findElement(By.xpath(
                "//android.widget.FrameLayout[@resource-id='org.wikipedia:id/fragment_search_results']" +
                        "//android.widget.TextView[@text='Java']")).click();
        Thread.sleep(3000); // ждём загрузку статьи

        System.out.println("=== Current activity: " + driver.currentActivity());
        String source = driver.getPageSource();
        Path out = Path.of("target", "wikipedia-article-page-source.xml");
        Files.createDirectories(out.getParent());
        Files.writeString(out, source);
        System.out.println("=== Article page source saved to: " + out.toAbsolutePath());
        System.out.println("=== Article page source length: " + source.length());
    }
}