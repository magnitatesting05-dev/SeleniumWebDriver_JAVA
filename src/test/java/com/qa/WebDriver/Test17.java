package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test17 {

	public static void main(String[] args) throws Exception {
		
		//1. Launch the Chrome Browser
		RemoteWebDriver  driver = new ChromeDriver();
		
		// 2. Enter the url the in the browser Window
		driver.get("https://www.flipkart.com");
		
		// 3. Wait for 5 seconds
		Thread.sleep(5000);
		
		// 4. 	Close the browser
		driver.close();
		
	
		

	}

}
