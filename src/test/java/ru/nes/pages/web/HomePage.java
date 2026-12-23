package ru.nes.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends BasePage {

    @FindBy(css = "input[type='search'], input[name='sword'], input.search-field")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit'], .search-button, button.search-btn")
    private WebElement searchButton;

    @FindBy(css = "nav a, .menu a, header a")
    private List<WebElement> menuLinks;

    @FindBy(css = "a[href*='/news/']")
    private List<WebElement> newsLinks;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isSearchInputDisplayed() {
        return searchInput.isDisplayed();
    }

    public SearchResultsPage search(String query) {
        searchInput.clear();
        searchInput.sendKeys(query);
        searchButton.click();
        return new SearchResultsPage(driver);
    }

    public int getMenuLinksCount() {
        return menuLinks.size();
    }

    public boolean hasNewsLinks() {
        return !newsLinks.isEmpty();
    }

    public void clickFirstMenuLink() {
        menuLinks.get(0).click();
    }
}