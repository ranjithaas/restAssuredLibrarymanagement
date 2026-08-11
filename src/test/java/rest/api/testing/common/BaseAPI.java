package rest.api.testing.common;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.apache.http.entity.ContentType;
import rest.api.testing.util.AuthToknGenerator;

import static rest.api.testing.common.LibraryConstants.librarybaseURL;

public class BaseAPI {
    public RequestSpecification  requestSpecification= new RequestSpecBuilder().setBaseUri("https://jsonplaceholder.typicode.com").setContentType(ContentType.APPLICATION_JSON.toString()).build();
    public  ResponseSpecification responseSpecification= new ResponseSpecBuilder().expectStatusCode(200).expectContentType(io.restassured.http.ContentType.JSON).build();
    public  RequestSpecification libraryRequestSpecification = new RequestSpecBuilder().setBaseUri(librarybaseURL).setContentType(io.restassured.http.ContentType.JSON.toString()).addHeader("Authorization","Bearer " + AuthToknGenerator.getAccessToken("admin","May@1991")).build();

}
