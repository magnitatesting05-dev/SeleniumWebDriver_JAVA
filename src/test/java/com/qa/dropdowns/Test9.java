package com.qa.dropdowns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

public class Test9 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select_multiple");

		//4. wait statement
		Thread.sleep(20000);
		driver.switchTo().frame("iframeResult");

		//5. Select Multiple items from the dropdown and dropdown developed by Select tag.
		WebElement  e= driver.findElement(By.xpath("//select[@id='cars']")); // locate the element by using x path
		Select s= new Select(e); //create a object of class 'Select' // create obj of Select class and pass on the dropdown variable argument 

		//press the control key in the keyboard    ------------>KeyDown() in Actions class
		// Click on element in the dropdown     ------------> click () in Actions class
		// release the finger from the control key    ------------> KeyUP() in Actions class

		Actions act= new Actions(driver); // create an obj of Actions class
		act.keyDown(Keys.CONTROL)
		.click(s.getOptions().get(3)) // select the 4 item
		.pause(Duration.ofSeconds(5))
		.click(s.getOptions().get(0))  // select the 1item
		.pause(Duration.ofSeconds(5))
		.click(s.getOptions().get(1))  // select the 2 item
		.pause(Duration.ofSeconds(5)) 
		.keyUp(Keys.CONTROL).build().perform();
		WebElement k= s.getFirstSelectedOption();
		String text=  k.getText();
		System.out.println(text);
	}
}

















