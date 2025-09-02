package com.qa.codebypassing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test5 {

	public static void main(String[] args) throws Exception {
		
		ChromeOptions co = new ChromeOptions();
		String[] s=new String[] {"enable-automation"};
		co.setExperimentalOption("excludeSwitches", s);
		
		// 1. Launch the browser
		RemoteWebDriver  driver= new ChromeDriver(co);
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3.Enter the url 
		driver.get("https://www.facebook.com");
		
		//4. wait for 10 sec
		Thread.sleep(10000);
	}
}
		
		

		
		
		
			


