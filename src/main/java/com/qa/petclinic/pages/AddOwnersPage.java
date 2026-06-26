package com.qa.petclinic.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.petclinic.utils.ElementUtil;


public class AddOwnersPage {

	private WebDriver driver;
	private ElementUtil eleUtil;

	public AddOwnersPage(WebDriver driver) {
		this.driver=driver;
		eleUtil= new ElementUtil(driver);
	}
	
	private By firstname=By.xpath("//input[@id='firstName']");
	private By lastname=By.xpath("//input[@id='lastName']");
	private By address=By.xpath("//input[@id='address']");
	private By city=By.xpath("//input[@id='city']");
	private By telephone=By.xpath("//input[@id='telephone']");
	private By addOwnerBtn=By.xpath("//button[normalize-space()='Add Owner']");
	private By addPetBtn=By.xpath("//a[normalize-space()='Add New Pet']");
	
	private By petname=By.xpath("//input[@id='name']");
	private By date=By.xpath("//input[@id='birthDate']");
	private By type=By.xpath("//select[@id='type']");
	private By addBtn=By.xpath("//button[normalize-space()='Add Pet']");
	private By successmsg=By.xpath("//div[@id='success-message']");



	
	
	public void createNewOwner(String fname,String lname, String Address,String City,String Telephone) throws InterruptedException {
		driver.findElement(firstname).sendKeys(fname);
		driver.findElement(lastname).sendKeys(lname);
		driver.findElement(address).sendKeys(Address);
		driver.findElement(city).sendKeys(City);
		driver.findElement(telephone).sendKeys(Telephone);
		eleUtil.waitForElementPresence(addOwnerBtn, 10);
		eleUtil.scrollIntoView(driver.findElement(addOwnerBtn));
		eleUtil.clickElementByJS(driver.findElement(addOwnerBtn));
		//driver.findElement(addOwnerBtn).click();

	}
	
	public void clickAddpetBtn() throws InterruptedException {
		eleUtil.waitForElementVisible(addPetBtn, 10);
		driver.findElement(addPetBtn).click();
		Thread.sleep(5000);
	}
	
	public void addPetDetail(String name,String Bdate,String petvalue) {
		driver.findElement(petname).sendKeys(name);
		driver.findElement(date).sendKeys(Bdate);
		eleUtil.waitForElementPresence(type, 10);
		eleUtil.doSelectByVisibleText(type, petvalue);
		eleUtil.clickElementByJS(driver.findElement(addBtn));
	}

	
	public boolean isMessageDisplay() {
		return driver.findElement(successmsg).isDisplayed();
	}
	
	
}
