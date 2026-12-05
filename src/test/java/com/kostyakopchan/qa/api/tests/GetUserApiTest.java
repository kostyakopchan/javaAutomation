package com.kostyakopchan.qa.api.tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetUserApiTest {

    @Test
    public void shouldGetUserById() {
        given()
            .baseUri("https://reqres.in")
        .when()
            .get("/api/users/2")
        .then()
            .statusCode(200)
            .body("data.email", equalTo("janet.weaver@reqres.in"));

    }
}
