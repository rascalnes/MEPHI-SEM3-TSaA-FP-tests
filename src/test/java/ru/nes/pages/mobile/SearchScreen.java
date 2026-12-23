package ru.nes.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchScreen extends BaseScreen {

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen typeQuery(String query) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("org.wikipedia:id/search_src_text")));
        input.clear();
        input.sendKeys(query);
        return this;
    }

    public ArticleScreen openFirstResult() {
        WebElement result = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("org.wikipedia:id/page_list_item_title")));
        result.click();
        return new ArticleScreen(driver);
    }
}