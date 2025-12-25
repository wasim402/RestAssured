package com.api.base;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeMethod;


import static io.restassured.RestAssured.given;

public class BaseUtility {

     static final String BASE_URL="https://app.v3.fireflink.com";
     static final String BASE_Path="project/optimize/v1/";
     static final String BASE_Path1="appmanagement/optimize/v1/";


    protected static String BEARER_TOKEN;

    @BeforeMethod
     public void RetrunToken(){

        String Payload = """
                {
                      "emailId": "fullaccess@yopmail.com",
                      "password": "lAA6cLqoL8xYvhunOFTsWaSaxdovf4+9avsEmRS9YNoksFiUuvfgm8pjmioZv8b5eWzj2bfVv//Ls8HHY1BC3UTQi2pfRSk+l3uXd99xVbZanvHndry6Do1qFpWXhpxhAPWtxO61dwiWuhX/JUrIfifu6U24JkfgZ+SpQjZWTKrXECHUP0gv/c/GqOwTCwkv37JiePEDPbAcG9WXLO54GTD7ru8LOQggkKER5msC70+/AWwiL6jss+h2qTyKLqlnKK5xRmg5bV4PArMAO+9VfzCrgdMlggdCQq74nXvjh5VfrGtwvmoHixt1cuGXA2xoY02Ed37CCDSY7ULDIbRrqQ=="
                }
                """;

        Response response =
                given()
                        .baseUri("https://app.v3.fireflink.com")
                        .basePath("/appmanagement/optimize/v1")
                        .contentType(ContentType.JSON)
                        .body(Payload)
                        .when()
                        .post("/public/user/signin")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

         BEARER_TOKEN = "Bearer "+response.jsonPath().getString("responseObject.access_token");
//        System.out.println(BEARER_TOKEN);
    }


    public RequestSpecification BaseUtility(){

      return  given()
                .baseUri(BASE_URL)
                .basePath(BASE_Path)
                .headers("origin", BASE_URL ,"Referer", "https://app.v3.fireflink.com/signin");
//
    }


}
