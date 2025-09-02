package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test43 {

	public static void main(String[] args) throws Exception{
		// 1. Launch the chrome browser
		RemoteWebDriver driver= new ChromeDriver();
		
		//2.Maximize the browser window
		    driver.manage().window().maximize();
		
		//3.Enter the url in the browser
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_input_attributes_value");
		
		//4. wait for 10 seconds
		  Thread.sleep(10000);
		
		//5. switch to frame by using WebElement of the frame
		  WebElement e=driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
			driver.switchTo().frame(e);
		 
		
		//6. clear the existing value  in First name field.
		  driver.findElement(By.xpath("//input[@id='fname']")).clear();
		
         //7. wait for 5 sec
		  Thread.sleep(5000);
		  
		//8. Enter the First name field  value as Testing
			driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("Testing");
			
		
		    
		
		

	}

}
