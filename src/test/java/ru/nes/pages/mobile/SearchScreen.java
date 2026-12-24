package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SearchScreen extends BaseScreen {

    // Поле ввода поиска: EditText с id search_src_text
    // либо Compose-поле. Оба варианта.
    private static final By SEARCH_INPUT_ID =
            By.id("org.wikipedia:id/search_src_text");
    private static final By SEARCH_INPUT_CLASS =
            By.className("android.widget.EditText");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen typeQuery(String query) {
        WebElement input = wait.until(d -> {
            WebElement byId = null;
            try {
                byId = d.findElement(SEARCH_INPUT_ID);
            } catch (Exception ignored) {
            }
            if (byId != null && byId.isDisplayed()) return byId;
            return d.findElement(SEARCH_INPUT_CLASS);
        });
        input.click();
        input.clear();
        input.sendKeys(query);
        return this;
    }

    public ArticleScreen openFirstResult() {
        // Первый результат поиска: в старых версиях page_list_item_title,
        // в новых — Compose-строка.
        By firstResult = By.xpath(
                "(//android.widget.TextView[@resource-id='org.wikipedia:id/page_list_item_title'])[1]");
        By composeFallback = By.xpath(
                "(//androidx.recyclerview.widget.RecyclerView//android.widget.TextView)[1]");

        WebElement result = wait.until(d -> {
            if (!d.findElements(firstResult).isEmpty()) {
                return d.findElement(firstResult);
            }
            return d.findElement(composeFallback);
        });
        result.click();
        return new ArticleScreen(driver);
    }

    public boolean hasResults() {
        return !driver.findElements(
                By.xpath("//androidx.recyclerview.widget.RecyclerView//android.widget.TextView")).isEmpty();
    }
}