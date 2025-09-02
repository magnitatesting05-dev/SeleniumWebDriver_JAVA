package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test4 {

	public static void main(String[] args) throws Exception {
	
		//1. Launch the browser
		  RemoteWebDriver driver= new ChromeDriver();
		  
		//2. Maximize the window
		  driver.manage().window().maximize();
		  
		//3. Enter the url in the browser
		  driver.get("https://www.flipkart.com");
		  
		//4. wait statment
		  Thread.sleep(10000);
		  
		  //5. fill the text field with data
		  WebElement  e= driver.findElement(By.xpath("//input[@name='q']"));
		  Actions act=new Actions(driver); // create an object to Actions class.
		  act.sendKeys(e, "iphone", Keys.ENTER).build().perform(); // double clcik on the Mobiles
		  
	}
}
		  
		  
		  
		  
		
