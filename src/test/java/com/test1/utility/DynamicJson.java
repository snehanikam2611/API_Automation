package com.test1.utility;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DynamicJson {
    @Test(dataProvider="BooksData")
    public void addBook(String isbn,String aisle) {
        RestAssured.baseURI = "http://216.10.245.166";
        String response = given().log().all().header("Content-Type", "application/json").body(Payload.addBook(isbn,aisle))
                .when().post("Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        JsonPath js = ReUsableMethods.rawToTJson(response);

        String id = js.get("ID");

        System.out.println(id);




    }

    @DataProvider(name="BooksData")
    public Object[][] getData(){
        //multidimesional array
        return new Object[][] {{"ojfwty","7857"},{"fhgfhg","68700"},{"hdjffk","8090"}};
    }
}
