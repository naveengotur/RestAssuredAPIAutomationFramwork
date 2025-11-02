package com.restassured_test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.restassured_pojos.Booking;
import com.restassured_pojos.BookingDates;
import com.restassured_utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class PostAPIRequestUsingPojos2_cp_3 {

	@Test
	public void postAPIRequest() {
		
		try {
			
			//JSON SCHEMA Validation
				
			String jsonSchema = FileUtils.readFileToString(new File(FileNameConstants.JSON_SCHEMA),"UTF-8");
				
			
						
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
			
			System.out.println(jsonSchema);
			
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
			      .body(JsonSchemaValidator.matchesJsonSchema(jsonSchema))
			      
			      ;
			
					
		}
		catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
