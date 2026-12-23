package ru.nes.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SearchResultsPage extends BasePage {

    private static final By RESULT_LINKS =
            By.cssSelector(".search-results a, .results a, article a, a[href*='/news/']");
    private static final By PAGE_TITLE = By.cssSelector("h1, .title, .page-title");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasResults() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(RESULT_LINKS));
        return !driver.findElements(RESULT_LINKS).isEmpty();
    }

    public int getResultsCount() {
        return driver.findElements(RESULT_LINKS).size();
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_TITLE)).getText();
    }
}