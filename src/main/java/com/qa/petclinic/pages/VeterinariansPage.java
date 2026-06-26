package com.qa.petclinic.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class VeterinariansPage {
	private WebDriver driver;
	
	public VeterinariansPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By veterinList=By.xpath("//tbody/tr/td[1]");
	private By nextBtn=By.xpath("//span/a[@title='Next']");

	//span/a[@title='Next']
	
	public List<String> getVeterianList() throws InterruptedException {
		List<String> VeternValList = new ArrayList<String>();
		
		for(int page=1;page<=2;page++) {
			if(page>0) {
		List<WebElement> vetList=driver.findElements(veterinList);

		for(WebElement ele:vetList) {
			
			String eleText=ele.getText();
			System.out.println(eleText);
			VeternValList.add(eleText);
			
		}
		 if (page < 2) {

             WebElement nextButton =  driver.findElement(nextBtn);
             nextButton.click();

             Thread.sleep(2000);
         }
			}
			
		}
		return VeternValList;
		
	}
	
	

}
