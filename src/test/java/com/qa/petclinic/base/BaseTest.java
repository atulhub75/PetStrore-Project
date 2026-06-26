package com.qa.petclinic.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseTest {

protected WebDriver driver;
	
	@BeforeTest
	public  void Setup() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-cookies");
		
		driver =new ChromeDriver(options); 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("http://localhost:8080/");
	}
	
	@AfterTest
	public void tearDown() {
		driver.close();
		}
}
