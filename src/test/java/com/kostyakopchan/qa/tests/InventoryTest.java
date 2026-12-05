package com.kostyakopchan.qa.tests;
import com.kostyakopchan.qa.base.BaseTest;
import com.kostyakopchan.qa.pages.InventoryPage;
import com.kostyakopchan.qa.pages.LoginPage;
import io.qameta.allure.Feature;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Список доступных товаров")
public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void passLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test(description = "Проверка количества доступных товаров")
    public void testInventoryCount() {
        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertEquals(inventoryPage.getProductCount(), 6, "Items on page != 6");
    }

    @Test(description = "Проверка добавления товара в корзину")
    public void testAddProductToCart() {
        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.clickAddToCartForProduct("Sauce Labs Backpack");

        Assert.assertEquals(inventoryPage.getAddToCartText("Sauce Labs Backpack"), "Remove",
                "Button wasn't changed or changed not to \"Remove\"");
    }

    @Test(description = "Проверка стоимости товаров")
    public void testVerifyProductPrices() {
        InventoryPage inventoryPage = new InventoryPage(driver);

        for (WebElement item : inventoryPage.getItemsList()) {
            String productName = inventoryPage.getProductName(item);
            String productPrice = inventoryPage.getProductPrice(productName);

            Assert.assertFalse(productPrice.isEmpty(),
                    "Price for product \"" + productName + "\" is empty");
            Assert.assertTrue(productPrice.contains("$"),
                    "Price for product \"" + productName + "\" doesn't contain $ symbol");
        }
    }
}
