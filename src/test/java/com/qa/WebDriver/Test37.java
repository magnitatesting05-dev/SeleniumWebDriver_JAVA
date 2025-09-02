package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test37 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url in the browser
		driver.get("https://www.facebook.com");
		
		//4.wait for 5 sec
		Thread.sleep(5000);
		
		//4.Enter email address in email text field[//Enter the attribute value as wrong entry]
		driver.findElement(By.xpath("// input[ @id='mail']")).sendKeys("9849435783");
		Thread.sleep(5000);
		
		//5. enter the password in password text field
		driver.findElement(By.xpath("// input [@name='pass']")).sendKeys("DummyAccount1!");
		Thread.sleep(5000);
		//6. click on login button
		driver.findElement(By.xpath("// button[@name='login']")).click();
		
		//// This throws Exception: org.openqa.selenium.NoSuchElementException is displayed in console.
				
	
		

	}

}
