import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

public class CatalogPrinterPage {
    private final ElementsCollection printersPrices = $$(By.xpath("//h3[@itemprop='price']"));
    private final ElementsCollection printersNames = $$(By.xpath("//a[@itemprop='name']"));
    private final SelenideElement secondPageButton = $x("//a[contains(@class, 'Pagination') and text()='2']");

    public CatalogPrinterPage(){
        printersPrices.shouldHave(sizeGreaterThan(0));
    }

    public Map<String, String> scanPageForPrintersInfo(){
        Map<String, String> printers = new HashMap<>();
        for(int i = 0; i < printersPrices.size(); i++){
            printers.put(printersNames.get(i).innerText(), printersPrices.get(i).innerText());
        }
        return printers;
    }

    public CatalogPrinterPage switchToSecondPage(){
        secondPageButton.shouldBe(visible).click();
        secondPageButton.shouldHave(attribute("aria-current", "page"));

        return new CatalogPrinterPage();
    }

}
