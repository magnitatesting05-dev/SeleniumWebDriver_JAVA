package com.qa.dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

public class Test11 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select_multiple");

		//4. wait statement
		Thread.sleep(10000);
		driver.switchTo().frame("iframeResult");

		//5. Select Multiple items from the dropdown and dropdown developed by Select tag.
		WebElement  e= driver.findElement(By.xpath("//select[@id='cars']")); // locate the element by using x path
		Select s= new Select(e); //create a object of class 'Select' // create obj of Select class and pass on the dropdown variable argument 
		// press the control key in the keyboard
		// click on the element in the dropdown
		// release the finger from the control key

		Actions act = new  Actions(driver); // create a object of Actions class

		act.keyDown(Keys.CONTROL)
		.click(s.getOptions().get(3))
		.pause(Duration.ofSeconds(5))
		.click(s.getOptions().get(0))
		.pause(Duration.ofSeconds(5))
		.click(s.getOptions().get(1))
		.pause(Duration.ofSeconds(5))
		.keyUp(Keys.CONTROL).build().perform(); // release the key

		Thread.sleep(10000);
		s.deselectByIndex( 3) ;    // it will deselct the fourt item as per the index
		Thread.sleep(5000);
		s.deselectByVisibleText("Volvo" );    // it will deselect first by using visisble text
		Thread.sleep(5000);
		s.deselectByValue("saab"); // deselect the second itemby using attribute value in source code
		Thread.sleep(5000);
		driver.close();


	}
}






























