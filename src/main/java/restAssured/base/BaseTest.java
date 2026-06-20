package restAssured.base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.BeforeMethod;
import restAssured.utils.PropertiesManager;


public class BaseTest {
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;

    @BeforeMethod
    public void setupForAuthCreation(){
        requestSpec= new RequestSpecBuilder()
                .setBaseUri(PropertiesManager.getProperty("baseurl"))
                .setContentType(ContentType.JSON)
                .build();

        responseSpec = new ResponseSpecBuilder().expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();
    }
}
