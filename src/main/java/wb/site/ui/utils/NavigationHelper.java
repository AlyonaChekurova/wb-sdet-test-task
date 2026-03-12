package wb.site.ui.utils;

import org.openqa.selenium.WebDriver;
import wb.site.ui.pages.ProductPage;

public class NavigationHelper {
    private final WebDriver driver;

    public NavigationHelper(WebDriver driver) {
        this.driver = driver;
    }

    public ProductPage openProductPageByUrl(final String url) {
        BrowserHelper.goToURL(driver, url);

        ProductPage productPage = new ProductPage(driver);
        productPage.waitForPageLoad();
        return productPage;
    }
}
