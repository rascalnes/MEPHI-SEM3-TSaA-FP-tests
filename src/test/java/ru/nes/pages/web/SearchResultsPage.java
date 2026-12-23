package ru.nes.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SearchResultsPage extends BasePage {

    @FindBy(css = ".search-results a, .results a, article a")
    private List<WebElement> resultLinks;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasResults() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector(".search-results a, .results a, article a")));
        return !resultLinks.isEmpty();
    }

    public int getResultsCount() {
        return resultLinks.size();
    }
}