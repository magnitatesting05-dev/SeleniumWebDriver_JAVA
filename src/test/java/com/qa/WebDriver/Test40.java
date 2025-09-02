package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.RemoteWebElement;

public class Test40 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url in the browser
		driver.get("https://www.facebook.com");
		
		//4.wait for 5 sec
		Thread.sleep(5000);
		
		//5..Enter email address in email text field
	     WebElement e = driver.findElement(By.xpath("// input[ @id='email']"));
	     e.sendKeys("abcd");
		 Thread.sleep(5000);
		
		// 6. clear the text
		  e.clear();
		  Thread.sleep(5000);
		  
		  //7.enter data in email text field
		  e.sendKeys("9849435783");
		  
		
		
		


	}

}
