import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class MainClass {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
//        given().header("Accept","application/json")
            given().param("firstname","Jim").param("lastname","Brown")
                .when().get("/booking")
                .then().log().all().statusCode(200);
    }
}
