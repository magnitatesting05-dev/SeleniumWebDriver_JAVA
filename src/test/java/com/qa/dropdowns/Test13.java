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

public class Test13 {

	public static void main(String[] args) throws Exception {

		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.amazon.in");

		//4. wait statement
		Thread.sleep(5000);

		// 5.get all options from dropdown and print them
		WebElement 
		e=driver.findElement(By.xpath("//select [@id='searchDropdownBox']")); // locate the drop down elemnet
		Select s=new Select(e); // create a obj of Select class and pass on drop down elemnent as an arguments.
		s.selectByContainsVisibleText("Audioooks");


	}
}






























