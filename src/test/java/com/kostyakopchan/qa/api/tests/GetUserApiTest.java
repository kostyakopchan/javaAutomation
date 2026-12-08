package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class GetUserApiTest extends BaseApiTest {

    private static final Logger logger = LoggerFactory.getLogger(CreateUserApiTest.class);


    @Feature("User API")
    @Story("Get user by ID")
    @Description("Verify that GET request returns correct user data")
    @Test
    public void shouldGetUserById() {

        logger.info("Getting user with ID - 2");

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

        logger.info("User received");

    }
}
