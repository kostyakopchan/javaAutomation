package com.kostyakopchan.qa.tests;
import com.kostyakopchan.qa.base.BaseTest;
import com.kostyakopchan.qa.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testPageTitle() {
        String title = driver.getTitle();
        Assert.assertEquals(title, "Swag Labs", "Page title is incorrect");
    }

    @Test(description = "Verify error message appears with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver);

        if (loginPage.isLoginPageLoaded()){
            loginPage.login("wrong_user", "wrong_password");

            String errorMessage = loginPage.getErrorMessage();

            Assert.assertEquals(errorMessage, "Epic sadface: Username and password do not match any user in this service",
                    "Error message dosen't fit requirements.");
        } else {
            Assert.assertTrue(loginPage.isLoginPageLoaded(), "Login Page is not loaded.");
        }
    }

    @Test(description = "Verify successful login with valid credentials")
    public void testLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver);

        if (loginPage.isLoginPageLoaded()){
            loginPage.login("standard_user", "secret_sauce");

            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Login unsucceeded.");
        } else {
            Assert.assertTrue(loginPage.isLoginPageLoaded(), "Login Page is not loaded.");
        }
    }
}
