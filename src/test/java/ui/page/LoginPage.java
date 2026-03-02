package ui.page;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends BasePage {

    private static final String URL = "https://www.saucedemo.com/";

    private final static SelenideElement USERNAME_LOCATOR = $("#user-name");
    private final static SelenideElement PASSWORD_LOCATOR = $("#password");
    private final static SelenideElement LOGIN_BUTTON_LOCATOR = $("#login-button");
    private final static SelenideElement ERROR_MESSAGE_LOCATOR = $(By.xpath("//h3[@data-test='error']"));

    public LoginPage() {
        openUrl(URL);
    }

    public static void login() {
        openUrl(URL);
        USERNAME_LOCATOR.setValue("standard_user");
        PASSWORD_LOCATOR.setValue("secret_sauce");
        LOGIN_BUTTON_LOCATOR.click();
    }

    @Step("Установка значения имени пользователя")
    public LoginPage setUsername(String username) {
        USERNAME_LOCATOR.setValue(username);
        return this;
    }

    @Step("Установка значения пароля пользователя")
    public LoginPage setPassword(String password) {
        PASSWORD_LOCATOR.setValue(password);
        return this;
    }

    @Step("Клик на кнопку авторизации")
    public LoginPage clickLoginButton() {
        LOGIN_BUTTON_LOCATOR.click();
        return this;
    }

    @Step("Получение текста из ошибки авторизации")
    public String getErrorMessage() {
        return ERROR_MESSAGE_LOCATOR.getText();
    }
}
