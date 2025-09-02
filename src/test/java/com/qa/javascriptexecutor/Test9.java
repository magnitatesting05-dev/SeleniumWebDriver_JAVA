package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test9 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.facebook.com");

		//4. Wait statement
		Thread.sleep(10000);

		//5.Enter the url by using navigate.to 
		driver.navigate().to("https://www.gmail.com");
		Thread.sleep(10000);
		
		//6. Enter the url by using window.location in javascriptexecutor
		driver.executeScript("window.location ='https://www.google.co.in'; ");
	}
}
	
		




























