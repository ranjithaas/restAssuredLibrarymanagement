package practice.rest.api;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class FirstAPI {

    @Test
    public void getposts(){
        given().spec(requestSpecification).when().get("/posts").then().spec(responseSpecification).log().all();
      //  given().spec(requestSpecification).when().get("/posts").then().spec(responseSpecification).log().all();
    }
}
