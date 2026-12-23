package ru.nes.tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import ru.nes.pages.web.HomePage;
import ru.nes.pages.web.SearchResultsPage;
import ru.nes.utils.WebDriverFactory;

import static org.testng.Assert.*;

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
    public void searchInputIsDisplayed() {
        assertTrue(homePage.isSearchInputDisplayed(), "Search input should be visible");
    }

    @Test(priority = 3)
    public void menuLinksArePresent() {
        assertTrue(homePage.getMenuLinksCount() > 0, "Menu should have links");
    }

    @Test(priority = 4)
    public void newsLinksArePresent() {
        assertTrue(homePage.hasNewsLinks(), "Home page should contain news links");
    }

    @Test(priority = 5)
    public void searchReturnsResults() {
        SearchResultsPage results = homePage.search("Москва");
        assertTrue(results.hasResults(), "Search should return at least one result");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}