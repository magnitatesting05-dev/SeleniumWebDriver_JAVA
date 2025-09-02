package com.qa.actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

public class Test18 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select_multiple");

		//4. wait statement
		Thread.sleep(10000);

		//5. Switch into frame.
		driver.switchTo().frame("iframeResult");

		//6.locate the dropdown element
		WebElement	e=driver.findElement(By.xpath("// select [@id='cars']"));
		Select s=new Select(e);
		Actions act= new Actions(driver);

		//7. Press the control key and select the multiple items from th drop down ,and then relese the control key by using Key UP() and key DOWN() methods
		act.keyDown(e, Keys.CONTROL)
		.click(s.getOptions().get(0)) // select thefirst item
		.pause(5000) // wait for 5 seconds
		.click(s.getOptions().get(3)) // seelct the fourth item
		.keyUp(e, Keys.CONTROL)  // release the control key 
		.build().perform();
















	}

}
