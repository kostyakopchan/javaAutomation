package com.kostyakopchan.qa.tests;

import com.kostyakopchan.qa.base.BaseTest;
import com.kostyakopchan.qa.pages.LoginPage;
import com.kostyakopchan.qa.utils.CsvReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String filePath = getClass().getClassLoader()
                .getResource("testdata/loginData.csv")
                .getPath();
        return CsvReader.readCsv(filePath);
    }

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

    @Test(dataProvider = "loginData")
    public void testLoginWithDifferentUsers(String username, String password, boolean shouldSucceed, String description) {

        System.out.println("\n=== Testing: " + description + " ===");
        System.out.println("Username: " + username + ", Expected success: " + shouldSucceed);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        if (shouldSucceed) {

            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                    "Login should succeed for user: " + username);
            System.out.println("✓ Login successful as expected");
        } else {

            String errorMessage = loginPage.getErrorMessage();
            Assert.assertFalse(errorMessage.isEmpty(),
                    "Error message should be displayed for user: " + username);
            System.out.println("✓ Error message displayed as expected: " + errorMessage);
        }
    }
}