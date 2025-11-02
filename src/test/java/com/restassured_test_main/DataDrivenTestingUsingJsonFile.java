package com.restassured_test_main;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.restassured_Listeners.RestAssuredListener;
import com.restassured_pojos.Booking;
import com.restassured_pojos.BookingDates;
import com.restassured_utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.minidev.json.JSONArray;

public class DataDrivenTestingUsingJsonFile {
  @Test(dataProvider="getTestData")
  public void DataDrivenTestingUsingJson(LinkedHashMap<String,String> testData) throws JsonProcessingException {
	   //JSON SCHEMA Validation
						
		BookingDates bookingDates= new BookingDates("2025-10-02","2025-10-03");
		
		Booking booking = new Booking(testData.get("firstname"),testData.get("lastname"), "breakfast",1000,true,bookingDates);
			
		//serialization
		ObjectMapper objectMapper = new ObjectMapper();
		
		String requestBody = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
		
		System.out.println(requestBody);
		
		
		//POST API Request
		
		Response response =
		
		RestAssured
		  .given().filter(new RestAssuredListener())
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
	  
  }
  
  @DataProvider(name="getTestData")
  public Object[] getTestDataUsingJson()
  {
	  Object[] obj=null;
	  
	  try {
		
		  String jsonTestData = FileUtils.readFileToString(new File(FileNameConstants.JSON_TEST_DATA),"UTF-8");
		  
		  JSONArray jsonArray = JsonPath.read(jsonTestData, "$");
		  
		  obj = new Object[jsonArray.size()];
		  
		  for(int i=0; i<jsonArray.size(); i++)
		  {
			  obj[i]= jsonArray.get(i);
		  }
		  
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  
	  return obj;
  } 
  
}
