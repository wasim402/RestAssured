package com.api.tests;

import com.api.base.BaseUtility;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class DeleteProject  extends BaseUtility{


        private static final Logger log = LoggerFactory.getLogger(ProjectCreation.class);

        String projectId="PJT1050";
        String BearerToken = "Bearer eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJNTnNvS1VYQkxLS3BPblpWUUxaZWhwcGhobHdJSldCYUF4dDRkaXMwNlcwIn0.eyJleHAiOjE3NjY1MTc2NDksImlhdCI6MTc2NjQzMTI0OSwianRpIjoib25ydHJvOmU0YWEwZWVkLTkwNjgtNDlmNy1hOGU3LWU2MDY0NDQ2OWI4OSIsImlzcyI6Imh0dHBzOi8vYXBwLnYzLmZpcmVmbGluay5jb206MzAxMDEvcmVhbG1zL0ZpcmVGbGluayIsImF1ZCI6InRhcmdldC1jbGllbnQiLCJzdWIiOiJmOjg4OTI5YjAwLTczYjgtNDc0Zi1iYmJjLWRiMmUxYTNlMDc5ODpub2FjY2Vzc0B5b3BtYWlsLmNvbSIsInR5cCI6IkJlYXJlciIsImF6cCI6ImZsaW5rLXNlcnZpY2UiLCJzaWQiOiJlNjY1ZTQyNy03MmRkLTQyODEtOWU3ZS02NTgxYjFlNDNmNjgiLCJhY3IiOiIxIiwiYWxsb3dlZC1vcmlnaW5zIjpbIiJdLCJyZWFsbV9hY2Nlc3MiOnsicm9sZXMiOlsib2ZmbGluZV9hY2Nlc3MiLCJ1bWFfYXV0aG9yaXphdGlvbiJdfSwic2NvcGUiOiJwcm9maWxlIGVtYWlsIiwiY3VycmVudExpY2Vuc2VJZCI6IkxJQzI2NDQxIiwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJjdXJyZW50UHJpdmlsZWdlIjoiQWRtaW4iLCJmdWxsTmFtZSI6Ik5vIEFjY2VzcyIsImFjdGl2YXRpb25TdGF0dXMiOiJBQ1RJVkUiLCJwcml2aWxlZ2UiOiJBZG1pbiIsImxpY2Vuc2VOYW1lIjoiZmlyZS1mbGluay1MSUMyNjQ0MSB3IiwicHJlZmVycmVkX3VzZXJuYW1lIjoiTm8gQWNjZXNzIiwidXNlck5hbWUiOiJub2FjY2Vzc0B5b3BtYWlsLmNvbSIsImJpbGxpbmdDeWNsZSI6IlF1YXJ0ZXJseSIsImlkIjoiVVNSMTAxNDg4NzEiLCJsaWNlbnNlSWQiOiJMSUMyNjQ0MSIsImVtYWlsIjoibm9hY2Nlc3NAeW9wbWFpbC5jb20ifQ.PAKlI2U7L9uVWkmFYNnHQE9zW9bKrV5iqQHq_NFh6D4unybkv4TqqUzoRDk3n21k68MafB6tiXGvCwg7Ocqv4scenZxXhKyJnIMQtxTzBZ01E71jmfn92DOItdXC9Bf9Jig6RTUldgvckdPH2X0HVueJGRAsDwtzMMlv9ERtXCBL_TXsDqSOIora0QpEUCZjIZjxxSqzUJIJh1GUPi1wB1Zf11pVomHFQV5I8nWq0O5tyDLlYBjMww7dEfNWDgckbneJsUoJ-b19n-Gy1LAy_Bc5eg7i8L7jRuouS8DNmYanqs5TycgIEb-k9X3bcWm8vdJoy37IJijBswdl_byyCg";

        @Test
        public void DeleteProject() {

            BaseUtility()
                    .header("authorization", BEARER_TOKEN)
                    .pathParam("projectId", projectId)
                    .when()
                    .delete("/projects/{projectId}")
                    .then()
                    .statusCode(200)
                    .body("errorCode",equalTo(0) )
                    .body("message",containsString("project deleted successfully"))
                    .log().all();

        }
    }

