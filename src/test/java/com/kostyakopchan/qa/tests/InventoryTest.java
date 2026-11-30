package com.kostyakopchan.qa.tests;
import com.kostyakopchan.qa.base.BaseTest;
import com.kostyakopchan.qa.pages.InventoryPage;
import com.kostyakopchan.qa.pages.LoginPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void passLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void testInventoryCount() {
        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertTrue(inventoryPage.getProductCount() == 6, "Items on page != 6");
    }

    @Test
    public void testAddProductToCart() {
        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.clickAddToCartForProduct("Sauce Labs Backpack");

        Assert.assertTrue(inventoryPage.getAddToCartText("Sauce Labs Backpack").equals("Remove"),
                "Button wasn't changed or changed not to \"Remove\"");
    }

    @Test
    public void testVerifyProductPrices() {
        InventoryPage inventoryPage = new InventoryPage(driver);

        int counter = 0;

        String firstItemName = inventoryPage.getProductName(inventoryPage.getItemsList().get(0));
        String firstItemPrice = inventoryPage.getProductPrice(firstItemName);

        String itemName = inventoryPage.getProductName(inventoryPage.getItemsList().get(counter));
        String itemPrice = inventoryPage.getProductPrice(itemName);


        if (firstItemPrice.contains("$")) {
            for (WebElement item : inventoryPage.getItemsList()) {

                Assert.assertTrue(itemPrice != "",
                        "Price for product \"" + itemName + "\" is empty");

                counter++;
            }

        }

    }


}
