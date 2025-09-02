package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test39 {

	public static void main(String[] args) {
		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url in the browser
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		// In this test script we gave admin , admin as username and pwd in url itself
				
		
	

		
	

	}

}
