import api.OtcEndpoints;
import org.junit.jupiter.api.Test;

import java.util.Map;

public class OtcTest extends BaseTest {
    @Test
    public void start(){
        MainPage mainPage = new MainPage(OtcEndpoints.BASE_URL.getInner());
        mainPage.navigateToProducts();
        CatalogPage catalogPage = new CatalogPage();
        catalogPage.selectNeededCity();
        catalogPage.enterSearchBar(OtcEndpoints.SEARCH_PRODUCT.getInner());
        CatalogPrinterPage catalogPrinterPage = new CatalogPrinterPage();
        Map<String, String> firstPage = catalogPrinterPage.scanPageForPrintersInfo();
        catalogPrinterPage.switchToSecondPage();
        Map<String, String> secondPage = catalogPrinterPage.scanPageForPrintersInfo();
    }
}
