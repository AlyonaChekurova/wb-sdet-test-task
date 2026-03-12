package wb.site.ui.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wb.site.ui.pages.CartPage;

public class CartSteps {
    private WebDriver driver;
    private final CartPage cartPage;

    public CartSteps(WebDriver driver, final CartPage cartPage) {
        this.driver = driver;
        this.cartPage = cartPage;
    }

    public String getProductInCartName() {
        cartPage.getWait().until(ExpectedConditions.visibilityOf(cartPage.getProductInCartRow()));

        return cartPage.getProductName().getText();
    }
}
