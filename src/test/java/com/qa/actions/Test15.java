package com.qa.actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test15{
	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser
		driver.get("https://www.w3schools.com/css/css_tooltip.asp");

		//4. Create an obj of Actions class and use of pause() method
		Actions act=new Actions(driver);
		act.pause(Duration.ofSeconds(10));

		//5. way 1: //Tootltip as child element to target element
		WebElement e= driver.findElement(By.xpath("//div[contains(text(),'Top')]"));

		//6.Use of pause() method instead of Thread() in Java
		act.clickAndHold(e).build().perform();
		act.pause(Duration.ofSeconds(2));
		String TooltipAsChild= e.findElement(By.xpath("child::span")).getText();
		System.out.println(TooltipAsChild);
		act.pause(Duration.ofSeconds(2)).build().perform();

		//7.Release control from mouse
		act.release(e).build().perform();

	}

}






