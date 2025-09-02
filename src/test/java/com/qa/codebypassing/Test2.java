package com.qa.codebypassing;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test2 {

	public static void main(String[] args) throws Exception {
		
		//Disable the web push notifications in ChromeBrowser
		ChromeOptions co= new ChromeOptions();
		co.addArguments("--disable-notifications");
		
		
		
		//1.Launch the Chrome Browser
		RemoteWebDriver driver= new ChromeDriver(co);
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url 
		driver.get("https://www.goibibo.com");
		
		//4.wait for 10 seconds
		Thread.sleep(10000);
		
		

	}

}
