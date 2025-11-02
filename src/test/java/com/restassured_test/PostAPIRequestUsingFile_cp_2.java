package com.restassured_test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.Test;

import com.restassured_utils.FileNameConstants;

public class PostAPIRequestUsingFile_cp_2 {

	@Test
	public void postAPIRequest() {

		try {
			String postAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_API_REQUEST_BODY),"UTF-8");
		
			System.out.println(postAPIRequestBody);
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
