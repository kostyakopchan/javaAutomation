package com.kostyakopchan.qa.tests;
import com.kostyakopchan.qa.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testPageTitle() {
        String title = driver.getTitle();
        Assert.assertEquals(title, "Swag Labs", "Page title is incorrect");
    }
}
