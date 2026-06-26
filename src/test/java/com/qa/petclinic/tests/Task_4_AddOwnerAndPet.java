package com.qa.petclinic.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.petclinic.base.BaseTest;
import com.qa.petclinic.pages.AddOwnersPage;
import com.qa.petclinic.pages.FindOwnersPage;
import com.qa.petclinic.pages.HomePage;

public class Task_4_AddOwnerAndPet extends BaseTest{
	public HomePage homepage;
	public FindOwnersPage findOwnersPage;
	public AddOwnersPage addOwnersPage;
	
	
	@DataProvider
	public Object[] [] getOwnerData(){
		return new Object[][] {
			{"atul6", "test6","pune India","pune","9010283908","tomy","10/05/2025","dog"},
			{"atul", "test5","pune India","pune","9010283908","tomy","10/05/2025","dog"}
			
		};
	}
	
	@Test(dataProvider="getOwnerData")
	public void addOwnerAndPetTest(String fname,String lname,String address,String city,String telephone,String pname,String bdate,String ptype) throws InterruptedException {
		
			homepage=new HomePage(driver);
			homepage.clickFindOwnersButton();
			findOwnersPage= new FindOwnersPage(driver);
			findOwnersPage.clickAddOwners();
			addOwnersPage=new AddOwnersPage(driver);
			addOwnersPage.createNewOwner(fname, lname, address, city, telephone);
			addOwnersPage.clickAddpetBtn();
			addOwnersPage.addPetDetail(pname, bdate, ptype);
			boolean success=addOwnersPage.isMessageDisplay();
			Assert.assertTrue(success);
	
	}

}
