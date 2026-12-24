package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ArticleScreen extends BaseScreen {

    private static final By TITLE_BY_ID =
            By.id("org.wikipedia:id/page_toolbar_title");
    private static final By TITLE_ANY =
            By.xpath("(//android.widget.TextView[string-length(@text)>0])[1]");
    private static final By GOT_IT_BUTTON =
            By.xpath("//android.widget.Button[@text='Got it']");
    private static final By ETYMOLOGY_HEADER =
            By.xpath("//android.widget.TextView[@text='Etymology']");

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

    /** Закрывает подсказку "Customize your toolbar", если она показана. */
    public ArticleScreen dismissToolbarHintIfPresent() {
        if (!driver.findElements(GOT_IT_BUTTON).isEmpty()) {
            try {
                driver.findElement(GOT_IT_BUTTON).click();
            } catch (Exception ignored) {
            }
        }
        return this;
    }

    /** Прокручивает статью вниз, пока не появится заголовок раздела "Etymology". */
    public boolean scrollToEtymology() {
        dismissToolbarHintIfPresent();

        for (int i = 0; i < 10; i++) {
            if (!driver.findElements(ETYMOLOGY_HEADER).isEmpty()) {
                WebElement header = driver.findElement(ETYMOLOGY_HEADER);
                if (header.isDisplayed()) {
                    return true;
                }
            }
            // Свайп вверх
//            driver.executeScript("mobile: scrollGesture", java.util.Map.of(
//                    "left", 100,
//                    "top", 600,
//                    "width", 880,
//                    "height", 1400,
//                    "direction", "down",
//                    "percent", 0.75
//            ));
            driver.executeScript("mobile: scrollGesture", java.util.Map.of(
                    "left", 100, "top", 600, "width", 880, "height", 1400,
                    "direction", "down", "percent", 1.0
            ));
        }
        return !driver.findElements(ETYMOLOGY_HEADER).isEmpty()
                && driver.findElement(ETYMOLOGY_HEADER).isDisplayed();
    }

    public boolean isEtymologySectionDisplayed() {
        return !driver.findElements(ETYMOLOGY_HEADER).isEmpty()
                && driver.findElement(ETYMOLOGY_HEADER).isDisplayed();
    }
}