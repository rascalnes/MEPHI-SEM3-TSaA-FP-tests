package ru.nes.pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.nes.utils.ConfigReader;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getInt("web.timeout.seconds")));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get(ConfigReader.get("base.url"));
        wait.until(d -> ((org.openqa.selenium.JavascriptExecutor) d)
                .executeScript("return document.readyState").equals("complete"));
    }

    public String getTitle() {
        return driver.getTitle();
    }
}