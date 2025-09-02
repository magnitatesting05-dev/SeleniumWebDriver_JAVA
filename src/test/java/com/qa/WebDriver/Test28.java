package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test28 {

	public static void main(String[] args) throws Exception {
		
		// step1 : Launch the browser
		RemoteWebDriver driver= new ChromeDriver();
		
		//2. Enter the url in the browser
		driver.get("https://www.facebook.com");
		
		//3. maximize the window
		driver.manage().window().maximize();
		
		//4 . wait for 5 sec
		Thread.sleep(5000);
		
		//way2
		
		// 5. locate the email address element in the page source as per given page source and operate element
		driver.findElement(By.id("email")).sendKeys("pavanialampalli83@gmail.com");
		
	

	}

}
