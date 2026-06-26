package com.qa.petclinic.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.petclinic.base.BaseTest;
import com.qa.petclinic.constants.AppConstants;
import com.qa.petclinic.pages.HomePage;
import com.qa.petclinic.pages.VeterinariansPage;

public class Task_2_FindVeterinarians extends BaseTest {
	
	public HomePage homepage;
	public VeterinariansPage  Veterinarianspage;

	@Test
	public void findVeterinariansTest() throws InterruptedException {
		homepage=new HomePage(driver);
		homepage.clickVeterinariansButton();
		Veterinarianspage=new VeterinariansPage(driver);
		List<String> veterinariansList=Veterinarianspage.getVeterianList();
		
		//Assert.assertEquals(veterinariansList, AppConstants.VETERINARIANS_LIST);
	}

}
