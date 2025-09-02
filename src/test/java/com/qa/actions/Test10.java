package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test10 {

	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://www.flipkart.com");
		
		//4. wait statement
		Thread.sleep(10000);
		
		//5.move mouse to specific element(in this example :Fashion)
		WebElement e=driver.findElement(By.xpath("//span[text()='Fashion']"));
		Actions act=new Actions(driver); // create an object to Actions class
		act.moveToElement(e).build().perform(); // move the mouse to Fashion menu
	}
}
		
		

		










