package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchScreen extends BaseScreen {

    private static final By SEARCH_CARD = By.id("org.wikipedia:id/search_card");
    private static final By SEARCH_INPUT = By.id("org.wikipedia:id/search_src_text");

    // Первый кликабельный элемент результата внутри ComposeView
    private static final By FIRST_RESULT =
            By.xpath("(//androidx.compose.ui.platform.ComposeView//android.view.View[@clickable='true'])[1]");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    private void ensureSearchInputOpened() {
        if (!driver.findElements(SEARCH_INPUT).isEmpty()) {
            return;
        }
        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(SEARCH_CARD));
        card.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
    }

    public SearchScreen typeQuery(String query) {
        ensureSearchInputOpened();
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(SEARCH_INPUT));
        input.click();
        // очистка через "Clear query", если он виден
        By clearBtn = By.id("org.wikipedia:id/search_close_btn");
        if (!driver.findElements(clearBtn).isEmpty()) {
            try { driver.findElement(clearBtn).click(); } catch (Exception ignored) {}
        }
        input.clear();
        input.sendKeys(query);

        // Enter
//        try {
//            driver.pressKey(new io.appium.java_client.android.nativekey.KeyEvent(
//                    io.appium.java_client.android.nativekey.AndroidKey.ENTER));
//        } catch (Exception ignored) {
//        }

        return this;
    }

    public ArticleScreen openFirstResult() {
        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
        }

        WebElement result = wait.until(
                ExpectedConditions.elementToBeClickable(FIRST_RESULT));
        result.click();
        return new ArticleScreen(driver);
    }

    public boolean hasResults() {
        return !driver.findElements(FIRST_RESULT).isEmpty();
    }
}