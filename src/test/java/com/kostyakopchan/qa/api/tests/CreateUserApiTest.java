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

public class CreateUserApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://reqres.in";
    }

    @Feature("User API")
    @Story("Create new user")
    @Description("Verify that POST request creates user")
    @Test
    public void shouldCreateUser() {

        Map<String, String> createUserBody = Map.of(
                "name", "morpheus",
                "job", "leader"
        );
            given()
                    .log().all()
                    .contentType(ContentType.JSON)
                    .body(createUserBody)
                    .when()
                    .post("/api/users")
                    .then()
                    .log().all()
                    .statusCode(201)
                    .body("name", equalTo("morpheus"))
                    .body("job", equalTo("leader"))
                    .body("id", notNullValue())
                    .body("createdAt", notNullValue());
    }
}
