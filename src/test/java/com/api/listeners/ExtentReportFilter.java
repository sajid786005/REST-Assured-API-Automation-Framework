package com.api.listeners;

import com.aventstack.extentreports.ExtentTest;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import io.restassured.response.Response;

public class ExtentReportFilter implements Filter {

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext context) {

        ExtentTest test = ExtentReportListener.getTest();

        if (test != null) {
            test.info("REQUEST: "
                    + requestSpec.getMethod()
                    + " "
                    + requestSpec.getURI());

            String requestBody = requestSpec.getBody();

            if (requestBody != null && !requestBody.isEmpty()) {
                test.info("REQUEST BODY: " + maskSensitiveData(requestBody));
            }
        }

        Response response = context.next(requestSpec, responseSpec);

        if (test != null) {
            test.info("RESPONSE STATUS CODE: " + response.getStatusCode());

            String responseBody = response.getBody().asPrettyString();

            if (responseBody != null && !responseBody.isEmpty()) {
                test.info("RESPONSE BODY: " + maskSensitiveData(responseBody));
            }
        }

        return response;
    }

    private String maskSensitiveData(String data) {

        if (data == null) {
            return "";
        }

        return data.replaceAll(
                "(?i)(\"(?:password|accessToken|refreshToken|token)\"\\s*:\\s*\")[^\"]*(\")",
                "$1****$2"
        );
    }
}