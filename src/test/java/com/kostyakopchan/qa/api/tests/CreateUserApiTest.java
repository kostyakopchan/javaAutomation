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

/**
 * Test class for user creation API operations.
 *
 * <p>Validates POST /api/users endpoint with various input data from CSV file.
 * Uses data-driven testing approach with TestNG DataProvider.</p>
 *
 * @see UserDataProvider
 * @since 1.0
 */
public class CreateUserApiTest extends BaseApiTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(CreateUserApiTest.class);

    /**
     * Validates user creation with provided name and job.
     *
     * <p>Test flow:</p>
     * <ol>
     *   <li>Send POST request with user data</li>
     *   <li>Verify status code 201 (Created)</li>
     *   <li>Verify response contains created user data</li>
     *   <li>Verify response contains generated id and createdAt timestamp</li>
     * </ol>
     *
     * @param name user's name from test data
     * @param job user's job title from test data
     */
    @Feature("User API")
    @Story("Create new user")
    @Description("Verify that POST request creates user")
    @Test(dataProvider = "userDataFromCsv", dataProviderClass = UserDataProvider.class)
    public void shouldCreateUser(String name, String job) {
        LOGGER.info("Creating user with name: {}, job: {}", name, job);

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

        LOGGER.info("User created successfully with ID: {}", responseUser.getId());
    }
}
