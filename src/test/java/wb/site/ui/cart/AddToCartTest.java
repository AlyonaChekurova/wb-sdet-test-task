package wb.site.ui.cart;

import org.testng.Assert;
import org.testng.annotations.Test;
import wb.site.data.ProductsEnum;
import wb.site.ui.pages.CartPage;
import wb.site.ui.pages.ProductPage;
import wb.site.ui.steps.CartSteps;
import wb.site.ui.steps.ProductPageSteps;

public class AddToCartTest extends BaseTest {
    private ProductPage productPage;
    private ProductPageSteps productPageSteps;

    private CartPage cartPage;
    private CartSteps cartSteps;

    @Test(description = "Добавление товара в корзину")
    public void verifyAddProductToCartTest() {
        productPage = navigationHelper.openProductPageByUrl(ProductsEnum.NUTCRACKER_BOOK.getProductUrl());
        productPageSteps = new ProductPageSteps(driver, productPage);

        productPageSteps.addProductToCart();
        cartPage = productPageSteps.moveToCart();
        cartSteps = new CartSteps(driver, cartPage);

        Assert.assertEquals(cartSteps.getProductInCartName(), ProductsEnum.NUTCRACKER_BOOK.getName());
    }
}
