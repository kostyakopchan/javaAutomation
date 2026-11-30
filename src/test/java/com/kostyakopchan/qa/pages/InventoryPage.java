package com.kostyakopchan.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class InventoryPage {
    protected WebDriver driver;
    protected List<WebElement> itemsList;

    @FindBy(id="inventory_container")
    private WebElement inventoryContainer;

    public InventoryPage(WebDriver webDriver) {
        this.driver = webDriver;
        PageFactory.initElements(driver, this);
        this.itemsList = inventoryContainer.findElements(By.cssSelector("[data-test='inventory-item']"));
    }

    public List<WebElement> getItemsList() {
        return this.itemsList;
    }

    public int getProductCount() {
        return itemsList.size();

    }

    public String getProductName(WebElement itemOnPage) {
        String nameXpath = ".//div[contains(@class, 'inventory_item_name')]";

        return itemOnPage.findElement(By.xpath(nameXpath)).getText();
    }

    public WebElement getProductByName(String productName) {
        String itemXpath = "//div[contains(@class, 'inventory_item')]//div[text()='" + productName + "']";

        return inventoryContainer.findElement(By.xpath(itemXpath));
    }

    public void clickAddToCartForProduct(String productName) {
        String buttonXpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[contains(@class, 'btn_inventory')]";
        WebElement addToCartButton = inventoryContainer.findElement(By.xpath(buttonXpath));

        addToCartButton.click();
    }

    public String getProductPrice(String productName) {
        String priceXpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']";

        return inventoryContainer.findElement(By.xpath(priceXpath)).getText();
    }

    public String getAddToCartText(String productName) {
        String buttonXpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[contains(@class, 'btn_inventory')]";
        WebElement addToCartButton = inventoryContainer.findElement(By.xpath(buttonXpath));

        return addToCartButton.getText();
    }

}
