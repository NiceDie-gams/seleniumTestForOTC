import api.OtcEndpoints;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$x;

public class CatalogPage {
    private final SelenideElement selector = $x("//div[contains(@class, 'SeoRegionSelector-module')]");
    private final SelenideElement citySelector = $x("//p[contains(text(), 'Краснодар')]");
    private final SelenideElement acceptButton = $x("//span[text()='Применить']");
    private final SelenideElement chosenCity = $x("//div[@data-checked='true']");
    private final SelenideElement search = $x("//input[@placeholder='Название товара']");
    private final SelenideElement findButton = $x("//span[text()='Найти']");


    public void selectNeededCity(){
        selector.click();
        String firstChosenCityText = chosenCity.find(By.xpath(".//p")).innerText();
        SelenideElement firstCity = $x("//div[@data-checked='true']//p[contains(text(), '"+firstChosenCityText+"')]");
        if(firstChosenCityText.contains(OtcEndpoints.SEARCH_CITY.getInner())){
            acceptButton.click();
            return;
        }
        citySelector.click();
        firstCity.click();
        acceptButton.click();
    }

    public void enterSearchBar(String searchString){
        search.setValue(searchString);
        findButton.click();
        Selenide.sleep(5000);
    }
}
