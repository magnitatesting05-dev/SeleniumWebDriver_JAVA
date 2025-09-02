package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test23 {

	public static void main(String[] args) throws Exception{
		
		// 1. to launch the browser
		
		RemoteWebDriver driver= new ChromeDriver();

		
		// 2. Enter the url of the browser
		
		driver.get("https://www.flipkart.com");
		
		// 3. wait for 5 sec
		
		Thread.sleep(5000);
		
		// 4. to get the window id of the current browser/ tab
		
		String x=driver.getWindowHandle();
		System.out.println (x);
	}

}
