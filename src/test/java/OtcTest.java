import api.OtcEndpoints;
import com.codeborne.selenide.SelenideWait;
import org.junit.jupiter.api.Test;
import util.FileWriterUtil;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class OtcTest extends BaseTest {

    @Test
    public void searchAndSaveProductsTest() throws IOException {

        MainPage mainPage = new MainPage(OtcEndpoints.BASE_URL.getInner());
        CatalogPage catalogPage = mainPage.navigateToProducts();

        catalogPage.selectNeededCity(OtcEndpoints.SEARCH_CITY.getInner()) ;

        catalogPage.enterSearchBar(OtcEndpoints.SEARCH_PRODUCT.getInner());

        CatalogPrinterPage resultsPage = catalogPage.clickSearch();
        assertNotNull(resultsPage, "Страница результатов не загружена");

        Map<String, String> allProducts = new HashMap<>();
        Map<String, String> firstPageProducts = resultsPage.scanPageForPrintersInfo();
        assertFalse(firstPageProducts.isEmpty(), "Нет товаров на первой странице");
        allProducts.putAll(firstPageProducts);

        resultsPage = resultsPage.switchToSecondPage();
        Map<String, String> secondPageProducts = resultsPage.scanPageForPrintersInfo();
        assertFalse(secondPageProducts.isEmpty(), "Нет товаров на второй странице");
        allProducts.putAll(secondPageProducts);

        String fileName = "products.txt";
        FileWriterUtil.writeProductsToFile(allProducts, fileName);

        // Проверяем что файл существует
        File file = new File(fileName);
        assertTrue(file.exists() && file.length() > 0, "Файл не создан или пуст");

    }
}
