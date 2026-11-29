package com.kostyakopchan.qa.tests;
import com.kostyakopchan.qa.base.BaseTest;
import com.kostyakopchan.qa.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testPageTitle() {
        String title = driver.getTitle();
        Assert.assertEquals(title, "Swag Labs", "Page title is incorrect");
    }

    @Test
    public void testLoginWithInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("wrong_user", "wrong_password");

        String errorMessage = loginPage.getErrorMessage();

        Assert.assertEquals(errorMessage, "Epic sadface: Username and password do not match any user in this service",
                "Error message dosen't fit requirements.");
    }
}
