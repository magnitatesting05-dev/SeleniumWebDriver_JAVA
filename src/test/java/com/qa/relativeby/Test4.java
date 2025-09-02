package com.qa.relativeby;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.locators.RelativeLocator.RelativeBy;

public class Test4 {

	public static void main(String[] args) throws Exception {
	
		// 1.Launch the browser
		RemoteWebDriver driver = new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. Ener the url
		driver.get("https://www.google.co.in");
		
		//4. Wait statement
		Thread.sleep(25000);
		
		WebElement nearestElement =driver.findElement(By.xpath("(//*[name()='svg'])[6]"));
		
		//5. Fill  search field by using relative locator
		  RelativeBy rb= RelativeLocator.with(By.name("q")); // locate target element
		driver.findElement(rb.near(nearestElement)).sendKeys("Testing");
	}
}
	
		       
		
		

		 
		
		
	     
	

		


