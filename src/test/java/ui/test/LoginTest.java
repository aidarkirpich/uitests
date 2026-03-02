package ui.test;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ui.page.InventoryPage;
import ui.page.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("UI-тест авторизации")
public class LoginTest extends BaseTest {

    private static final String PASSWORD = "secret_sauce";
    private static final String FAIL_LOGIN_USERNAME = "locked_out_user";

    @AfterAll
    public static void tearDownAfterClass() {
        Selenide.closeWebDriver();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "standard_user",
            "problem_user",
            "performance_glitch_user",
            "error_user",
            "visual_user"
    })
    public void testLogin(String userName) {

        LoginPage loginPage = new LoginPage();

        loginPage
                .setUsername(userName)
                .setPassword(PASSWORD)
                .clickLoginButton();

        InventoryPage.isOpened();

    }

    @Test
    public void testFailLogin() {

        LoginPage loginPage = new LoginPage();

        String errorMessage = loginPage
                .setUsername(FAIL_LOGIN_USERNAME)
                .setPassword(PASSWORD)
                .clickLoginButton()
                .getErrorMessage();

        assertEquals(errorMessage, "Epic sadface: Sorry, this user has been locked out.");
    }
}
