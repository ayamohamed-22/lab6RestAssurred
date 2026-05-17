import endPoint.projectEndPoint;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class getbookingidtestcasses extends baseclass{
    @Test
    public void verifybookingreturned(){
                       given()
                       .when().get(projectEndPoint.booking)
                       .then().log().all().statusCode(200);
    }

}
