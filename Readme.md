Перенос проекта

1) git clone https://github.com/Timon27M/Tests-project

2) cd Tests-project

3) mvn clean compile test-compile

# Автотесты для веб-сайта Championat.com и Android-приложения Wikipedia

Проект содержит автоматизированные UI-тесты для:
- **веб-сайта** [Championat.com](https://www.championat.com/) — с использованием Selenium WebDriver + TestNG + Page Object Model;
- **мобильного приложения Wikipedia** (Android) — с использованием Appium Java Client + TestNG.

Тесты разделены по пакетам и запускаются отдельно для веб- и мобильной части.

### Переменные окружения (Windows)

```powershell
ANDROID_HOME = C:\Users\<user>\AppData\Local\Android\Sdk
ANDROID_SDK_ROOT = C:\Users\<user>\AppData\Local\Android\Sdk
```
В PATH должны быть:

    %ANDROID_HOME%\platform-tools (для adb)

    %ANDROID_HOME%\emulator (для emulator)

    %ANDROID_HOME%\tools

    %ANDROID_HOME%\tools\bin

## Перед Web тестами

- Установлен Google Chrome.
- Драйвер Chrome загружается автоматически через WebDriverManager (интернет нужен при первом запуске).

## Запуск тестов 

````
mvn test -Pweb

или напрямую

mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml
````

## Что происходит

- Открывается Chrome (не headless по умолчанию — см. web.headless в config.properties).
- Выполняются 7 веб-сценариев (см. ниже).
- Отчёт сохраняется в target/surefire-reports/
### Важно: тесты выполняются долго (> 7 минут) из-за перриодически всплывающей рекламы на сайте, Поэтому большие таймауты между тестами.

## Web Тесты

Тест 1 — Открытие главной страницы
Открываем https://www.championat.com/. Проверяем, что title содержит «Чемпионат», а на странице отображаются логотип (.header-logo__link) и меню навигации (.header-nav). Перед проверками закрываем cookie-баннер и рекламные попапы, чтобы они не мешали.

Тест 2 — Переход в раздел «Футбол» по меню
Со главной кликаем по пункту меню «Футбол» (ul.header-menu > li._football > a.header-menu-item__link). Проверяем, что URL содержит /football/, а заголовок раздела (div.breadcrumbs h1) равен «Футбол России и мира» (сравнение без учёта регистра, т.к. на сайте текст капсом).

Тест 3 — Переход в раздел «Хоккей» по меню
Со главной кликаем по пункту меню «Хоккей» (ul.header-menu > li._hockey > a.header-menu-item__link). Проверяем, что URL содержит /hockey/, а div.breadcrumbs h1 отображается и не пустой (точный текст не проверяем — он может меняться).

Тест 4 — Открытие новости из ленты раздела «Футбол»
Переходим в раздел «Футбол», закрываем попапы, берём первую видимую новость из div.top-news li.news-item a.news-item__title (фильтруем скрытые вкладки через isDisplayed()), запоминаем заголовок и кликаем. Проверяем, что URL содержит /news-, а на странице новости есть непустой h1.

Тест 5 — Навигация «назад»
Со главной переходим в раздел «Футбол», затем вызываем driver.navigate().back(). Проверяем, что вернулись на главную (URL = https://www.championat.com/) и логотип снова виден.

Тест 6 — Отображение ключевых элементов главной
Открываем главную и проверяем, что отображаются: логотип, меню навигации, блок новостей (div.top-news) и хотя бы одна видимая новость в ленте (li.news-item).

Тест 7 — Переход в матч-центр и открытие матча
Из раздела «Футбол» кликаем вкладку «Сегодня» в блоке матч-центра (div.livetable-bar a.tabs-item с текстом «Сегодня»). На странице матч-центра проверяем наличие матчей (a.results-item[href*='/match/']) и кликаем первый видимый матч через JS (чтобы обойти рекламный оверлей .results-item__rates). Проверяем, что URL содержит /match/, а на странице матча есть непустой h1 (при необходимости переключаемся на новую вкладку).


## Перед Mobile тестами
- запустить эмулятор:
````
emulator -avd Medium_Phone_API_37.0
````

- Проверить, что эмулятор онлайн
````
adb devices
````

- Установить Wikipedia (если ещё не установлена):

  через Play Store на эмуляторе, или

  через APK: adb install <path-to-wikipedia.apk>.

Проверка: adb shell pm list packages | findstr wikipedia → package:org.wikipedia

- Запустить Appium Server (в отдельном окне):
````
appium
````
- Убедиться, что Wikipedia открыта на главном экране

## Запуск тестов

````
mvn test -Pmobile

или напрямую:

mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml
````

### Важно: При необходимости изменить данные на свои:

````
appium.server.url=http://127.0.0.1:4723
appium.platformName=Android
appium.deviceName=emulator-5554
appium.appPackage=org.wikipedia
appium.appActivity=org.wikipedia.main.MainActivity
appium.automationName=UiAutomator2
appium.noReset=true

````

## Mobile Тесты

Тест 1 — Главный экран Wikipedia
Запускаем приложение Wikipedia на эмуляторе Android и ждём загрузки главного экрана. Проверяем, что отображается нижняя навигационная панель (org.wikipedia:id/main_nav_bar), а также вкладки «Search» и «For you». Это базовый smoke-тест: если он проходит, приложение запустилось и основной UI доступен. Если падает — значит, приложение не на переднем плане или не загрузилось.

Тест 2 — Поиск статьи и открытие результата
На главном экране нажимаем вкладку «Search» в нижней навигации, затем кликаем по «Search Wikipedia» (search_text_view), чтобы открыть поле ввода. Вводим запрос «Java» в search_src_text и ждём появления результатов в fragment_search_results. Берём заголовок первого видимого результата (в нашем случае «Java») и кликаем именно по нему через XPath по тексту. Проверяем, что открылся экран статьи: есть WebView (page_web_view), тулбар (page_toolbar) и кнопка «Save» (page_save).

Тест 3 — Отображение языка на главном экране
На главном экране проверяем, что отображается текущий язык приложения — текст «EN» (элемент languageButton). Убеждаемся, что текст не пустой и содержит код языка (например, «EN»). Это проверяет, что языковые настройки приложения корректно отображаются в UI. Сценарий стабилен, так как язык на главном экране присутствует всегда.

# Отчёты

После запуска тестов отчёты Surefire доступны в:
text

target/surefire-reports/

    index.html — сводный HTML-отчёт (открыть в браузере).

    TestSuite.txt / *.xml — текстовые/XML отчёты по каждому тесту.

Также в консоли Maven выводится итог: Tests run: N, Failures: F, Errors: E, Skipped: S.

Проверено на

- ОС	Windows 11
- JDK	21.0.8
- Maven	3.9.11
- Chrome	159.0.8154.112
- Appium Server	3.9.1
- Appium драйвер	uiautomator2@8.7.3
- Эмулятор	Medium_Phone_API_37.0 (Android 17 / API 37, 1080x2400)
- Wikipedia	org.wikipedia (актуальная из Play Store)

