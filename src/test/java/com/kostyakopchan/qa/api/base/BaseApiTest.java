package com.kostyakopchan.qa.api.base;

import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

/**
 * Base class for all API tests.
 *
 * <p>Provides common setup and utility methods for API testing with REST Assured.
 * Configures base URI from configuration file and provides pre-configured request builder.</p>
 *
 * <p>Example usage:</p>
 * <pre>
 * public class MyApiTest extends BaseApiTest {
 *     {@literal @}Test
 *     public void testEndpoint() {
 *         baseRequest()
 *             .get("/api/users")
 *             .then()
 *             .statusCode(200);
 *     }
 * }
 * </pre>
 *
 * @see io.restassured.RestAssured
 * @since 1.0
 */
public class BaseApiTest {

    private static final Logger logger = LoggerFactory.getLogger(BaseApiTest.class);

    /**
     * Sets up REST Assured configuration before test class execution.
     * Reads base URI from configuration file based on current environment.
     */
    @BeforeClass
    public void setUp() {
        logger.info("Starting API tests setup");
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
        logger.info("Base URI set to: {}", RestAssured.baseURI);
    }

    /**
     * Creates pre-configured request specification with logging and JSON content type.
     *
     * @return RequestSpecification with enabled logging and JSON content type
     */
    protected RequestSpecification baseRequest() {
        return given()
                .log().all()
                .contentType(ContentType.JSON);
    }
}
