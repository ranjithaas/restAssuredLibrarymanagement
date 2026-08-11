package rest.api.testing.util;

import io.restassured.http.ContentType;
import rest.api.testing.common.BaseAPI;

import static io.restassured.RestAssured.given;
import static rest.api.testing.common.LibraryConstants.createUserLoginURL;
import static rest.api.testing.common.LibraryConstants.librarybaseURL;
import static rest.api.testing.util.LibraryRequestBodyBuilderUtil.buildUserLoginBody;

public class AuthToknGenerator extends BaseAPI {

    public static String getAccessToken( String userName,String password){
        String token = given()
                .baseUri(librarybaseURL)
                .contentType(ContentType.JSON)
                .body(buildUserLoginBody(userName,password))
                .log().all()
                .when()
                .post(createUserLoginURL)
                .then()
                .log().all()
                .extract().body().jsonPath().getString("token");
                return token;




    }
}
