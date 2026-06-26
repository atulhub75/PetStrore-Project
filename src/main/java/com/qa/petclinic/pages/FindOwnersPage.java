package com.qa.petclinic.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FindOwnersPage {
	private WebDriver driver;

	public FindOwnersPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By findButton=By.xpath("//button[text()='Find Owner']");
	private By addOwnerBtn=By.xpath("//a[normalize-space()='Add Owner']");
	private By nextBtn=By.xpath("//a[@title='Next']");


	
	
	
	public void clickFindOwners() {
		driver.findElement(findButton).click();
	}
	
	public List<String> getAllOwners() throws InterruptedException {
		
		List<String> allOwners = new ArrayList<String>();
		
		  for (int page = 1; page <= 2; page++) {

	            List<WebElement> elements =
	                    driver.findElements(By.xpath("//table//tr/td[1]"));

	            for (WebElement ele : elements) {
	                String allList=ele.getText();
	                System.out.print(allList+",");
	                allOwners.add(allList);
	            }

	            if (page < 2) {

	                WebElement nextButton =  driver.findElement(nextBtn);
	                nextButton.click();

	                Thread.sleep(2000);
	            }
	        }
		  return allOwners;
	}
	
	public void clickAddOwners() {
		driver.findElement(addOwnerBtn).click();
	}
}
