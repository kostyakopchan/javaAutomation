package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.models.User;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class CreateUserApiTest extends BaseApiTest {

    @Feature("User API")
    @Story("Create new user")
    @Description("Verify that POST request creates user")
    @Test
    public void shouldCreateUser() {

        User user = new User(ConfigReader.getProperty("default.user.name"),
                ConfigReader.getProperty("default.user.job"));

            User responseUser = baseRequest()
                    .body(user)
                    .when()
                    .post(ConfigReader.getProperty("users.endpoint"))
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
