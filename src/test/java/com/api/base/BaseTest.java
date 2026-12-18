package com.api.base;

import com.api.utils.ConfigReader;
import com.api.listeners.ExtentReportFilter;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

public class BaseTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void setup() {

        String baseUrl = ConfigReader.getProperty("base.url");

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new ExtentReportFilter())
                .build();

        System.out.println("API Base Configuration Initialized: " + baseUrl);
    }

    protected RequestSpecification getRequestSpec() {

        return given()
                .spec(requestSpec)
                .log().all();
    }

    protected Response logResponse(Response response) {

        response.then().log().all();

        return response;
    }
}