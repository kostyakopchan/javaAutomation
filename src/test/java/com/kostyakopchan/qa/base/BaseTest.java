package com.kostyakopchan.qa.base;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void driverInit(){
        WebDriverManager.chromedriver().setup();

        this.driver = new ChromeDriver();

        this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        this.driver.get("https://www.saucedemo.com/");

    }

    @AfterMethod
    public void driverQuit(){
        this.driver.quit();
    }
}
