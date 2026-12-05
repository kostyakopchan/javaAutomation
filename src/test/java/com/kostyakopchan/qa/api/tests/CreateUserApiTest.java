package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CreateUserApiTest extends BaseApiTest {

    @Feature("User API")
    @Story("Create new user")
    @Description("Verify that POST request creates user")
    @Test
    public void shouldCreateUser() {

        Map<String, String> createUserBody = Map.of(
                "name", "morpheus",
                "job", "leader"
        );

            baseRequest()
                    .body(createUserBody)
                    .when()
                    .post(USERS_ENDPOINT)
                    .then()
                    .log().all()
                    .statusCode(201)
                    .body("name", equalTo("morpheus"))
                    .body("job", equalTo("leader"))
                    .body("id", notNullValue())
                    .body("createdAt", notNullValue());
    }
}
