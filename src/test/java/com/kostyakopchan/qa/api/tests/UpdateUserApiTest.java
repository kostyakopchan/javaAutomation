package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.models.User;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.blankOrNullString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class UpdateUserApiTest extends BaseApiTest {

    private static final Logger logger = LoggerFactory.getLogger(CreateUserApiTest.class);


    @Feature("User API")
    @Story("Update user by ID")
    @Description("Verify that PUT request changes user")
    @Test
    public void shouldUpdateUser() {

        logger.info("Trying to update user");


        User user = new User("morpheus", "zion resident");

        baseRequest()
                .body(user)
                .when()
                .put(ConfigReader.getProperty("users.endpoint") + "/2")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("morpheus"))
                .body("job", equalTo("zion resident"))
                .body("updatedAt", notNullValue());

        logger.info("Success. User was updated.");

    }

    @Feature("User API")
    @Story("Delete user by ID")
    @Description("Verify that DELETE request removes user")
    @Test
    public void shouldDeleteUser() {

        logger.info("Trying to delete user");

        baseRequest()
                .log().all()
                .when()
                .delete(ConfigReader.getProperty("users.endpoint") + "/2")
                .then()
                .log().all()
                .statusCode(204)
                .body(blankOrNullString());

        logger.info("Success. User was deleted.");

    }
}
