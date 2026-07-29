package com.TestingAcademy.Misc;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import org.testng.annotations.TestInstance;

public class Testfile {

    //to test anything for understanding purpose(this folder will dlt afterwards)
@Test
    public  void postRequest (){

        String payload = "{\n" +
                "   \"username\" : \"admin\",\n" +
                "   \"password\" : \"password123\"\n" +
                "}";

        RestAssured
                .given()
                .baseUri("https://restful-booker.herokuapp.com")
                .basePath("/auth")
                .contentType(ContentType.JSON)

                .when().body(payload).post()

                .then().log().all().statusCode(200);

    }
}

