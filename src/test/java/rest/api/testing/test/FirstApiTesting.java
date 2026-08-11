package rest.api.testing.test;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import rest.api.testing.common.BaseAPI;

import static io.restassured.RestAssured.given;

public class FirstApiTesting extends BaseAPI {
    String authToken;
    int userID = 48;

    @Test
    public void login() {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri("https://prepared-accurately-worm.ngrok-free.app");
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.log().all();
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("emailId", "super_user");
        jsonObject.put("password", "Ganesha@1992");
        requestSpecification.body(jsonObject.toString());
        Response response = requestSpecification.when().post("/api/users/login");
        response.then().log().all();
        JsonPath jsonPath = response.jsonPath();
        Assert.assertFalse(jsonPath.getString("access_token").isEmpty());
        authToken = jsonPath.getString("access_token");


    }

    @Test
    public void createUser() {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri("https://prepared-accurately-worm.ngrok-free.app\"");
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.log().all();
        Header authHeader = new Header("Authorization","Bearer "+ authToken);
        requestSpecification.header(authHeader);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("firstName","Ranjitha");
        jsonObject.put("lastName","AS");
        jsonObject.put("emailId","ranjitha@gmail.com");
        jsonObject.put("contactNumber","7892405721");
        jsonObject.put("password","Admin@123");
        requestSpecification.body(jsonObject.toString());
        Response response = requestSpecification.post("/api/users/register");
        JsonPath jsonPath = response.jsonPath();
        response.then().log().all();
        Assert.assertEquals(response.statusCode(),201);
        
    }



    
    @Test
    public void getUserByID(){
        RequestSpecification requestSpecification = given().pathParam("id",userID);
        requestSpecification.baseUri("https://prepared-accurately-worm.ngrok-free.app");
        requestSpecification.contentType(ContentType.JSON);
        requestSpecification.log().all();
        Response response = requestSpecification.get("/api/users/{id}");
     //   JsonPath jsonPath = response.jsonPath();
        response.then().log().all();
        Assert.assertEquals(response.statusCode(),200);
        JsonPath jsonPath = response.jsonPath();
        Assert.assertEquals(jsonPath.getInt("data.id"), userID);
    }

    @Test
    public void getPosts(){
        given().spec(requestSpecification).when().get("/posts").then().spec(responseSpecification).log().all();
    }
}
