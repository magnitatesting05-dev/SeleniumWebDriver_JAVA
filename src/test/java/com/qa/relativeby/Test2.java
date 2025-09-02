package com.qa.relativeby;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.locators.RelativeLocator.RelativeBy;

public class Test2 {

	public static void main(String[] args) throws Exception {
	
		// 1.Launch the browser
		RemoteWebDriver driver = new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. Ener the url
		driver.get("https://www.facebook.com");
		
		//4. Wait statement
		Thread.sleep(10000);
		
		//5. Fill the Email or address field by using relative locator
		
		//5.1 create an object of RelativeBy class by using RelativeLocator.with() method
		 RelativeBy rb= RelativeLocator.with(By.id("email"));  // locate target element
		  WebElement e= driver.findElement(rb.above(By.xpath("// input[@type='password']")));
		  e.sendKeys("Testing");
	}
}
		 
		
		
	     
	

		


