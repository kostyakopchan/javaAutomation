package com.kostyakopchan.qa.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class GetUserApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }

    @Feature("User API")
    @Story("Get user by ID")
    @Description("Verify that GET request returns correct user data")
    @Test(description = "Verify that GET request returns correct user data")
    public void shouldGetUserById() {
        given()
                .when()
                .get("/api/users/2")
                .then()
                .log().all()
                .statusCode(200)
                .body("data.email", equalTo("janet.weaver@reqres.in"))
                .body("data.id", equalTo(2))
                .body("data.first_name", notNullValue())
                .body("data.last_name", notNullValue());

    }
}
