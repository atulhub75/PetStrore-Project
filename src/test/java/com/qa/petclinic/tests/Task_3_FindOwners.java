package com.qa.petclinic.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.petclinic.base.BaseTest;
import com.qa.petclinic.constants.AppConstants;
import com.qa.petclinic.pages.FindOwnersPage;
import com.qa.petclinic.pages.HomePage;

public class Task_3_FindOwners extends BaseTest{

	public HomePage homepage;
	public FindOwnersPage findOwnersPage;

	@Test
	public void getAllOwnersTest() throws InterruptedException {
		homepage=new HomePage(driver);
		homepage.clickFindOwnersButton();
		findOwnersPage= new FindOwnersPage(driver);
		findOwnersPage.clickFindOwners();
		
			List<String> actualListOwners=findOwnersPage.getAllOwners();
			Assert.assertEquals(actualListOwners, AppConstants.OWNERS_LIST);
			
		
	}
	
}
