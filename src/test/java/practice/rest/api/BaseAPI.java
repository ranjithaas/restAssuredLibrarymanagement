package practice.rest.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPI {
    public RequestSpecification requestSpecification = new RequestSpecBuilder().setBaseUri("https://jsonplaceholder.typicode.com").setContentType(ContentType.JSON.toString()).build();
    public ResponseSpecification responseSpecification = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();

    public RequestSpecification libraryRequestSpecification = new RequestSpecBuilder().setBaseUri("https://prepared-accurately-worm.ngrok-free.app").setContentType(ContentType.JSON.toString()).build();


}
