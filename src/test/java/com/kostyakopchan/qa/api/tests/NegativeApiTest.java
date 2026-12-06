package com.kostyakopchan.qa.api.tests;

import com.kostyakopchan.qa.api.base.BaseApiTest;
import com.kostyakopchan.qa.api.models.User;
import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.blankOrNullString;

@Feature("User API")
@Story("Negative API tests")
public class NegativeApiTest extends BaseApiTest {

    @Description("Verify that non existing user returns error while GET")
    @Test
    public void testGetNonExistingUser() {
        baseRequest()
                .log().all()
                .when()
                .get(ConfigReader.getProperty("users.endpoint") + "/99999")
                .then()
                .log().all()
                .statusCode(404);
    }

    @Description("Verify that non existing user returns error while DELETE")
    @Test
    public void testDeleteNonExistingUser() {
        baseRequest()
                .log().all()
                .when()
                .delete(ConfigReader.getProperty("users.endpoint") + "/99999")
                .then()
                .log().all()
                .statusCode(204);
    }
}
