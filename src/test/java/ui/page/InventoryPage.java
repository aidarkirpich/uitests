package ui.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static ui.page.LoginPage.login;

public class InventoryPage extends BasePage {

    private static final String URL = "https://www.saucedemo.com/inventory.html";

    private final static SelenideElement PRODUCTS_TITLE_LOCATOR = $("[data-test='title']");
    private final static SelenideElement PRODUCT_SORT_LOCATOR = $(By.xpath("//select[@data-test='product-sort-container']"));
    private final static SelenideElement SORT_PRICE_LOW_TO_HIGH_LOCATOR = $(By.xpath("//option[@value='lohi']"));
    private final static SelenideElement FIRST_ITEM_LOCATOR = $(By.xpath("//div[@data-test='inventory-item-name']"));
    private static List<Double> PRICES;

    public InventoryPage() {
        openUrl(URL);
        PRICES = $$(By.xpath("//div[@class='inventory_item_price']"))
                .stream()
                .map(SelenideElement::getText)
                .map(e -> e.substring(1))
                .map(Double::parseDouble)
                .collect(Collectors.toList());
    }

    public static void isOpened() {
        PRODUCTS_TITLE_LOCATOR.shouldBe(Condition.visible);
    }

    @Step("Клик на выбор сортировки")
    public InventoryPage clickProductSort() {
        PRODUCT_SORT_LOCATOR.click();
        return this;
    }

    @Step("Выбор сортировки")
    public InventoryPage clickSortPriceLowToHigh() {
        SORT_PRICE_LOW_TO_HIGH_LOCATOR.click();
        return this;
    }

    @Step("Проверка сортировки")
    public List<Double> getPrices() {
        return PRICES;
    }

    @Step("Выбор первого товара")
    public ItemPage selectFirstItem() {
        FIRST_ITEM_LOCATOR.click();
        return new ItemPage();
    }

}
