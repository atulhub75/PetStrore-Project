package com.qa.petclinic.tests;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.petclinic.base.BaseTest;
import com.qa.petclinic.pages.AddOwnersPage;
import com.qa.petclinic.pages.FindOwnersPage;
import com.qa.petclinic.pages.HomePage;
import com.qa.petclinic.pages.OwnerDetailPage;

public class Task_5_ValidateOwnerAndPetDetail extends BaseTest {

	public HomePage homepage;
	public FindOwnersPage findOwnersPage;
	public AddOwnersPage addOwnersPage;
	public OwnerDetailPage ownerDetailPage;
	
	@DataProvider
	public Object[] [] getOwnerData(){
		return new Object[][] {
			{"atul14", "test14","pune India","pune","9010283908","towcy","10/05/2025","dog"}
			
		};
	}
	
	@Test(dataProvider="getOwnerData")
	public void validateOwnerAndPetDetailTest(String fname,String lname,String address,String city,String telephone,String pname,String bdate,String ptype) throws InterruptedException {
		
		homepage=new HomePage(driver);
		homepage.clickFindOwnersButton();
		findOwnersPage= new FindOwnersPage(driver);
		findOwnersPage.clickAddOwners();
		addOwnersPage=new AddOwnersPage(driver);
		addOwnersPage.createNewOwner(fname, lname, address, city, telephone);
		addOwnersPage.clickAddpetBtn();
		addOwnersPage.addPetDetail(pname, bdate, ptype);
		ownerDetailPage= new OwnerDetailPage(driver);
			List<String> ownerAndPetDetail=ownerDetailPage.getDetailOfOwnerAndPet();
			
			String formattedDate = bdate.substring(6, 10) + "-" +
                    bdate.substring(0, 2) + "-" +
                    bdate.substring(3, 5);
			
			List<String> expectedData = Arrays.asList(
			        fname+" "+lname,address,city,
			        telephone,pname,formattedDate,ptype);
			
			Assert.assertEquals(ownerAndPetDetail, expectedData);
	
	}
}
