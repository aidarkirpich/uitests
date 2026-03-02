package ui.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import ui.extension.VideoAttachmentExtension;
import ui.page.InventoryPage;
import ui.page.ItemPage;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static ui.page.LoginPage.login;

@ExtendWith(VideoAttachmentExtension.class)
public class ItemTest extends BaseTest {

    @BeforeEach
    public void setUp() {
        login();
    }

    @Test
    public void testOpenItem() {
        InventoryPage inventoryPage = new InventoryPage();
        ItemPage itemPage = inventoryPage.selectFirstItem();

        assertTrue(itemPage.isNameDisplayed());
        throw new RuntimeException("e");
//        assertTrue(itemPage.isPriceDisplayed());
    }
}
