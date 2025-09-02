package com.qa.codebypassing;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test3 {

	public static void main(String[] args) throws Exception {
		
		//1.Launch the Chrome Browser
		RemoteWebDriver driver= new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url 
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		
		//4.wait for 10 seconds
		Thread.sleep(10000);
		
		

	}

}
