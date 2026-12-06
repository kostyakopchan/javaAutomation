package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class GetUserApiTest extends BaseApiTest {

    @Feature("User API")
    @Story("Get user by ID")
    @Description("Verify that GET request returns correct user data")
    @Test
    public void shouldGetUserById() {
        baseRequest()
                .when()
                .get(ConfigReader.getProperty("users.endpoint") + "/2")
                .then()
                .log().all()
                .statusCode(200)
                .body("data.email", equalTo("janet.weaver@reqres.in"))
                .body("data.id", equalTo(2))
                .body("data.first_name", notNullValue())
                .body("data.last_name", notNullValue());

    }
}
