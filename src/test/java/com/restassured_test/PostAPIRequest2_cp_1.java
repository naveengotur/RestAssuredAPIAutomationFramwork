package com.restassured_test;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.restassured_utils.BaseTest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.minidev.json.JSONObject;

public class PostAPIRequest2_cp_1 extends BaseTest {
	
	@Test
	public void createBooking() {
		
		//general statement if test case get failed
		//	RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
		
		//prepare request body
		JSONObject booking = new JSONObject();
		JSONObject bookingDates = new JSONObject();
		
		booking.put("firstname", "api testing");
		booking.put("lastname", "tutorial");
		booking.put("totalprice", 1000);
		booking.put("depositpaid", true);
		booking.put("additionalneeds", "breakfast");
		booking.put("bookingdates", bookingDates);
		
		bookingDates.put("checkin", "2025-09-28");
		bookingDates.put("checkout", "2025-09-29");
		
		Response response =
		RestAssured
		    .given()
		        .contentType(ContentType.JSON)
		        .body(booking.toString())
		        .baseUri("https://restful-booker.herokuapp.com/booking")
		       // .log().body()  // [request body]
		      //  .log().headers() //[headers body]
		        .log().all()  // [request body and headers body]       
		    .when()
		        .post()
		    .then()
		        .assertThat()
		    //  .log().body()  // [response body]
			//  .log().headers() //[headers body]
			  .log().all()  // [response body and headers body] 
		        .statusCode(200)
		        .body("booking.firstname", Matchers.equalTo("api testing"))
		        .body("booking.totalprice", Matchers.equalTo(1000))
		        .body("booking.bookingdates.checkin", Matchers.equalTo("2025-09-28"))
		     .extract()
		        .response()
		        ;
		
		int bookingId = response.path("bookingid");
		
		RestAssured
		   .given()
		       .contentType(ContentType.JSON)
		       .pathParam("bookingID", bookingId)
		       .baseUri("https://restful-booker.herokuapp.com/booking")
		   .when()
		       .get("{bookingID}")
		   .then()
		       .assertThat()
		       .statusCode(200)
		       .body("firstname", Matchers.equalTo("api testing"))
		       .body("lastname", Matchers.equalTo("tutorial"))
		     //  .body("booking.bookingdates.checkin", Matchers.equalTo("2025-09-28"))
		       
		       ;
		       
			
		 
	}

}
