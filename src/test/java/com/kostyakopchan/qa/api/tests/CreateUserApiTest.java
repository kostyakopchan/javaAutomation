package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.models.User;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;

public class CreateUserApiTest extends BaseApiTest {

    @Feature("User API")
    @Story("Create new user")
    @Description("Verify that POST request creates user")
    @Test
    public void shouldCreateUser() {

        User user = new User("morpheus", "leader");

            User responseUser = baseRequest()
                    .body(user)
                    .when()
                    .post(USERS_ENDPOINT)
                    .then()
                    .log().all()
                    .statusCode(201)
                    .extract()
                    .as(User.class);


        assertEquals(responseUser.getName(), "morpheus");
        assertEquals(responseUser.getJob(), "leader");
        assertNotNull(responseUser.getId());
        assertNotNull(responseUser.getCreatedAt());
    }
}
