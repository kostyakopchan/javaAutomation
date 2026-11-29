package com.kostyakopchan.qa.base;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testPageTitle() {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
    }
}
