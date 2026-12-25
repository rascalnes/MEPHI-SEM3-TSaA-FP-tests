# MEPHI-SEM3-TSaA-FP-tests

Автоматизированные тесты для веб-приложения **Interfax.ru** (Selenium + TestNG) и Android-приложения **Wikipedia** (Appium + TestNG).  
Проект объединяет веб- и мобильную части в одном Maven-репозитории с разделением пакетов `pages.web` / `pages.mobile` и `tests.web` / `tests.mobile`.

---

## Содержание

- [Стек и зависимости](#стек-и-зависимости)
- [Структура проекта](#структура-проекта)
- [Требования к окружению](#требования-к-окружению)
- [Настройка окружения](#настройка-окружения)
- [Запуск тестов](#запуск-тестов)
- [Покрытие тестами](#покрытие-тестами)
- [Отчёты](#отчёты)
- [Скриншоты результатов](#скриншоты-результатов)
- [Проверенное окружение](#проверенное-окружение)
- [Примечания и ограничения](#примечания-и-ограничения)

---

## Стек и зависимости

| Компонент               | Версия                             | Назначение                                  |
|-------------------------|------------------------------------|---------------------------------------------|
| Java (JDK)              | 17                                 | Язык и среда выполнения                     |
| Maven                   | 3.x                                | Сборка и запуск тестов                      |
| Selenium WebDriver      | 4.25.0                             | Веб-автоматизация                           |
| TestNG                  | 7.10.2                             | Организация тестов, DataProvider, suite XML |
| WebDriverManager        | 5.9.2                              | Автоматическая загрузка драйверов браузеров |
| Appium Java Client      | 9.3.0                              | Мобильная автоматизация (Android)           |
| Appium Server           | 3.9.1                              | Сервер Appium                               |
| UiAutomator2 Driver     | 8.7.3                              | Драйвер для Android                         |
| Chromium / ChromeDriver | 139.0.7258.138 / 139.0.7258.154    | Браузер для веб-тестов                      |
| Android Emulator        | API 37 (Android 17)                | Эмулятор для мобильных тестов               |
| Wikipedia APK           | `org.wikipedia` 50626-r-2026-12-16 | Тестируемое приложение                      |

---

## Структура проекта

```
MEPHI-SEM3-TSaA-FP-tests/
├── pom.xml
├── README.md
├── docs/                              # скриншоты и примеры отчётов
└── src/
    └── test/
        ├── java/
        │   └── ru/nes/
        │       ├── pages/
        │       │   ├── web/
        │       │   │   ├── BasePage.java
        │       │   │   ├── HomePage.java
        │       │   │   ├── SearchResultsPage.java
        │       │   │   └── NewsPage.java
        │       │   └── mobile/
        │       │       ├── BaseScreen.java
        │       │       ├── MainScreen.java
        │       │       ├── SearchScreen.java
        │       │       └── ArticleScreen.java
        │       ├── tests/
        │       │   ├── web/
        │       │   │   └── InterfaxWebTests.java
        │       │   └── mobile/
        │       │       └── WikipediaMobileTests.java
        │       └── utils/
        │           ├── ConfigReader.java
        │           ├── WebDriverFactory.java
        │           └── AppiumDriverFactory.java
        └── resources/
            ├── config.properties
            ├── testng-web.xml
            ├── testng-mobile.xml
            └── testng-all.xml
```

---

## Требования к окружению

### Общее
- JDK 17+ (`java -version`)
- Maven 3.8+ (`mvn -v`)
- Git

### Для веб-тестов
- Chromium / Chrome 139.x (`chromium --version` или `google-chrome --version`)
- ChromeDriver 139.x, совместимый с установленным браузером
- Linux/macOS/Windows

### Для мобильных тестов
- Node.js 22.x (рекомендуется `^22.22.2`) и npm 10+
- Appium Server 3.9.1 (`npm install -g appium`)
- Драйвер `uiautomator2@8.7.3` (`appium driver install uiautomator2`)
- Android SDK + эмулятор (AVD) или реальное устройство
- Переменные окружения `ANDROID_HOME` / `ANDROID_SDK_ROOT`, указывающие на Android SDK
- Установленный APK Wikipedia (`org.wikipedia`) на эмуляторе/устройстве
- Запущенный Appium Server на `http://127.0.0.1:4723`

---

## Настройка окружения

### 1. JDK и Maven

```bash
java -version    # 17+
mvn -v           # 3.8+
```

### 2. Веб-часть

Убедитесь, что установлен Chromium 139 и соответствующий ChromeDriver.  
В проекте используется явное указание бинарника (`/usr/bin/chromium`) и ChromeDriver подхватывается через WebDriverManager.

Проверка:
```bash
chromium --version
chromedriver --version
```

### 3. Мобильная часть

#### 3.1. Node.js и Appium

```bash
node -v                     # ^22.22.2
npm install -g appium
appium -v                   # 3.9.1
appium driver install uiautomator2
appium driver list          # uiautomator2@8.7.3
```

#### 3.2. Android SDK и эмулятор

- Установите Android Studio и Android SDK (обычно `~/Android/Sdk`).
- Создайте AVD (например, Pixel с API 37) и запустите его.
- Проверьте:
  ```bash
  adb devices
  # emulator-5554	device
  ```

#### 3.3. APK Wikipedia

Установите APK на эмулятор (или из библиотеки Google Play):
```bash
adb install /path/to/wikipedia.apk
adb shell pm list packages | grep wikipedia
# package:org.wikipedia
```

Проверьте активность:
```bash
adb shell dumpsys package org.wikipedia | grep -A2 "MAIN"
# org.wikipedia/.main.MainActivity
```

#### 3.4. Запуск Appium Server

Appium должен видеть Android SDK. Задайте переменные (если еще не заданы) и запустите сервер:

```bash
export ANDROID_HOME=$HOME/Android/Sdk
export ANDROID_SDK_ROOT=$ANDROID_HOME
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator
appium
```

Ожидаемый вывод:
```
[Appium] Welcome to Appium v3.9.1
[Appium] Appium REST http interface listener started on http://0.0.0.0:4723
```

> Если Appium установлен под `root`, запускайте сервер в сессии root, предварительно экспортировав `ANDROID_HOME` (см. выше).  
> Для воспроизводимости можно прописать `export`-строки в `~/.bashrc`.

---

## Запуск тестов

Все команды выполняются из корня проекта.

### Веб-тесты (по умолчанию)

```bash
mvn clean test
```

По умолчанию используется `src/test/resources/testng-web.xml` (см. свойство `suiteXmlFile` в `pom.xml`).

### Мобильные тесты

```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng-mobile.xml
```

Перед запуском убедитесь, что:
- запущен Appium Server (`http://127.0.0.1:4723`);
- запущен эмулятор и `adb devices` показывает `emulator-5554`;
- установлено приложение Wikipedia (`org.wikipedia`).

### Все тесты подряд

```bash
mvn clean test -DsuiteXmlFile=src/test/resources/testng-all.xml
```

> Для запуска `testng-all.xml` одновременно должны быть доступны и Chromium, и Appium + эмулятор.

### Параметры

Основные параметры задаются в `src/test/resources/config.properties`:

```properties
# Web
base.url=https://www.interfax.ru/
browser=chrome
headless=false
web.timeout.seconds=20

# Mobile
appium.url=http://127.0.0.1:4723
device.name=emulator-5554
platform.name=Android
platform.version=17
app.package=org.wikipedia
app.activity=org.wikipedia.main.MainActivity
mobile.timeout.seconds=20
```

---

## Покрытие тестами

### Веб-тесты — `ru.nes.tests.web.InterfaxWebTests` (11 тестов)

| №   | Метод                                                                                    | Что проверяет                                      |
|-----|------------------------------------------------------------------------------------------|----------------------------------------------------|
| 1   | `homePageTitleIsNotEmpty`                                                                | Заголовок главной страницы не пустой               |
| 2   | `searchContainerIsPresent`                                                               | Форма поиска присутствует в DOM                    |
| 3   | `searchInputIsDisplayedAfterExpand`                                                      | Поле поиска отображается после раскрытия формы     |
| 4   | `menuLinksArePresent`                                                                    | В меню есть ссылки                                 |
| 5   | `newsLinksArePresent`                                                                    | На главной есть новостные ссылки                   |
| 6   | `searchReturnsResults`                                                                   | Поиск «Москва» возвращает результаты               |
| 7–9 | `searchReturnsResultsForMultipleQueries` (DataProvider: `Москва`, `Россия`, `экономика`) | Поиск по нескольким запросам возвращает результаты |
| 10  | `sectionPageOpensWithTitle`                                                              | Раздел `/russia/` открывается и имеет заголовок    |
| 11  | `menuClickNavigatesToSection`                                                            | Клик по пункту меню меняет URL                     |

Реализован Page Object (`BasePage`, `HomePage`, `SearchResultsPage`, `NewsPage`), ожидания `WebDriverWait`, параметризация через `DataProvider`.

### Мобильные тесты — `ru.nes.tests.mobile.WikipediaMobileTests` (3 теста)

| № | Метод                             | Что проверяет                                                                                             |
|---|-----------------------------------|-----------------------------------------------------------------------------------------------------------|
| 1 | `mainScreenIsDisplayed`           | Главный экран и вкладка Search отображаются                                                               |
| 2 | `searchArticleAndOpen`            | Поиск «Java», открытие первой статьи, непустой заголовок                                                  |
| 3 | `scrollArticleToSectionAndVerify` | Прокрутка статьи до раздела (`Etymology`/`Geography`/`History`/`Administration`) и проверка его видимости |

Реализованы Page Object-классы (`BaseScreen`, `MainScreen`, `SearchScreen`, `ArticleScreen`), явные ожидания, обработка Compose-элементов и подсказки «Got it».

---

## Отчёты

После запуска Surefire формирует отчёты в:

```
target/surefire-reports/
```

Открыть HTML-отчёт:
```bash
xdg-open target/surefire-reports/index.html
```
Или откройте `index.html` в браузере.

Также в консоли выводится сводка:
```
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## Скриншоты результатов

### Веб-тесты (11/11 passed)

![Web suite: 11 methods passed](docs/web-suite-results.png)

![Web suite: times](docs/web-suite-times.png)

![Web suite: chronological view](docs/web-suite-chronological.png)

### Мобильные тесты (3/3 passed)

![Mobile suite: 3 methods passed](docs/mobile-suite-results.png)

![Mobile suite: 3 methods passed](docs/mobile-suite-times.png)

![Mobile suite: 3 methods passed](docs/mobile-suite-chronological.png)

### Консольный вывод (веб и мобильные тесты)

![Maven build success: web](docs/maven-web-success.png)

![Maven build success: mobile](docs/maven-mobile-success.png)

---

## Проверенное окружение

| Параметр      | Значение                                                             |
|---------------|----------------------------------------------------------------------|
| ОС            | Linux (Alt Linux, kernel 6.1)                                        |
| JDK           | 17 (сборка), runtime Maven — 21 (совместимо)                         |
| Maven         | 3.x                                                                  |
| Браузер       | Chromium 139.0.7258.138                                              |
| ChromeDriver  | 139.0.7258.154                                                       |
| Appium Server | 3.9.1                                                                |
| UiAutomator2  | 8.7.3                                                                |
| Эмулятор      | `emulator-5554`, Android API 37 (Android 17), `sdk_gphone16k_x86_64` |
| Wikipedia APK | `org.wikipedia` 50626-r-2026-12-16                                   |
| Веб-сайт      | https://www.interfax.ru/                                             |

---

## Примечания и ограничения

1. **CDP-предупреждение Selenium.** При запуске Chromium 139 Selenium 4.25 выводит `WARNING: Unable to find CDP implementation matching 139`. Предупреждение не влияет на выполнение тестов (используются стандартные WebDriver-команды).
2. **Сеть для мобильных тестов.** Тесты Wikipedia требуют доступ к `en.wikipedia.org` с эмулятора. При нестабильной сети возможны падения на загрузке статьи — это внешняя сетевая проблема, а не ошибка тестов.
3. **Состояние приложения.** В `AppiumDriverFactory` используется `noReset=true`, чтобы не проходить онбординг при каждом запуске. Перед каждым тестом вызывается `MainScreen.goToHome()`, который возвращает приложение на главную.
4. **Appium и `ANDROID_HOME`.** Если Appium запущен под `root`, переменные `ANDROID_HOME`/`ANDROID_SDK_ROOT` должны быть заданы в сессии root до старта сервера.
5. **Прокрутка статьи.** В `ArticleScreen.scrollToSection()` используется `mobile: swipeGesture` с `direction: "up"` и fallback на `scrollGesture`. Проверка останавливается на первом видимом разделе (`Etymology`, `Geography`, `History` или `Administration`), что делает тест устойчивым к вариациям вёрстки.
6. **Онбординг и подсказки.** В мобильных тестах предусмотрено закрытие подсказки «Got it» (`Customize your toolbar`), если она появляется.