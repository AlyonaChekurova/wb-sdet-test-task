package wb.site.ui.cart;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import wb.site.ui.utils.NavigationHelper;
import wb.site.ui.utils.WebDriverConfigurator;

public class BaseTest {
    protected WebDriver driver;

    protected NavigationHelper navigationHelper;

    @BeforeClass
    public void setUp() {
        driver = WebDriverConfigurator.getDriver();
        navigationHelper = new NavigationHelper(driver);
    }

    @AfterClass
    public void tearDown() {
        WebDriverConfigurator.quitDriver();
    }
}
