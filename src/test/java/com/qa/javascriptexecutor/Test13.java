package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test13 {

	public static void main(String[] args) throws Exception {
		
		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url
		driver.get("https://www.facebook.com");
		
		//4. Wait statement
		Thread.sleep(10000);
		
		// 5.create an own alert box by using java script executor
		 driver.executeScript("window.alert('Hi, How are you?');");
		 Thread.sleep(10000);
		 
		 //6. click on ok button on alert box
		 driver.switchTo().alert().accept();
	}
}
		
		