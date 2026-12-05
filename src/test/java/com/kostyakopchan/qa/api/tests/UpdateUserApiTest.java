package com.kostyakopchan.qa.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.isEmptyString;

public class UpdateUserApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://reqres.in";
    }

    @Feature("User API")
    @Story("Update user by ID")
    @Description("Verify that PUT request changes user")
    @Test
    public void shouldUpdateUser() {

        Map<String, String> updatedBody = Map.of(
                "name", "morpheus",
                "job", "zion resident"
        );
        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(updatedBody)
                .when()
                .put("/api/users/2")
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("morpheus"))
                .body("job", equalTo("zion resident"))
                .body("updatedAt", notNullValue());
    }

    @Feature("User API")
    @Story("Delete user by ID")
    @Description("Verify that DELETE request removes user")
    @Test
    public void shouldDeleteUser() {

        given()
                .when()
                .delete("/api/users/2")
                .then()
                .log().all()
                .statusCode(204)
                .body(isEmptyString());
    }
}
