import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
    private final SelenideElement productCatalog = $x("//p[text()='Доска объявлений']");

    public MainPage(String url){
        Selenide.open(url);
        productCatalog.shouldBe(visible);
    }

    public CatalogPage navigateToProducts(){
        productCatalog.click();
        return new CatalogPage();
    }
}
