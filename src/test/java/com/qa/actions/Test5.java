package com.qa.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test5 {

	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://jqueryui.com/droppable/");

		//4. wait statment
		Thread.sleep(10000);

		//5. switch to frame
		driver.switchTo().frame(0);

		//6. drag and drop an element
		WebElement e1=driver.findElement(By.xpath("// div[@id='draggable']"));
		WebElement e2= driver.findElement(By.xpath("//div[@id='droppable']"));
		Actions act=new Actions(driver); // create Actions class object
		act.dragAndDrop(e1, e2).build().perform();// Drag and drop an element to target element
		
	}
}








