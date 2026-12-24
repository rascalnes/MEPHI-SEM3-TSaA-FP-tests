package ru.nes.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import ru.nes.pages.mobile.ArticleScreen;
import ru.nes.pages.mobile.MainScreen;
import ru.nes.pages.mobile.SearchScreen;
import ru.nes.utils.AppiumDriverFactory;

import static org.testng.Assert.*;

public class WikipediaMobileTests {
    private AndroidDriver driver;
    private MainScreen mainScreen;

    @BeforeClass
    public void setUp() {
        driver = AppiumDriverFactory.createDriver();
        mainScreen = new MainScreen(driver);
        mainScreen.goToHome();
    }

    @Test(priority = 1)
    public void mainScreenIsDisplayed() {
        assertTrue(mainScreen.isMainScreenDisplayed(),
                "Main screen (bottom nav) should be displayed");
        assertTrue(mainScreen.isSearchTabDisplayed(),
                "Search tab should be visible on main screen");
    }

    @Test(priority = 2)
    public void searchArticleAndOpen() {
        SearchScreen search = mainScreen.openSearch();
        search.typeQuery("Java");
        ArticleScreen article = search.openFirstResult();
        String title = article.getArticleTitle();
        assertFalse(title.isEmpty(), "Article title should not be empty");
    }

    @Test(priority = 3)
    public void scrollArticleToEtymologyAndVerify() {
        // Возврат на главную и повторный поиск
        driver.activateApp("org.wikipedia");
        mainScreen = new MainScreen(driver);
        if (!mainScreen.isMainScreenDisplayed()) {
            // если приложение открыто на статье — перейти на Home
            driver.findElement(org.openqa.selenium.By.xpath(
                    "//android.widget.TextView[@text='Home']/..")).click();
        }
        SearchScreen search = mainScreen.openSearch();
        search.typeQuery("Java");
        ArticleScreen article = search.openFirstResult();

        article.dismissToolbarHintIfPresent();
        boolean found = article.scrollToEtymology();
        assertTrue(found, "Section 'Etymology' should be visible after scrolling");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
        }
    }
}