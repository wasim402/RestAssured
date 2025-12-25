package com.api.base;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseServices {
//    Base URI
//    Creating the Request
//    Handling the response



    private static final String BASE_URL="https://app.v3.fireflink.com";
    private RequestSpecification requestSpecification;


    public BaseServices(){
        requestSpecification= given().baseUri(BASE_URL);
    }

    protected Response postRequest(String payload, String endpoint){
        return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
    }
}
