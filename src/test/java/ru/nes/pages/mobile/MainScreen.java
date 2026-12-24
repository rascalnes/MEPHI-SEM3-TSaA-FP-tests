package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainScreen extends BaseScreen {

    private static final By SEARCH_TAB =
            By.xpath("//android.widget.TextView[@text='Search']/..");
    private static final By HOME_TAB =
            By.xpath("//android.widget.TextView[@text='Home']/..");
    private static final By MAIN_NAV =
            By.id("org.wikipedia:id/main_nav_bar");

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    public boolean isMainScreenDisplayed() {
        // Нижняя навигация с вкладкой Home
        return !driver.findElements(MAIN_NAV).isEmpty()
                && !driver.findElements(HOME_TAB).isEmpty();
    }

    public SearchScreen openSearch() {
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_TAB));
        tab.click();
        return new SearchScreen(driver);
    }

    public boolean isSearchTabDisplayed() {
        return !driver.findElements(SEARCH_TAB).isEmpty();
    }
}