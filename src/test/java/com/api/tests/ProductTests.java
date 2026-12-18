package com.api.tests;

import com.api.base.BaseTest;
import com.api.endpoints.ApiEndpoints;

import io.restassured.response.Response;

import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ProductTests extends BaseTest {

    @Test(priority = 1)
    public void verifyGetAllProducts() {

        Response response = getRequestSpec()
                .when()
                .get(ApiEndpoints.PRODUCTS);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getList("products"),
                is(not(empty()))
        );

        System.out.println("GET All Products API Passed");
    }

    @Test(priority = 2)
    public void verifyGetSingleProduct() {

        Response response = getRequestSpec()
                .pathParam("id", 1)
                .when()
                .get(ApiEndpoints.PRODUCT_BY_ID);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getInt("id"),
                equalTo(1)
        );

        System.out.println("GET Single Product API Passed");
    }

    @Test(priority = 3)
    public void verifyProductDetails() {

        Response response = getRequestSpec()
                .pathParam("id", 1)
                .when()
                .get(ApiEndpoints.PRODUCT_BY_ID);

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getString("title"),
                not(emptyOrNullString())
        );

        assertThat(
                response.jsonPath().getFloat("price"),
                greaterThan(0.0f)
        );

        System.out.println("Product Details Validation Passed");
    }

    @Test(priority = 4)
    public void verifySearchProducts() {

        Response response = getRequestSpec()
                .queryParam("q", "phone")
                .when()
                .get("/products/search");

        logResponse(response);

        response.then().statusCode(200);

        assertThat(
                response.jsonPath().getList("products"),
                is(not(empty()))
        );

        System.out.println("Search Products API Passed");
    }
}