package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test13{
	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://www.w3schools.com/css/css_tooltip.asp");

		//4. wait statement
		Thread.sleep(10000);
		
		//5. way 1: //Tootltip as title attribute to target element
		WebElement e= driver.findElement(By.linkText("SQL"));
		   String  Tooltip= e.getAttribute("title");
		   System.out.println(Tooltip);
		   
	}
}
	
		
		

		

