package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test14 {

	public static void main(String[] args) throws Exception {
		
		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		
		//4.Enter the url by using navigate.to() method in a browser
		driver.navigate().to("https://www.gmail.com");
			Thread.sleep(10000);
			
			//5. Enter the url by using window.location in javascript
			driver.executeScript("window.location='https://www.google.co.in';");
			Thread.sleep(10000);
			
			//6. clear the browser history by using javascriptexecutor
			driver.executeScript("history.go(0);"); // 0(zero) indicates forcibly deleting the browser history
			
			//7. delete all the cookies in the browser
			driver.manage().deleteAllCookies();
	}
}
			
		
			
		
		
		
		
	

		
		