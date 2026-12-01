package com.kostyakopchan.qa.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    private WebElement waitForElement(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    @FindBy(id="inventory_container")
    private WebElement inventoryContainer;

    public InventoryPage(WebDriver webDriver) {
        this.driver = webDriver;
        PageFactory.initElements(driver, this);
    }

    public List<WebElement> getItemsList() {
        return inventoryContainer.findElements(By.cssSelector("[data-test='inventory-item']"));
    }

    public int getProductCount() {
        return getItemsList().size();
    }

    public String getProductName(WebElement itemOnPage) {
        String nameXpath = ".//div[contains(@class, 'inventory_item_name')]";

        return itemOnPage.findElement(By.xpath(nameXpath)).getText();
    }

    public WebElement getProductByName(String productName) {
        String itemXpath = "//div[@class='inventory_item'][.//div[text()='" + productName + "']]";
        return inventoryContainer.findElement(By.xpath(itemXpath));
    }

    private WebElement getAddToCartButton(String productName) {
        String buttonXpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[contains(@class, 'btn_inventory')]";
        return inventoryContainer.findElement(By.xpath(buttonXpath));
    }

    public void clickAddToCartForProduct(String productName) {
        getAddToCartButton(productName).click();
    }

    public String getProductPrice(String productName) {
        String priceXpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']";

        return inventoryContainer.findElement(By.xpath(priceXpath)).getText();
    }

    public String getAddToCartText(String productName) {
        return getAddToCartButton(productName).getText();
    }

    public void clickCartIcon() {
        driver.findElement(By.cssSelector("[data-test='shopping-cart-link']")).click();
    }

}
