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

    /**
     * Возвращает на главную (вкладка Home) из любого экрана.
     * Клик на системный Back, пока не появится нижняя панель навигации.
     */
    public MainScreen goToHome() {
        for (int i = 0; i < 6; i++) {
            if (isMainScreenDisplayed()) {
                return this;
            }
            // Пробуем "Navigate up" в тулбаре, если он есть
            if (!driver.findElements(By.xpath("//*[@content-desc='Navigate up']")).isEmpty()) {
                driver.findElement(By.xpath("//*[@content-desc='Navigate up']")).click();
            } else {
                // иначе системный Back
                driver.navigate().back();
            }
            try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        }
        // Финальная проверка
        wait.until(d -> !d.findElements(MAIN_NAV).isEmpty());
        return this;
    }

    public SearchScreen openSearch() {
        // Если не на главной — вернуться
        if (!isMainScreenDisplayed()) {
            goToHome();
        }
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_TAB));
        tab.click();
        return new SearchScreen(driver);
    }
}