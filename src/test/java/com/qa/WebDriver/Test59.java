package com.qa.WebDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test59 {

	public static void main(String[] args) throws InterruptedException {
		
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2.maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url
		driver.get("https://www.gmail.com");
		
		//4..wait for 10 sec
		Thread.sleep(10000);// browser will take time to convert source code to colourful page.
		
		
		
		
		
	}

}