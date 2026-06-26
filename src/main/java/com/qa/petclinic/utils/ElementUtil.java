package com.qa.petclinic.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtil {

private WebDriver driver;
private JavascriptExecutor js;
	
	public ElementUtil(WebDriver driver) {
		this.driver=driver;
		js = (JavascriptExecutor) driver;
	}
	
	
	
	public  void doSelectByIndex(By locator, int index) {
		Select select=new Select(driver.findElement(locator));
		select.selectByIndex(index);
	}
	
	public  void doSelectByVisibleText(By locator, String visibleText) {
		Select select=new Select(driver.findElement(locator));
		select.selectByVisibleText(visibleText);
	}
	
	public  void doSelectByValue(By locator, String value) {
		Select select=new Select(driver.findElement(locator));
		select.selectByValue(value);
	}
	
	
	public  WebElement waitForElementPresence(By locator, int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
	      return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	
	public  WebElement waitForElementVisible(By locator, int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOut));
	      return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void clickElementByJS(WebElement element) {
		js.executeScript("arguments[0].click();", element);
	}
	
	public void scrollIntoView(WebElement element) throws InterruptedException {
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		Thread.sleep(3000);
	}
}
