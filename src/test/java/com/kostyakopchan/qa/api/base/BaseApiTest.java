package com.kostyakopchan.qa.api.base;

import com.kostyakopchan.qa.api.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

public class BaseApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
    }

    protected RequestSpecification baseRequest() {
        return given()
                .log().all()
                .contentType(ContentType.JSON);
    }
}
