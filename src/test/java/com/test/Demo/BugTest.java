package com.test.Demo;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.io.File;

import static io.restassured.RestAssured.given;

public class BugTest {


    public static void main(String[] args) {

        RestAssured.baseURI = "https://snqa.atlassian.net";

       String responce =  given().log().all().header("Content-Type","application/json")
        .header("Authorization","Basic c21ydHNuZWhhQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBOSC00Z0NHcU1sMzRYMkVKTGhiSFlPQ1RIWU45cXhZZjd6bmtpdlBGN0k5ZkpYMkZYbkhXYTJ0MkZFZWJuY1FqazdNUk5yVmt2ZmVmUHVSeUYtQk01Ny1nVWZRczlnNl9sU00ySkxtR01hUktyRW1HcTNTazBCOGJha0NpOHB2OVZNMllvUmJEazgxbE5OV29WT3BTYmY1UDRMbk0wbUtSN3oySENydnhlOTg9RkQyRDIyRjY=")
                .body("{\n" +
                        "  \"fields\": {\n" +
                        "    \"project\": {\n" +
                        "      \"key\": \"SCRUM\"\n" +
                        "    },\n" +
                        "    \"issuetype\": {\n" +
                        "      \"name\": \"Bug\"\n" +
                        "    },\n" +
                        "    \"summary\": \"Home page2 not loading\"\n" +
                        "  }\n" +
                        "}").when().post("rest/api/3/issue")
                .then().log().all().assertThat().statusCode(201).extract().response().asString();

        JsonPath js =new JsonPath(responce);
        String bugID = js.getString("id");
        System.out.println(bugID);

        //Add Attachment
       String attachmentRes= given().header("X-Atlassian-Token","no-check")
                .header("Authorization","Basic c21ydHNuZWhhQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBOSC00Z0NHcU1sMzRYMkVKTGhiSFlPQ1RIWU45cXhZZjd6bmtpdlBGN0k5ZkpYMkZYbkhXYTJ0MkZFZWJuY1FqazdNUk5yVmt2ZmVmUHVSeUYtQk01Ny1nVWZRczlnNl9sU00ySkxtR01hUktyRW1HcTNTazBCOGJha0NpOHB2OVZNMllvUmJEazgxbE5OV29WT3BTYmY1UDRMbk0wbUtSN3oySENydnhlOTg9RkQyRDIyRjY=")
                .multiPart("file",new File("C:\\Users\\Sneha\\Downloads\\Library+API.docx"))
                .when().post("rest/api/3/issue/"+bugID+"/attachments")
                .then().assertThat().statusCode(200).extract().response().asString();

       JsonPath js1 = new JsonPath(attachmentRes);
        System.out.println(js1.getString("filename"));
    }

}
