package wb.site.ui.pages;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import wb.site.config.ConfigReader;

import java.time.Duration;

@Getter
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait waitPageLoad;

    public BasePage(WebDriver driver){
        PageFactory.initElements(driver, this);
        this.driver = driver;
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(
                Integer.parseInt(ConfigReader.getProperty("timeout.explicit"))
        ));
        this.waitPageLoad = new WebDriverWait(driver, Duration.ofSeconds(
                Integer.parseInt(ConfigReader.getProperty("timeout.page.load"))));
    }

   abstract public void waitForPageLoad();
}
