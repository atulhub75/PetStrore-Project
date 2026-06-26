package com.qa.petclinic.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.petclinic.utils.ElementUtil;

public class OwnerDetailPage {

	private WebDriver driver;
	private ElementUtil eleUtil;

	public OwnerDetailPage(WebDriver driver) {
		this.driver=driver;
		eleUtil= new ElementUtil(driver);
	}
	
	private By ownerDetail=By.xpath("//h2[text()='Owner Information']/following::table[1]//tbody/tr/td[1]");
	private By petDetail=By.xpath("//h2[text()='Pets and Visits']/following::table//tbody/tr/td/dl/dd");
	
	public List<String> getDetailOfOwnerAndPet() throws InterruptedException {
		
		List<WebElement> owDetail=driver.findElements(ownerDetail);
		List<String> VownerDetailList = new ArrayList<String>();
		for(WebElement ele:owDetail) {
			String value=ele.getText();
			System.out.println(value);
			VownerDetailList.add(value);
			
		}
		
		List<WebElement> ptDetail=driver.findElements(petDetail);
		for(WebElement ele:ptDetail) {
			String value1=ele.getText();
			System.out.println(value1);
			VownerDetailList.add(value1);
		}
		
		Thread.sleep(3000);
		return VownerDetailList;
		
		
	}

	
}
