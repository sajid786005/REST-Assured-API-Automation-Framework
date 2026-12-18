package com.api.tests;

import com.api.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class AuthTests extends BaseTest {

    @Test(priority = 1)
    public void verifyValidLogin() {

        Response response = getRequestSpec()
                .body("{\"username\":\"emilys\",\"password\":\"emilyspass\"}")
                .when()
                .post("/auth/login");

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getString("accessToken"),
                not(emptyOrNullString())
        );

        System.out.println("Valid Login API Passed");
    }

    @Test(priority = 2)
    public void verifyLoginToken() {

        Response response = getRequestSpec()
                .body("{\"username\":\"emilys\",\"password\":\"emilyspass\"}")
                .when()
                .post("/auth/login");

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getString("accessToken"),
                notNullValue()
        );

        System.out.println("Login Token Validation Passed");
    }

    @Test(priority = 3)
    public void verifyInvalidLogin() {

        Response response = getRequestSpec()
                .body("{\"username\":\"wronguser\",\"password\":\"wrongpass\"}")
                .when()
                .post("/auth/login");

        logResponse(response);

        response.then().statusCode(400);

        System.out.println("Invalid Login API Passed");
    }
}