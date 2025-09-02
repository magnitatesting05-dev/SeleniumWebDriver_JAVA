package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test33 {

	public static void main(String[] args) throws Exception {
		// launch the browser 
		RemoteWebDriver driver= new ChromeDriver();
		// enter the url in the browser
		driver.get("https://www.facebook.com");
		// maximize the window
		driver.manage().window().maximize();
		//wait for5 sec
		Thread.sleep(5000);
		//locate the element in the page source as per given locator(negative testcase)
		WebElement e= driver.findElement(By.id("mail"));
		// operate the element
		e.sendKeys("pavanialampalli83@gmail.com");
				
		

	}

}
