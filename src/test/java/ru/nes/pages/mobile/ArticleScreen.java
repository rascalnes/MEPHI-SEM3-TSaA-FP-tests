package ru.nes.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ArticleScreen extends BaseScreen {

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public String getArticleTitle() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("org.wikipedia:id/page_toolbar_title")));
        return title.getText();
    }

    public boolean isTitleDisplayed() {
        return !driver.findElements(AppiumBy.id("org.wikipedia:id/page_toolbar_title")).isEmpty();
    }
}