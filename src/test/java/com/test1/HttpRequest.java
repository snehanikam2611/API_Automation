package com.test1;


import com.test1.utility.ReUsableMethods;
import com.test1.utility.Payload;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class HttpRequest {
    public static void main(String[] args) {


        baseURI = "https://rahulshettyacademy.com";

        //Post
        String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body(Payload.addPlace()).when().post("maps/api/place/add/json")
                .then().assertThat().statusCode(200).body("scope", equalTo("APP")).header("server", "Apache/2.4.52 (Ubuntu)")
                .extract().response().asString();
        System.out.println(response);
        JsonPath js = new JsonPath(response);
        String placeId = js.getString("place_id");
        System.out.println(placeId);

        //Update
        given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body("{\n" +
                        "\"place_id\":\"" + placeId + "\",\n" +
                        "\"address\":\"70 winter walk, USA3\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}").when().put("maps/api/place/update/json").then().assertThat().statusCode(200)
                .body("msg", equalTo("Address successfully updated"));

        //Get
        String replaceResponse = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeId)
                .when().get("maps/api/place/get/json").
                then().log().all().assertThat().statusCode(200).extract().response().asString();
        JsonPath actualAddress = ReUsableMethods.rawToTJson(replaceResponse);
        String actAddress = actualAddress.getString("address");

        System.out.println(actAddress);

        Assert.assertEquals(actAddress, "70 winter walk, USA3");


    }
}