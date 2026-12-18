package com.api.tests;

import com.api.base.BaseTest;
import com.api.endpoints.ApiEndpoints;

import io.restassured.response.Response;

import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class UserTests extends BaseTest {

    @Test(priority = 1)
    public void verifyGetAllUsers() {

        Response response = getRequestSpec()
                .when()
                .get(ApiEndpoints.USERS);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getList("users"),
                is(not(empty()))
        );

        System.out.println("GET All Users API Passed");
    }

    @Test(priority = 2)
    public void verifyGetSingleUser() {

        Response response = getRequestSpec()
                .pathParam("id", 1)
                .when()
                .get(ApiEndpoints.USER_BY_ID);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getInt("id"),
                equalTo(1)
        );

        System.out.println("GET Single User API Passed");
    }

    @Test(priority = 3)
    public void verifyUserDetails() {

        Response response = getRequestSpec()
                .pathParam("id", 1)
                .when()
                .get(ApiEndpoints.USER_BY_ID);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getString("firstName"),
                not(emptyOrNullString())
        );

        assertThat(
                response.jsonPath().getString("email"),
                containsString("@")
        );

        System.out.println("User Details Validation Passed");
    }
}