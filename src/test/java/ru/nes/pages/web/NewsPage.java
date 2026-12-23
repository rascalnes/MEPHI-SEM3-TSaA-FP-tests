package ru.nes.pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NewsPage extends BasePage {

    @FindBy(css = "h1, .title, .page-title")
    private WebElement pageTitle;

    public NewsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public boolean isTitleDisplayed() {
        return pageTitle.isDisplayed();
    }
}