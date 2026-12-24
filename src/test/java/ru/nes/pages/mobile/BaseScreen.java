package ru.nes.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.nes.utils.ConfigReader;

import java.time.Duration;

public abstract class BaseScreen {
    protected final AndroidDriver driver;
    protected final WebDriverWait wait;

    protected BaseScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getInt("mobile.timeout.seconds")));
    }

    /** Найти элемент по видимому тексту (работает для Compose TextView). */
    protected WebElement findByText(String text) {
        return wait.until(d -> d.findElement(
                io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"" + text + "\")")));
    }

    /** Найти кликабельный элемент, содержащий текст (для вкладок и кнопок). */
    protected WebElement findClickableByText(String text) {
        return wait.until(d -> d.findElement(
                io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"" + text + "\").clickable(true)")));
    }

    public boolean isTextDisplayed(String text) {
        return !driver.findElements(
                io.appium.java_client.AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"" + text + "\")")).isEmpty();
    }
}