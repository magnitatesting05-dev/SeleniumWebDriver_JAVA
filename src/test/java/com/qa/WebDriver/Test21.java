package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test21 {

	public static void main(String[] args) throws Exception{
		
		// 1 . Launch the browser
		RemoteWebDriver driver = new ChromeDriver();
		
		// 2. Enter the url in browser.
		driver.get("https://www.flipkart.com");
		Thread.sleep(5000);
		
		// 3. get the current page source 
	String x=driver.getPageSource();
	System.out.println(x);
	
	
		
		
		

		 
	}

}
