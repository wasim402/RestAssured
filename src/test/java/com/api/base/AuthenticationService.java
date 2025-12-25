package com.api.base;

import io.restassured.response.Response;

public class AuthenticationService extends BaseServices {
    private static final String BASE_PATH="/appmanagement/optimize/v1/public/user/";

    public Response login(String payload){
       return postRequest(payload, BASE_PATH+"signin");
    }
}
