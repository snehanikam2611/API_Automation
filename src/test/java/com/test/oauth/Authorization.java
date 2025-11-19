package com.test.oauth;

import com.test.pojo.GetCourse;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

public class Authorization {


    public static void main(String[] args) {

//        RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token";

        String response = given().formParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParams("client_secret","erZOWM9g3UtwNRj340YYaK_W")
                .formParams("grant_type","client_credentials")
                .formParams("scope","trust")
                .when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();

        System.out.println(response);

        JsonPath js = new JsonPath(response);

        String accessToken = js.getString("access_token");


//        String response2 =given().queryParam("access_token",accessToken).when()
//                .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();/

//        System.out.println(response2);


        GetCourse gc =given().queryParam("access_token",accessToken).when()
                .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);

        System.out.println(gc.getLinkedIn());
        System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());


    }


}
