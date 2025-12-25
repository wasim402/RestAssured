package com.api.tests;

import com.api.base.BaseUtility;
import io.restassured.http.ContentType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;

public class ProjectCreation extends BaseUtility {


    private static final Logger log = LoggerFactory.getLogger(ProjectCreation.class);
    String ProjectName="NewProject100";
//    String BearerToken= BEARER_TOKEN;
//    String BearerToken= bearerToken ;
    String jsonData = """
        {
          "name": "%s",
          "type": "Mobile",
          "appPackage": "",
          "appActivity": "",
          "bundleId": "",
          "appType": "Native",
          "platform": "Android & iOS"
        }
        """.formatted(ProjectName);

    @Test
    public void createProject() {

        BaseUtility()
                .contentType(ContentType.MULTIPART)
                .header("authorization", BEARER_TOKEN)
                .multiPart("data", jsonData)
//                .formParams(jsonData)
                .when()
                .post("/projects/")
                .then()
                .statusCode(200)
                .body("message", equalTo(ProjectName+" project created successfully"))
                .log().all();
    }
}
