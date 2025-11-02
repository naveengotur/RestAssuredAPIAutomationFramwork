package com.restassured_test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.restassured_Listeners.RestAssuredListener;
import com.restassured_utils.BaseTest;
import com.restassured_utils.FileNameConstants;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.minidev.json.JSONArray;

@Epic("Epic-01")
@Feature("Create update Delete booking")

public class Allure_Report_Generation_CH7 extends BaseTest {

	private static final Logger logger =LogManager.getLogger(Allure_Report_Generation_CH7.class) ;
	
	@Story("story 1")
	@Test(description="end to end api testing")
	@Description("End to End Testing")
	@Severity(SeverityLevel.CRITICAL)
	public void e2eAPIRequest() {
		
		logger.info("e2eAPIRequest test execution started..");

		try {
			String postAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_API_REQUEST_BODY),"UTF-8");
		
			String tokenAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.TOKEN_API_REQUEST_BODY),"UTF-8");
			
			String putAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PUT_API_REQUEST_BODY),"UTF-8");
				
			String patchAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PATCH_API_REQUEST_BODY),"UTF-8");
			
			
			//POST API Call
			Response response =
			RestAssured
			    .given().filter(new AllureRestAssured())
			       .filter(new RestAssuredListener())
			       .contentType(ContentType.JSON)
			       .body(postAPIRequestBody)
			       .baseUri("https://restful-booker.herokuapp.com/booking")
			    .when()
			       .post()
			    .then()
			       .assertThat()
			       .statusCode(200)
			    .extract()
			       .response()
			       
			    ;
			System.out.println("postAPIRequestBody "+postAPIRequestBody);
			
			//Evaluate the response value 
			
			JSONArray jsonArray= JsonPath.read(response.body().asString(),"$.booking..firstname");
			String firstName = (String) jsonArray.get(0);
			
			Assert.assertEquals(firstName, "Testers");
			
			
			int bookingId = JsonPath.read(response.body().asString(),"$.bookingid");
			System.out.println("bookingId "+bookingId);
			
			//GET API call
			RestAssured
			    .given().filter(new AllureRestAssured())
			       .filter(new RestAssuredListener())
			       .contentType(ContentType.JSON)
			       .baseUri("https://restful-booker.herokuapp.com/booking")
			    .when()
			       .get("/{bookingId}",bookingId)
			    .then()
			       .assertThat()
			       .statusCode(200)
			       ;
			
			//token generation
			Response tokenAPIResponse =
			RestAssured
			      .given().filter(new AllureRestAssured())
			          .filter(new RestAssuredListener())
			          .contentType(ContentType.JSON)
			          .body(tokenAPIRequestBody)
			          .baseUri("https://restful-booker.herokuapp.com/auth")
			      .when()
			          .post()
			      .then()
			          .assertThat()
			          .statusCode(200)
			      .extract()
			          .response()
			      ;
			System.out.println("tokenAPIRequestBody "+tokenAPIRequestBody);


			String token = JsonPath.read(tokenAPIResponse.body().asString(),"$.token");
			System.out.println("token "+token);
			
			//PUT API call
		
			RestAssured
			  .given().filter(new AllureRestAssured())
			    .filter(new RestAssuredListener())
			    .contentType(ContentType.JSON)
			    .body(putAPIRequestBody)
			    .header("Cookie","token="+token)
			    .baseUri("https://restful-booker.herokuapp.com/booking")
			 .when()
			    .put("/{bookingId}",bookingId)
			 .then() 
			    .assertThat()
			    .statusCode(200)
			    .body("firstname", Matchers.equalTo("Specflow"))
			    .body("lastname", Matchers.equalTo("Selenium C#"))
			;
			System.out.println("putAPIRequestBody"+putAPIRequestBody);
			
			//PATCH API call
			RestAssured
			   .given().filter(new AllureRestAssured())
			      .filter(new RestAssuredListener())
			      .contentType(ContentType.JSON)
			      .body(patchAPIRequestBody)
			      .header("Cookie","token="+token)
			      .baseUri("https://restful-booker.herokuapp.com/booking")
			  .when()
			     .patch("/{bookingId}",bookingId)
			  .then()
			     .assertThat()
			     .statusCode(200)
			     .body("firstname",Matchers.equalTo("API Testing"))
			      ;
			System.out.println("patchAPIRequestBody "+patchAPIRequestBody);
			
			//DELETE API call
			RestAssured
			   .given().filter(new AllureRestAssured())
			      .filter(new RestAssuredListener())
			      .contentType(ContentType.JSON)
			      .header("Cookie","token="+token)
			      .baseUri("https://restful-booker.herokuapp.com/booking")
			  .when()
			     .delete("/{bookingId}",bookingId)
			  .then()
			     .assertThat()
			     .statusCode(201)
			     
			     ;
			System.out.println("Delete ID "+bookingId);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		logger.info("e2eAPIRequest test execution Ended..");

		
	}

	
}
