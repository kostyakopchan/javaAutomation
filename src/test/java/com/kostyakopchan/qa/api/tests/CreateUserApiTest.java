package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.data.UserDataProvider;
import com.kostyakopchan.qa.api.models.User;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class CreateUserApiTest extends BaseApiTest {

    private static final Logger logger = LoggerFactory.getLogger(CreateUserApiTest.class);

    @Feature("User API")
    @Story("Create new user")
    @Description("Verify that POST request creates user")
    @Test(dataProvider = "userDataFromCsv", dataProviderClass = UserDataProvider.class)
    public void shouldCreateUser(String name, String job) {
        logger.info("Creating user with name: {}, job: {}", name, job);

        User user = new User(name, job);

            User responseUser = baseRequest()
                    .body(user)
                    .when()
                    .post(ConfigReader.getProperty("users.endpoint"))
                    .then()
                    .log().all()
                    .statusCode(201)
                    .extract()
                    .as(User.class);


        assertEquals(responseUser.getName(), name);
        assertEquals(responseUser.getJob(), job);
        assertNotNull(responseUser.getId());
        assertNotNull(responseUser.getCreatedAt());

        logger.info("User created successfully with ID: {}", responseUser.getId());

    }
}
