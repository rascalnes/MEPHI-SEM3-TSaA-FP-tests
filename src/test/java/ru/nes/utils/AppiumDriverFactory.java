package ru.nes.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public class AppiumDriverFactory {

    public static AndroidDriver createDriver() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(ConfigReader.get("platform.name"));
        options.setPlatformVersion(ConfigReader.get("platform.version"));
        options.setDeviceName(ConfigReader.get("device.name"));
        options.setAppPackage(ConfigReader.get("app.package"));
        options.setAppActivity(ConfigReader.get("app.activity"));
        options.setAutomationName("UiAutomator2");
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(120));

        AndroidDriver driver = null;
        try {
            driver = new AndroidDriver(
                    URI.create(ConfigReader.get("appium.url")).toURL(), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        return driver;
    }
}