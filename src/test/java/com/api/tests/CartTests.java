package com.api.tests;

import com.api.base.BaseTest;
import com.api.endpoints.ApiEndpoints;

import io.restassured.response.Response;

import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CartTests extends BaseTest {

    @Test(priority = 1)
    public void verifyGetAllCarts() {

        Response response = getRequestSpec()
                .when()
                .get(ApiEndpoints.CARTS);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getList("carts"),
                is(not(empty()))
        );

        System.out.println("GET All Carts API Passed");
    }

    @Test(priority = 2)
    public void verifyGetSingleCart() {

        Response response = getRequestSpec()
                .pathParam("id", 1)
                .when()
                .get(ApiEndpoints.CART_BY_ID);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getInt("id"),
                equalTo(1)
        );

        System.out.println("GET Single Cart API Passed");
    }

    @Test(priority = 3)
    public void verifyCartDetails() {

        Response response = getRequestSpec()
                .pathParam("id", 1)
                .when()
                .get(ApiEndpoints.CART_BY_ID);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getList("products"),
                is(not(empty()))
        );

        assertThat(
                response.jsonPath().getFloat("total"),
                greaterThan(0.0f)
        );

        System.out.println("Cart Details Validation Passed");
    }

    @Test(priority = 4)
    public void verifyGetUserCarts() {

        Response response = getRequestSpec()
                .pathParam("id", 1)
                .when()
                .get("/carts/user/{id}");

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getList("carts"),
                is(not(empty()))
        );

        System.out.println("GET User Carts API Passed");
    }
}