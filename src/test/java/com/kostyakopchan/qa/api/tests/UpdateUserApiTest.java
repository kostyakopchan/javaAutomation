package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.isEmptyString;

public class UpdateUserApiTest extends BaseApiTest {

    @Feature("User API")
    @Story("Update user by ID")
    @Description("Verify that PUT request changes user")
    @Test
    public void shouldUpdateUser() {

        Map<String, String> updateUserBody = Map.of(
                "name", "morpheus",
                "job", "zion resident"
        );

        baseRequest()
                .body(updateUserBody)
                .when()
                .put(USERS_ENDPOINT + "/2")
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
                .delete(USERS_ENDPOINT + "/2")
                .then()
                .log().all()
                .statusCode(204)
                .body(isEmptyString());
    }
}
