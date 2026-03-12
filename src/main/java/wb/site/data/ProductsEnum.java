package wb.site.data;

import lombok.Getter;
import wb.site.config.ConfigReader;

@Getter
public enum ProductsEnum {
    NUTCRACKER_BOOK("Щелкунчик по балету Чайковского. Книги для детей", "264220770");

    private String name;
    private String id;

    ProductsEnum(final String name, final String id){
        this.name = name;
        this.id = id;
    }

    public String getProductUrl() {
        return String.format(ConfigReader.getProperty("product.url"), this.id);
    }
}
