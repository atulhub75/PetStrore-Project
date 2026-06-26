package com.qa.petclinic.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

private WebDriver driver;
	
	public  HomePage(WebDriver driver) {
		this.driver=driver;	
		}
	
	
	private By image=By.xpath("//img[@class='img-responsive']");
	private By veterinarians=By.xpath("//span[normalize-space()='Veterinarians']");
	private By findOwnersBtn=By.xpath("//a[@title='find owners']");


	public boolean isImageDisplay() {
		return driver.findElement(image).isDisplayed();
	}
	
	public void clickVeterinariansButton() {
		driver.findElement(veterinarians).click();
	}
	
	public void clickFindOwnersButton() {
		driver.findElement(findOwnersBtn).click();
	}
	
}
