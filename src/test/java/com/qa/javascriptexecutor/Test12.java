package com.qa.javascriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test12 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://stackoverflow.com/questions/38653910/actions-click-script-selenium");

		//4. Wait statement.
		Thread.sleep(60000);

		// 5. scroll down the page into specific element
		 WebElement e=driver.findElement(By.xpath("//pre[contains(@class,'lang-java')][1]"));
		 driver.executeScript("arguments[0].scrollIntoView();",e);
		 
	}
}







































