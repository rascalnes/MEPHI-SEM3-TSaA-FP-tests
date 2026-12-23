package ru.nes.pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainScreen extends BaseScreen {

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen openSearch() {
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("org.wikipedia:id/search_container")));
        search.click();
        return new SearchScreen(driver);
    }

    public boolean isMainScreenDisplayed() {
        return !driver.findElements(AppiumBy.id("org.wikipedia:id/search_container")).isEmpty();
    }
}