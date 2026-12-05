package com.kostyakopchan.qa.api.base;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

public class BaseApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://reqres.in";
    }

    protected RequestSpecification baseRequest() {
        return given()
                .log().all()
                .contentType(ContentType.JSON);
    }

    protected static final String USERS_ENDPOINT = "/api/users";
}
