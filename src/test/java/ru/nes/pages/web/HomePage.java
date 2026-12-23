package ru.nes.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ru.nes.utils.ConfigReader;

import java.util.List;

public class HomePage extends BasePage {

    private static final By SEARCH_CONTAINER = By.cssSelector("div.searchSmall, div.search");
    private static final By SEARCH_INPUT = By.cssSelector("form[name='search'] input[name='phrase']");
    private static final By SEARCH_SUBMIT = By.cssSelector("form[name='search'] input[type='submit']");
    private static final By MENU_LINKS = By.cssSelector("nav a, .menu a, header a");
    private static final By NEWS_LINKS = By.cssSelector("a[href*='/news/'], a[href*='/russia/'], a[href*='/world/']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isSearchContainerPresent() {
        return !driver.findElements(SEARCH_CONTAINER).isEmpty();
    }

    public NewsPage openSection(String path) {
        driver.get(ConfigReader.get("base.url") + path);
        return new NewsPage(driver);
    }

    public String clickFirstMenuLinkAndGetNewUrl() {
        String beforeUrl = driver.getCurrentUrl();
        List<WebElement> links = driver.findElements(MENU_LINKS);
        links.get(0).click();
        wait.until(d -> !d.getCurrentUrl().equals(beforeUrl));
        return driver.getCurrentUrl();
    }

    /** Кликает по свёрнутой форме поиска, чтобы она развернулась. */
    public HomePage expandSearch() {
        WebElement container = wait.until(
                ExpectedConditions.elementToBeClickable(SEARCH_CONTAINER));
        container.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        return this;
    }

    public boolean isSearchInputDisplayed() {
        expandSearch();
        return driver.findElement(SEARCH_INPUT).isDisplayed();
    }

    public int getMenuLinksCount() {
        return driver.findElements(MENU_LINKS).size();
    }

    public boolean hasNewsLinks() {
        return !driver.findElements(NEWS_LINKS).isEmpty();
    }

    /** Разворачивает форму, вводит запрос и отправляет её. */
    public SearchResultsPage search(String query) {
        expandSearch();
        WebElement input = driver.findElement(SEARCH_INPUT);
        input.clear();
        input.sendKeys(query);
        driver.findElement(SEARCH_SUBMIT).click();
        return new SearchResultsPage(driver);
    }

//    /** Альтернатива: открыть страницу поиска напрямую через штатный URL. */
//    public SearchResultsPage openSearchDirect(String query) {
//        driver.get(ConfigReader.get("base.url") + "search/?phrase=" + query);
//        return new SearchResultsPage(driver);
//    }
//
//    public List<WebElement> getMenuLinks() {
//        return driver.findElements(MENU_LINKS);
//    }
}