package com.restassured_test;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.restassured_utils.BaseTest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import net.minidev.json.JSONObject;

public class PostAPIRequest_If_Failed_cp_1 extends BaseTest{
	
	@Test
	public void createBooking() {
		
		//general statement if testcaseget failed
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
		
		RestAssured
		    .given()
		        .contentType(ContentType.JSON)
		        .body(booking.toString())
		        .baseUri("https://restful-booker.herokuapp.com/booking")
		       // .log().body()  // [request body]
		      //  .log().headers() //[headers body]
		      //  .log().all()  // [request body and headers body]       
		    .when()
		        .post()
		    .then()
		        .assertThat()
		    //  .log().body()  // [response body]
			//  .log().headers() //[headers body]
			//  .log().all()  // [response body and headers body] 
		    //    .log().ifValidationFails()
		        	//purposely failed the testcase get the response in below script        
		        .statusCode(200)
		        .body("booking.firstname", Matchers.equalTo("api testing123s"))
		        .body("booking.totalprice", Matchers.equalTo(1000))
		        .body("booking.bookingdates.checkin", Matchers.equalTo("2025-09-28"))
		        
		        ;
		 
	}

}
