package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test27 {

	public static void main(String[] args) throws Exception  {
		
		// 1. launch the browser
		RemoteWebDriver driver= new ChromeDriver();
		
		// 2 . Enter the url in a browser
		
		driver.get("https://www.facebook.com");
		
		
		//3.maximize the window
		driver.manage().window().maximize();
		
		//4 .wait for 5 sec
		Thread.sleep(5000);
		
	//way 1
		
		//5. locate email address element in the current page source as per given locator
		 WebElement obj=  driver.findElement(By.id("email"));
		 
		 //6. Operate the element
		 obj.sendKeys("pavanialampalli83.@gmail.com");
		 		

	}

}
