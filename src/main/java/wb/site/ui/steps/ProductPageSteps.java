package wb.site.ui.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wb.site.ui.pages.CartPage;
import wb.site.ui.pages.ProductPage;

public class ProductPageSteps {
    private WebDriver driver;
    private final ProductPage productPage;

    public ProductPageSteps(WebDriver driver, final ProductPage productPage) {
        this.driver = driver;
        this.productPage = productPage;
    }

    public void addProductToCart() {
        productPage.getWait().until(ExpectedConditions.elementToBeClickable(productPage.getAddToCartButton()));
        productPage.getAddToCartButton().click();
    }

    public CartPage moveToCart() {
        productPage.getWait().until(ExpectedConditions.visibilityOf(productPage.getCartProductsCounter()));
        productPage.getWait().until(ExpectedConditions.visibilityOf(productPage.getMoveToCartButton()));
        productPage.getMoveToCartButton().click();

        CartPage cartPage = new CartPage(driver);
        cartPage.waitForPageLoad();
        return cartPage;
    }
}
