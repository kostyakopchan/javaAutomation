package com.kostyakopchan.qa.api.base;

import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

public class BaseApiTest {

    private static final Logger logger = LoggerFactory.getLogger(BaseApiTest.class);

    @BeforeClass
    public void setUp() {
        logger.info("Starting API tests setup");
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
        logger.info("Base URI set to: {}", RestAssured.baseURI);
    }

    protected RequestSpecification baseRequest() {
        return given()
                .log().all()
                .contentType(ContentType.JSON);
    }
}
