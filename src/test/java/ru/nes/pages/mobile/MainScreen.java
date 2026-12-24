package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainScreen extends BaseScreen {

    private static final By HOME_TAB =
            By.xpath("//android.widget.TextView[@text='Home']/..");
    private static final By SEARCH_TAB =
            By.xpath("//android.widget.TextView[@text='Search']/..");
    private static final By MAIN_NAV =
            By.id("org.wikipedia:id/main_nav_bar");

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    public boolean isMainScreenDisplayed() {
        return !driver.findElements(MAIN_NAV).isEmpty()
                && !driver.findElements(HOME_TAB).isEmpty();
    }

    public boolean isSearchTabDisplayed() {
        return !driver.findElements(SEARCH_TAB).isEmpty();
    }

    /** Возвращает на главную (вкладка Home) из любого экрана. */
    public MainScreen goToHome() {
        if (isMainScreenDisplayed()) return this;

        // Если нижняя панель видна — клик Home
        if (!driver.findElements(HOME_TAB).isEmpty()) {
            driver.findElement(HOME_TAB).click();
        }
        // Если открыта статья — клик "Navigate up" в тулбаре
        else if (!driver.findElements(By.xpath("//*[@content-desc='Navigate up']")).isEmpty()) {
            driver.findElement(By.xpath("//*[@content-desc='Navigate up']")).click();
        }
        // Иначе — системный Back
        else {
            driver.navigate().back();
        }

        // Ожидание панели навигации
        wait.until(d -> !d.findElements(MAIN_NAV).isEmpty());
        return this;
    }

    public SearchScreen openSearch() {
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_TAB));
        tab.click();
        return new SearchScreen(driver);
    }
}