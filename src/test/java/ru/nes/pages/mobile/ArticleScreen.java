package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ArticleScreen extends BaseScreen {

    private static final By TITLE_BY_ID =
            By.id("org.wikipedia:id/page_toolbar_title");
    private static final By TITLE_ANY =
            By.xpath("(//android.widget.TextView[string-length(@text)>0])[1]");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public String getArticleTitle() {
        WebElement title = wait.until(d -> {
            if (!d.findElements(TITLE_BY_ID).isEmpty()) {
                WebElement t = d.findElement(TITLE_BY_ID);
                if (!t.getText().isEmpty()) return t;
            }
            if (!d.findElements(TITLE_ANY).isEmpty()) {
                WebElement t = d.findElement(TITLE_ANY);
                if (!t.getText().isEmpty()) return t;
            }
            return null;
        });
        return title.getText();
    }

    public boolean isTitleDisplayed() {
        return !getArticleTitle().isEmpty();
    }
}