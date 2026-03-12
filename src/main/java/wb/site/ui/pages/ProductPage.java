package wb.site.ui.pages;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Getter
public class ProductPage extends BasePage{

    public ProductPage(WebDriver driver){
        super(driver);
    }

    @FindBy(css = "[class *= 'productTitle']")
    private WebElement productTitle;

    @FindBy(css = "button[aria-label='Добавить в корзину']")
    private WebElement addToCartButton;

    @FindBy(css = "[class *= 'actionsBlockMain'] > button[class *= 'inCartBtn'] ")
    private WebElement moveToCartButton;

    @FindBy(css = "span.navbar-pc__notify")
    private WebElement cartProductsCounter;

    @Override
    public void waitForPageLoad() {
        waitPageLoad.until(ExpectedConditions.visibilityOf(productTitle));
    }
}
