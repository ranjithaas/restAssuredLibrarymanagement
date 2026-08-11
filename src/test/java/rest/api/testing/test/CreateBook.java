package rest.api.testing.test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.hamcrest.Matchers;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import rest.api.testing.common.BaseAPI;
import rest.api.testing.util.LibraryListeners;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static rest.api.testing.common.LibraryConstants.createBookURL;
import static rest.api.testing.common.LibraryConstants.getBookById;
import static rest.api.testing.util.LibraryRequestBodyBuilderUtil.buildCreateBookBody;

@Listeners(rest.api.testing.util.LibraryListeners.class)
public class CreateBook extends BaseAPI {
    int bookId;
    //  private static ExtentReports extent;


//    @BeforeClass
//    public void setUp(){
//        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("C:\\Softwares\\RestAssuredProjectReport\\Library_API_Test_Report.html");
//        sparkReporter.config().setTheme(Theme.DARK);
//        sparkReporter.config().setDocumentTitle("API Automation Report");
//        sparkReporter.config().setReportName("REST Assured Execution Results");
//
//        extent = new ExtentReports();
//        extent.attachReporter(sparkReporter);
//        extent.setSystemInfo("Environment", "QA");
//        extent.setSystemInfo("API Engine", "REST Assured");
//    }


    @Test
    public void createBook(){
       // ExtentTest test = extent.createTest("createBook");
        LibraryListeners.getTest().log(Status.INFO,"Calling Create Book API");
       bookId = given()
                .spec(libraryRequestSpecification)
                .body(buildCreateBookBody())
                .log().all()
                .when()
                .post(createBookURL)
                .then()
                .spec(responseSpecification)
                .body("bookId",Matchers.notNullValue())
                .body("title",equalTo(buildCreateBookBody().get("title")))
                .body("author",equalTo(buildCreateBookBody().get("author")))
                .body("isbn",equalTo(buildCreateBookBody().get("isbn")))
                .body("publisher",equalTo(buildCreateBookBody().get("publisher")))
                .body("deleted",Matchers.is(false))
                .body("bookId",Matchers.instanceOf(Integer.class))
                .body("deleted",Matchers.instanceOf(Boolean.class))
                .time(Matchers.lessThan(5000L))
                .log().all()
                .extract().body().jsonPath().getInt("bookId");

        LibraryListeners.getTest().log(Status.INFO,"Book Created Successfully ! with Book ID " + bookId);
      // test.pass("Book created Successfully! with Id " +bookId);


    }

    @Test(dependsOnMethods = "createBook")
    public void getBookId(){
      //  ExtentTest test = extent.createTest("GetBookId");
        LibraryListeners.getTest().log(Status.INFO,"Calling grt book API");
        given()
                .spec(libraryRequestSpecification)
                .log().all()
                .when()
                .get(getBookById +bookId)
                .then()
                .spec(responseSpecification)
                .body("bookId",Matchers.notNullValue())
                .body("title",equalTo(buildCreateBookBody().get("title")))
                .body("author",equalTo(buildCreateBookBody().get("author")))
                .body("isbn",equalTo(buildCreateBookBody().get("isbn")))
                .body("publisher",equalTo(buildCreateBookBody().get("publisher")))
                .body("deleted",Matchers.is(false))
                .body("bookId",Matchers.instanceOf(Integer.class))
                .body("bookId",Matchers.equalTo(bookId))
                .body("deleted",Matchers.instanceOf(Boolean.class))
                .time(Matchers.lessThan(5000L))
                .log().all();
        LibraryListeners.getTest().log(Status.INFO,"Book details fetched Successfully! " + bookId);
      //  test.pass(" Book details fetched Successfully! " + bookId);


    }
//    @AfterClass
//    public void destroy(){
//        extent.flush();
//    }
}
