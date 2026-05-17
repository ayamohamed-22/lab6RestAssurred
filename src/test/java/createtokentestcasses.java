import org.testng.annotations.Test;
import pojo.requestclasses.createTokenRequest;

import static io.restassured.RestAssured.given;
import endPoint.projectEndPoint;

public class createtokentestcasses extends baseclass {
    createTokenRequest request=new createTokenRequest();

    @Test
    public void checkLoginWithValidCredentials(){
        request.setusername("admin");
        request.setpassword("password123");
        given().header("content-type","application/json")
                .body(request)
                .when().post(projectEndPoint.Auth)
                .then().log().all().statusCode(200);
    }
    
    @Test
    public void checkLoginWithInvalidCredentials(){

    }
    
    @Test
    public void checkAnotherHttpMethod(){

    }



}
