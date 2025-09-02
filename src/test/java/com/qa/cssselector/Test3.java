package com.qa.cssselector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test3 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.facebook.com");

		//4. Thread.sleep(25000);

		//5. Locate  email address or phone no by using cssselector() expression.
		long startTime=System.currentTimeMillis();
		WebElement e=driver.findElement(By.cssSelector("input[id='email']"));
		long endTime=System.currentTimeMillis();
		long Time= endTime-startTime;
		System.out.println("Time taken to locate email address field by using cssselector expression  : "+ Time +" milliseconds");
		Thread.sleep(5000);


		//6. locate email address by using xpath expression
		long startTime1=System.currentTimeMillis();
		WebElement e1=driver.findElement(By.xpath("//input[@id='email']"));
		long endTime1=System.currentTimeMillis();
		long Time1= endTime1-startTime1;
		System.out.println("Time taken to locate email address field by using xpath Expression : "+ Time1 +" milliseconds");
	}
}
 
// This program illustrates that cssselector()  is faster than xpath expression



