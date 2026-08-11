package rest.api.testing.test;


import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import rest.api.testing.common.BaseAPI;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static rest.api.testing.common.LibraryConstants.signUpURL;
import static rest.api.testing.util.LibraryRequestBodyBuilderUtil.buildCratUserBody;

//self sign up no need of authentication/access token
public class LibraryCreateUser extends BaseAPI {

    @Test
    public void createUser(){
        given()
                .spec(libraryRequestSpecification)
                .body(buildCratUserBody())
                .log().all()
                .when()
                .post(signUpURL)
                .then()
                .spec(responseSpecification)
                .time(Matchers.lessThan(10000L))
                .time(Matchers.greaterThan(1L), TimeUnit.SECONDS)
                .log().all()
                .body("authorities[0].authority",equalTo("ROLE_USER"))
                .body("role",equalTo("ADMIN"));

    }

}
