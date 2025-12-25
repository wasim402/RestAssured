package com.api.tests;
import com.api.base.BaseUtility;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class Sign_inAPI extends BaseUtility {
//    private static final Logger log = LoggerFactory.getLogger(Sign_inAPI.class);


    @Test
    void demo(){

        String Payload = """
                {
                      "emailId": "fullaccess@yopmail.com",
                      "password": "lAA6cLqoL8xYvhunOFTsWaSaxdovf4+9avsEmRS9YNoksFiUuvfgm8pjmioZv8b5eWzj2bfVv//Ls8HHY1BC3UTQi2pfRSk+l3uXd99xVbZanvHndry6Do1qFpWXhpxhAPWtxO61dwiWuhX/JUrIfifu6U24JkfgZ+SpQjZWTKrXECHUP0gv/c/GqOwTCwkv37JiePEDPbAcG9WXLO54GTD7ru8LOQggkKER5msC70+/AWwiL6jss+h2qTyKLqlnKK5xRmg5bV4PArMAO+9VfzCrgdMlggdCQq74nXvjh5VfrGtwvmoHixt1cuGXA2xoY02Ed37CCDSY7ULDIbRrqQ=="
                }
                """;

        Response response=BaseUtility()
                .contentType(ContentType.JSON)
                .body(Payload)
                .when()
                .post("/public/user/signin")
                .then()
                .statusCode(200)
                .log().all()
                .extract().response();
    }
}
