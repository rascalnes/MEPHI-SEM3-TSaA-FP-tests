package ru.nes.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class WebDriverFactory {

    public static WebDriver createDriver() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");

        WebDriver driver;
        switch (browser) {
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless");
                driver = new FirefoxDriver(options);
            }
            default -> {
                WebDriverManager.chromedriver()
                        .browserVersionDetectionCommand("chromium --version")
                        .setup();

                ChromeOptions options = new ChromeOptions();
                options.setBinary("/usr/bin/chromium");
                if (headless) {
                    options.addArguments("--headless=new");
                }
                options.addArguments(
                        "--window-size=1920,1080",
                        "--disable-notifications",
                        "--no-sandbox",
                        "--disable-dev-shm-usage",
                        "--disable-gpu",
                        "--remote-allow-origins=*"
                );
                options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.EAGER);

                driver = new ChromeDriver(options);
            }
        }

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("web.timeout.seconds")));
        driver.manage().window().maximize();
        return driver;

//        ChromeOptions options = new ChromeOptions();
//        options.setBinary("/usr/bin/chromium");
//        options.addArguments("--window-size=1920,1080");
//        options.addArguments("--disable-notifications");
//        options.addArguments("--no-sandbox");
//        options.addArguments("--disable-dev-shm-usage");
//
//        File driverExecutable = findChromeDriver();
//        if (driverExecutable == null) {
//            throw new IllegalStateException(
//                    "chromedriver not found in /usr/bin/chromedriver or /usr/local/bin/chromedriver");
//        }
//
//        ChromeDriverService service = new ChromeDriverService.Builder()
//                .usingDriverExecutable(driverExecutable)
//                .build();
//
//        WebDriver driver = new ChromeDriver(service, options);
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//        return driver;
    }

//    private static File findChromeDriver() {
//        String[] candidates = {
//                "/usr/bin/chromedriver",
//                "/usr/local/bin/chromedriver"
//        };
//        for (String path : candidates) {
//            File file = new File(path);
//            if (file.exists() && file.isFile() && file.canExecute()) {
//                return file;
//            }
//        }
//        return null;
//    }
}