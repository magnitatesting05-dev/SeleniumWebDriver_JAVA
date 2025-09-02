package com.qa.codebypassing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test6 {

	public static void main(String[] args) throws Exception {
		
		// Launch the chrome browser in headless mode
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--headless"); // native command as argument		
		RemoteWebDriver  driver= new ChromeDriver(co);			
		driver.manage().window().maximize();
		Thread.sleep(10000);
		driver.get("https://www.facebook.com");	
		Thread.sleep(5000);
		String x=driver.getTitle();
		System.out.println("Title of the facebook page : "  +x);
		
		
	}
}
		
		

		
		
		
			


