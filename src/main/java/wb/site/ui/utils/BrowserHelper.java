package wb.site.ui.utils;

import org.openqa.selenium.WebDriver;

public class BrowserHelper {

    public static void goToURL(WebDriver driver, final String url) {
        driver.get(url);
    }


}
