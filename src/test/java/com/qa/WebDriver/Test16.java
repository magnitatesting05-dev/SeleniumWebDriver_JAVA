package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test16 {

	public static void main(String[] args) {
		
		// 1. Launch the Chrome Browser
		
		RemoteWebDriver driver =new ChromeDriver();
		
		//2. Enter the URL in the browser.
		
		driver.get("https://www.facebook.com");
		
		

	}

}
