package com.restassured_test;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.restassured_pojos.Booking;
import com.restassured_pojos.BookingDates;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostAPIRequestUsingPojos1_cp_3 {

	@Test
	public void postAPIRequest() {
		
		try {
			BookingDates bookingDates= new BookingDates("2025-10-02","2025-10-03");
			
			Booking booking = new Booking("Testers", "Testing", "breakfast",1000,true,bookingDates);
			
			ObjectMapper objectMapper = new ObjectMapper();
			
			//serialization
			
		//	String requestBody = objectMapper.writeValueAsString(booking);
			
			String requestBody = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
			
			System.out.println(requestBody);
			
			//De-serialization
			
			Booking bookingDetails = objectMapper.readValue(requestBody, Booking.class);
			
			System.out.println(bookingDetails.getFirstname());
			
			System.out.println(bookingDetails.getTotalprice());
			
			System.out.println(bookingDetails.getBookingdates().getCheckin());
			
			System.out.println(bookingDetails.getBookingdates().getCheckout());
			
			//POST API Request
			
			Response response =
			
			RestAssured
			  .given()
			     .contentType(ContentType.JSON)
			     .body(requestBody)
			     .baseUri("https://restful-booker.herokuapp.com/booking") 
			  .when()
			     .post()
			  .then()
			     .assertThat()
			     .statusCode(200)
			  .extract()
			     .response()
			     ;
			//get the bookingid
			int bookingId = response.path("bookingid");
			
			System.out.println(bookingId);
			
			//get the response using get method 
		
			RestAssured
			    .given()
			      .contentType(ContentType.JSON)
			      .baseUri("https://restful-booker.herokuapp.com/booking")
			   .when()
			      .get("/{bookingId}", bookingId)
			   .then()
			      .assertThat()
			      .statusCode(200)
			      ;
			
		}
		catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
}
