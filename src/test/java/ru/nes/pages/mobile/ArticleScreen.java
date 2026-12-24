package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Map;

public class ArticleScreen extends BaseScreen {

    private static final By TITLE_BY_ID =
            By.id("org.wikipedia:id/page_toolbar_title");
    private static final By TITLE_ANY =
            By.xpath("(//android.widget.TextView[string-length(@text)>0])[1]");
    private static final By GOT_IT_BUTTON =
            By.xpath("//android.widget.Button[@text='Got it']");
    private static final By ETYMOLOGY_HEADER =
            By.xpath("//android.widget.TextView[@resource-id='Etymology']");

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

    public ArticleScreen dismissToolbarHintIfPresent() {
        if (!driver.findElements(GOT_IT_BUTTON).isEmpty()) {
            try {
                driver.findElement(GOT_IT_BUTTON).click();
                Thread.sleep(500);
            } catch (Exception ignored) {
            }
        }
        return this;
    }

    /** Прокручивает статью вниз, пока не появится раздел Etymology. */
    public boolean scrollToEtymology() {
        dismissToolbarHintIfPresent();

        for (int i = 0; i < 15; i++) {
            if (isEtymologyVisible()) {
                return true;
            }
            try {
                driver.executeScript("mobile: scrollGesture", Map.of(
                        "left", 100,
                        "top", 600,
                        "width", 880,
                        "height", 1400,
                        "direction", "down",
                        "percent", 0.75
                ));
            } catch (Exception ignored) {
                // жест мог не сработать — еще попытка
            }
            try { Thread.sleep(400); } catch (InterruptedException ignored) {}
        }
        return isEtymologyVisible();
    }

    private boolean isEtymologyVisible() {
        if (driver.findElements(ETYMOLOGY_HEADER).isEmpty()) return false;
        WebElement header = driver.findElement(ETYMOLOGY_HEADER);
        // проверка bounds: элемент в пределах экрана
        try {
            org.openqa.selenium.Rectangle r = header.getRect();
            org.openqa.selenium.Dimension size = driver.manage().window().getSize();
            return r.getY() >= 0 && r.getY() < size.getHeight()
                    && r.getWidth() > 0 && r.getHeight() > 0;
        } catch (Exception e) {
            return header.isDisplayed();
        }
    }

    public boolean isEtymologySectionDisplayed() {
        return isEtymologyVisible();
    }
}