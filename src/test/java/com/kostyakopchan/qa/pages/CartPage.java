package com.kostyakopchan.qa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    @FindBy(id = "cart_contents_container")
    private WebElement cartContainer;

    public CartPage(WebDriver webDriver) {
        this.driver = webDriver;
        PageFactory.initElements(driver, this);
    }

    @Step("Ожидание появления элемента на странице по локатору")
    private WebElement waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    @Step("Получение списка товаров в корзине")
    public List<WebElement> getItemsList() {
        return cartContainer.findElements(By.cssSelector("[data-test='inventory-item']"));
    }

    @Step("Получение количества товаров в корзине")
    public int getCartItemsCount() {
        return getItemsList().size();
    }

    @Step("Поиск кнопки удаления товара из корзины")
    public WebElement getRemoveButton(WebElement item) {
        return item.findElement(By.cssSelector("[class='btn btn_secondary btn_small cart_button']"));
    }

    @Step("Получение имен товаров в корзине")
    public List<String> getProductsNames(List<WebElement> itemsList) {
        List<String> productsList = new ArrayList<>();

        for (WebElement item : itemsList) {
            productsList.add(item.findElement(By.cssSelector("[data-test='inventory-item-name']")).getText());
        }
        return productsList;
    }

    @Step("Получение имени товара в корзине")
    public String getProductName (WebElement item) {
        return item.findElement(By.cssSelector("[data-test='inventory-item-name']")).getText();
    }

    @Step("Удаление товара из корзины")
    public void removeProduct(String productName) {
        List<WebElement> elements = getItemsList();

        for (WebElement element : elements) {
            if (productName.equals(getProductName(element))) {
                getRemoveButton(element).click();
                break;
            }
        }
    }

    @Step("Переход к оформлению покупки")
    public void clickCheckoutButton() {
        waitForElement(By.id("checkout")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("checkout-step-one.html"));
    }

    @Step("Проверка наличия товара в корзине")
    public boolean isProductInCart(String productName) {
        return getProductsNames(getItemsList()).contains(productName);
    }
}
