package wb.site.ui.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import wb.site.config.ConfigReader;

import java.time.Duration;

public class WebDriverConfigurator {
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<WebDriver>();

    public static WebDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            createDriver();
        }
        return driverThreadLocal.get();
    }

    private static void createDriver() {
        System.setProperty("webdriver.chrome.driver", ConfigReader.getProperty("chromedriver.path"));

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);

        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(
                        Integer.parseInt(ConfigReader.getProperty("timeout.page.load"))));

        driverThreadLocal.set(driver);
    }

    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}
