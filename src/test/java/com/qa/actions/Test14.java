package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test14{
	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://www.w3schools.com/css/css_tooltip.asp");

		//4. wait statement
		Thread.sleep(10000);
		
		//5. way 1: //Tootltip as child element to target element
		WebElement e= driver.findElement(By.xpath("//div[contains(text(),'Top')]"));
		
		//6.create an Object to Actions class
		Actions act=new Actions(driver);
		act.clickAndHold(e).build().perform();
		Thread.sleep(2000);
		String TooltipAsChild= e.findElement(By.xpath("child::span")).getText();
		System.out.println(TooltipAsChild);
		Thread.sleep(2000);
		
		//7.Release control from mouse
		act.release(e).build().perform();
		
	}
	
}
	
		
		

		

