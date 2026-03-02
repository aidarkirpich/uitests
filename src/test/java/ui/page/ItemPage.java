package ui.page;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class ItemPage extends BasePage {

    private final static SelenideElement ITEM_NAME_LOCATOR = $(By.xpath("//div[@data-test='inventory-item-name']"));
    private final static SelenideElement ITEM_PRICE_LOCATOR = $(By.xpath("//div[@data-test='inventory-item-price']"));
    private final static SelenideElement ADD_TO_CART_BUTTON_LOCATOR = $(By.xpath("//button[@data-test='add-to-cart']"));

    @Step("Видно ли имя товара")
    public boolean isNameDisplayed() {
        return ITEM_NAME_LOCATOR.isDisplayed();
    }

    @Step("Видно ли стоимость товара")
    public boolean isPriceDisplayed() {
        return ITEM_PRICE_LOCATOR.isDisplayed();
    }

    @Step("Добавление товара в корзину")
    public ItemPage addToCart() {
        ADD_TO_CART_BUTTON_LOCATOR.click();
        return this;
    }
}
