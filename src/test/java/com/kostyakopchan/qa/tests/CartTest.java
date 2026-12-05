package com.kostyakopchan.qa.tests;

import com.kostyakopchan.qa.base.BaseTest;
import com.kostyakopchan.qa.pages.CartPage;
import com.kostyakopchan.qa.pages.InventoryPage;
import com.kostyakopchan.qa.pages.LoginPage;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Feature("Корзина с товарами")
public class CartTest extends BaseTest {

    @BeforeMethod
    public void openCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.clickAddToCartForProduct("Sauce Labs Backpack");
        inventoryPage.clickAddToCartForProduct("Sauce Labs Fleece Jacket");

        inventoryPage.clickCartIcon();
    }

    @Test(description = "Проверка количества товаров в корзине")
    public void testProductsAmount() {
        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemsCount(), 2, "Products list on page != 2");
    }

    @Test(description = "Проверка удаления товара из корзины")
    public void testItemDeletion() {
        CartPage cartPage = new CartPage(driver);

        cartPage.removeProduct("Sauce Labs Backpack");

        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Products list on page != 1");
    }

    @Test(description = "Проверка перехода к странице оформления заказа")
    public void testCheckout() {
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckoutButton();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one.html"),
                "Checkout page wasn't opened!");
    }

}
