package com.qa.petclinic.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.petclinic.base.BaseTest;
import com.qa.petclinic.pages.HomePage;

public class Task_1_VerifyImage extends BaseTest{
	
	public HomePage homepage;
	
	@Test
	public void verifyImageTest() {
		homepage=new HomePage(driver);
		boolean image=homepage.isImageDisplay();
		Assert.assertTrue(image);
	}

}
