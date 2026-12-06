package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.models.User;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.blankOrNullString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class UpdateUserApiTest extends BaseApiTest {

    @Feature("User API")
    @Story("Update user by ID")
    @Description("Verify that PUT request changes user")
    @Test
    public void shouldUpdateUser() {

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
    }

    @Feature("User API")
    @Story("Delete user by ID")
    @Description("Verify that DELETE request removes user")
    @Test
    public void shouldDeleteUser() {

        baseRequest()
                .log().all()
                .when()
                .delete(ConfigReader.getProperty("users.endpoint") + "/2")
                .then()
                .log().all()
                .statusCode(204)
                .body(blankOrNullString());
    }
}
