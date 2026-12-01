package com.kostyakopchan.qa.tests;

import com.kostyakopchan.qa.base.BaseTest;
import com.kostyakopchan.qa.pages.CartPage;
import com.kostyakopchan.qa.pages.InventoryPage;
import com.kostyakopchan.qa.pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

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

    @Test
    public void testProductsAmount() {
        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemsCount(), 2, "Products list on page != 2");
    }

    @Test
    public void testItemDeletion() {
        CartPage cartPage = new CartPage(driver);

        cartPage.removeProduct("Sauce Labs Backpack");

        Assert.assertEquals(cartPage.getCartItemsCount(), 1, "Products list on page != 1");
    }

    @Test
    public void testCheckout() {
        CartPage cartPage = new CartPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        cartPage.clickCheckoutButton();

        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/checkout-step-one.html"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/checkout-step-one.html"),
                "Checkout page wasn't opened! Current URL: " + currentUrl);
    }

}
