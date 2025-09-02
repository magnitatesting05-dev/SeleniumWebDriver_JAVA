package com.qa.WebDriver;
import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test19 {

	public static void main(String[] args) throws Exception {
		
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. enter the url in a browser
		driver.get("https://www.flipkart.com");
		
		// 3.wait for 5 seconds
		Thread.sleep(5000);
		
		// 4. Enter on Mobiles
		driver.findElement(By.xpath("//span[text()='Mobiles']")).click();
	   Thread.sleep(5000);
	   
	   // 5. Get the currenturl in a browser
	   
	  String x= driver.getCurrentUrl();
	  System.out.println(x);
	  
	  
		
				
		
		

	}

}
