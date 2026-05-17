import io.restassured.RestAssured;
import org.testng.annotations.Test;
import pojo.requestclasses.createbookingrequest;

import static io.restassured.RestAssured.given;

public class createbookingtestcase extends baseclass{
    @Test
    public void createBookingWithValidData(){
        createbookingrequest request=new createbookingrequest();
        request.setfirstname("John");
        request.setlastname("Doe");
        request.settotalprice(150);
        request.setdepositpaid(true);
        
        given().header("content-type","application/json")
                .header("Accept","application/json")
            .body(request)
            .when()
            .post()
            .then()
            .statusCode(200);
    }
}
