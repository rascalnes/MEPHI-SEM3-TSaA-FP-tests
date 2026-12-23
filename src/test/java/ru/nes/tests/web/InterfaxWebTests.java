package ru.nes.tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import ru.nes.pages.web.HomePage;
import ru.nes.pages.web.NewsPage;
import ru.nes.pages.web.SearchResultsPage;
import ru.nes.utils.ConfigReader;
import ru.nes.utils.WebDriverFactory;

import static org.testng.Assert.*;
import org.testng.annotations.DataProvider;

public class InterfaxWebTests {
    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        homePage = new HomePage(driver);
        homePage.open();
    }

    @Test(priority = 1)
    public void homePageTitleIsNotEmpty() {
        assertFalse(homePage.getTitle().isEmpty(), "Title should not be empty");
    }

    @Test(priority = 2)
    public void searchContainerIsPresent() {
        assertTrue(homePage.isSearchContainerPresent(), "Search container should be present");
    }

    @Test(priority = 3)
    public void searchInputIsDisplayedAfterExpand() {
        assertTrue(homePage.isSearchInputDisplayed(),
                "Search input should be visible after expanding search form");
    }

    @Test(priority = 4)
    public void menuLinksArePresent() {
        assertTrue(homePage.getMenuLinksCount() > 0, "Menu should have links");
    }

    @Test(priority = 5)
    public void newsLinksArePresent() {
        assertTrue(homePage.hasNewsLinks(), "Home page should contain news links");
    }

    @Test(priority = 6)
    public void searchReturnsResults() {
        homePage.open(); // вернуться на главную, если предыдущий тест что-то изменил
        SearchResultsPage results = homePage.search("Москва");
        assertTrue(results.hasResults(), "Search should return at least one result");
    }

    @Test(priority = 7, dataProvider = "searchQueries")
    public void searchReturnsResultsForMultipleQueries(String query) {
        homePage.open();
        SearchResultsPage results = homePage.search(query);
        assertTrue(results.hasResults(),
                "Search for '" + query + "' should return at least one result");
    }

    @Test(priority = 8)
    public void sectionPageOpensWithTitle() {
        NewsPage page = homePage.openSection("russia/");
        assertTrue(page.isTitleDisplayed(), "Section page should have a title");
        assertFalse(page.getPageTitle().isEmpty(), "Section title should not be empty");
    }

    @Test(priority = 9)
    public void menuClickNavigatesToSection() {
        homePage.open();
        String newUrl = homePage.clickFirstMenuLinkAndGetNewUrl();
        assertNotEquals(newUrl, ConfigReader.get("base.url"),
                "URL should change after menu click");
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

    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][] {
                {"Москва"},
                {"Россия"},
                {"экономика"}
        };
    }
}