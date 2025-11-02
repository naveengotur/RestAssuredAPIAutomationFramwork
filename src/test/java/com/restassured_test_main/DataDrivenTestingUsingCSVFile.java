package com.restassured_test_main;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.CSVReader;
import com.restassured_Listeners.RestAssuredListener;
import com.restassured_pojos.Booking;
import com.restassured_pojos.BookingDates;
import com.restassured_utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DataDrivenTestingUsingCSVFile {
  
	@Test(dataProvider="CSVTestData")
  public void DataDrivenTesting(Map<String,String> testData) {
  
		System.out.println(testData.get("firstname"));
		
		//JSON SCHEMA Validation
		
		int totalprice = Integer.parseInt(testData.get("totalprice"));
		
				try {
					BookingDates bookingDates= new BookingDates("2025-10-02","2025-10-03");
					
					Booking booking = new Booking(testData.get("firstname"),testData.get("lastname"), "breakfast",totalprice,true,bookingDates);
						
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
				} catch (JsonProcessingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
  }
  
  @DataProvider(name="CSVTestData")
  public Object[][] getTestData()
  {
	  Object[][] objArray=null;
	  Map<String,String> map = null; //store every row value in key and value
	  List<Map<String,String>> testDataList=null;
	  
	  try {
		CSVReader csvReader = new CSVReader(new FileReader(FileNameConstants.CSV_TEST_DATA));
	
		testDataList = new ArrayList<Map<String,String>>();
		
		String[] line =null;
		
		int count =0;
		
		while((line=csvReader.readNext())!=null)
		{
			if(count == 0) {
				count++;
				continue;
			}
			map = new TreeMap<String,String>(String.CASE_INSENSITIVE_ORDER);
			
			map.put("firstname", line[0]);
			map.put("lastname", line[1]);
			map.put("totalprice", line[2]);
			
			testDataList.add(map);
		}
		
		objArray = new Object[(testDataList.size())][1];
	  
		for(int i=0; i<testDataList.size(); i++)
		{
			objArray[i][0]= testDataList.get(i);
			
		}
		
	  }
	  catch (Exception e) {
		e.printStackTrace();
	}
	  
	  return objArray;
  }
  
}
