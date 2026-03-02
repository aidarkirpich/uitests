package ui.page;

import com.codeborne.selenide.Selenide;

public class BasePage {

    public static void openUrl(String url) {
        Selenide.open(url);
    }

}
