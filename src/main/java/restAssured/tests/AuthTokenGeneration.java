package restAssured.tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import restAssured.base.BaseTest;
import restAssured.payloads.Payloads;
import restAssured.pojo.user.BookingDates;
import restAssured.pojo.user.BookingResponse;
import restAssured.pojo.user.BookingUser;
import restAssured.utils.PropertiesManager;

import java.awt.print.Book;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;


public class AuthTokenGeneration extends BaseTest {

    @Test
    public void generateAuthToken(){
        Response response1 =given().spec(requestSpec).body(Payloads.usernamePassword())
                .when().post(PropertiesManager.getProperty("createauth"));
               //.then().spec(responseSpec).log().all();
               String token= response1.jsonPath().getString("token");
        System.out.println(token);

         Response response=given().spec(requestSpec).pathParams("id","3").when().get("/booking/{id}");
      //  BookingUser user = response.as(BookingUser.class);
        System.out.println(response.getStatusCode());
        System.out.println(response.getContentType());
      //  System.out.println(user);
//        List<Map<String,Integer>> bookingLst = response.jsonPath().getList("");
//        bookingLst.forEach(lst->
//        {
//            System.out.println(lst.entrySet());
//        });

        BookingUser bookingUser = new BookingUser("Shree","vs",111,true,new BookingDates("2022-08-01","2023-02-02"),"breakast");

       response= given().log().all().spec(requestSpec).accept(ContentType.JSON).body(bookingUser).when().post("booking");
//        System.out.println(response.getStatusCode());
//        System.out.println(response.getContentType());
//        System.out.println(response.asPrettyString());
//        System.out.println(response.as(BookingResponse.class).toString());

        given().spec(requestSpec).log().all().header("Cookie","token="+token).when().delete("/booking/");

    }
}
