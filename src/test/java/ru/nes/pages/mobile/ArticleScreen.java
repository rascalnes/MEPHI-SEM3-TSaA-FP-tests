package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ArticleScreen extends BaseScreen {

    private static final By TITLE_BY_ID =
            By.id("org.wikipedia:id/page_toolbar_title");
    private static final By TITLE_FALLBACK =
            By.xpath("(//android.widget.TextView)[1]");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public String getArticleTitle() {
        WebElement title = wait.until(d -> {
            if (!d.findElements(TITLE_BY_ID).isEmpty()) {
                return d.findElement(TITLE_BY_ID);
            }
            return d.findElement(TITLE_FALLBACK);
        });
        return title.getText();
    }

    public boolean isTitleDisplayed() {
        return !getArticleTitle().isEmpty();
    }
}