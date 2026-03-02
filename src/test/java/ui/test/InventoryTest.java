package ui.test;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ui.page.InventoryPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ui.page.LoginPage.login;

public class InventoryTest {

    @BeforeEach
    public void setUp() {
        login();
    }

    @AfterAll
    public static void tearDownAfterClass() {
        Selenide.closeWebDriver();
    }

    @Test
    public void testSort() {
        InventoryPage page = new InventoryPage();

        List<Double> prices = page.clickProductSort()
                .clickSortPriceLowToHigh()
                .getPrices();

        List<Double> newPrices = prices.stream().sorted().toList();

        assertEquals(prices, newPrices);
    }

}
