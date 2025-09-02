package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test7 {

	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://jqueryui.com/slider/");

		//4. wait statment
		Thread.sleep(10000);

		//5. switch to frame
		driver.switchTo().frame(0);

		//6. move bubble from left to right(x is +ve and y is 0 horizontal slider)
		  WebElement e= driver.findElement(By.xpath("//div[@id='slider']/span"));
		  Actions act= new Actions(driver);
		  act.dragAndDropBy(e, 400,0).build().perform();// drag and drop the bubble to right side by 400 pixels
		  Thread.sleep(10000);
		  
		  // 7.move bubble from right to left( x is _ve  and y is 0)
		  act.dragAndDropBy(e, -400,0).build().perform(); // drag and  drop the bubble to left side by 400 pixels
		  
	}
}








