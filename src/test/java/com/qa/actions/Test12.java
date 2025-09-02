package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test12{
	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");

		//4. wait statement
		Thread.sleep(10000);

		//5. move mouse to specific element
		WebElement e=driver.findElement(By.xpath("//li[text()='D']")); // locate the element
		Actions act = new Actions(driver); // create the obj of Actions class
		act.clickAndHold(e).build().perform(); // click on D element and hold it
		act.moveByOffset(400,0).build().perform(); // move D element to right side by 400 pixles
		Thread.sleep(10000);
		act.release().build().perform(); // release D element
	}
}
