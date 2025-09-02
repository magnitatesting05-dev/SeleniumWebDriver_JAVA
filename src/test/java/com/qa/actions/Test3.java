package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test3 {

	public static void main(String[] args) throws Exception {
	
		//1. Launch the browser
		  RemoteWebDriver driver= new ChromeDriver();
		  
		//2. Maximize the window
		  driver.manage().window().maximize();
		  
		//3. Enter the url in the browser
		  driver.get("https://www.flipkart.com");
		  
		//4. wait statment
		  Thread.sleep(10000);
		  
		  //5. contextClick on the mobiles
		  WebElement  e= driver.findElement(By.xpath("//span[text()='Mobiles']"));
		  
		  //6. create an object of Actions class
		  Actions act=new Actions(driver); // create an object to Actions class.
		  act.contextClick(e).build().perform(); // double clcik on the Mobiles
		  
	}
}
		  
		  
		  
		  
		
