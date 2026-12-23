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
    }

    @Test(priority = 1)
    public void mainScreenIsDisplayed() {
        assertTrue(mainScreen.isMainScreenDisplayed(), "Main screen should be displayed");
    }

    @Test(priority = 2)
    public void searchArticleAndOpen() {
        SearchScreen search = mainScreen.openSearch();
        search.typeQuery("Java");
        ArticleScreen article = search.openFirstResult();
        assertTrue(article.isTitleDisplayed(), "Article title should be displayed");
        assertFalse(article.getArticleTitle().isEmpty(), "Title should not be empty");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}