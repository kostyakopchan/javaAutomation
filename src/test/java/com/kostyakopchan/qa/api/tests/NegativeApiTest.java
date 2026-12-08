package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;

@Feature("User API")
@Story("Negative API tests")
public class NegativeApiTest extends BaseApiTest {

    private static final Logger logger = LoggerFactory.getLogger(CreateUserApiTest.class);


    @DataProvider(name = "nonExistentUserIds")
    public static Object[][] provideNonExistentUserIds() {
        return new Object[][] {
                {"99999"},
                {"0"},
                {"-1"},
                {"abc"}
        };
    }

    @Description("Verify that non existing user returns error while GET")
    @Test
    public void shouldReturn404WhenUserNotFound() {

        logger.info("Searching for unexistent user");

        baseRequest()
                .log().all()
                .when()
                .get(ConfigReader.getProperty("users.endpoint") + "/99999")
                .then()
                .log().all()
                .statusCode(404);

        logger.info("Success. User not found");

    }

    @Description("Verify that non existing user returns error while DELETE")
    @Test
    public void shouldReturn204WhenDeleteNonExistentUser() {

        logger.info("Deleting unexistent user");

        baseRequest()
                .log().all()
                .when()
                .delete(ConfigReader.getProperty("users.endpoint") + "/99999")
                .then()
                .log().all()
                .statusCode(204);

        logger.info("Success. User wasn't deleted");

    }

    @Description("Verify that various non existing users return error")
    @Test(dataProvider = "nonExistentUserIds")
    public void shouldReturn404ForVariousNonExistentIds(String userId) {

        logger.info("Searching for unexistent user");

        baseRequest()
                .log().all()
                .when()
                .get(ConfigReader.getProperty("users.endpoint") + "/" + userId)
                .then()
                .log().all()
                .statusCode(404);

        logger.info("Success. User not found");

    }
}
