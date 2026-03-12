package wb.site.ui.pages;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Getter
public class CartPage extends BasePage{
    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "[data-testid = 'basket-page']")
    private WebElement cartContainer;

    @FindBy(css = ".basket-list")
    private WebElement productInCartRow;

    @FindBy(css = "span[class *= 'good-name']")
    private WebElement productName;

    @Override
    public void waitForPageLoad() {
        waitPageLoad.until(ExpectedConditions.visibilityOf(cartContainer));
    }
}
