package com.qa.WebDriver;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test49 {

	public static void main(String[] args) throws Exception {
		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();
		
		// 2. Maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url
		driver.get("https://www.facebook.com");
		
		//4. wait for 10 sec
		Thread.sleep(10000);
		
		//5. enter the details through active element
		driver.switchTo().activeElement().sendKeys("9849435869",Keys.TAB,"DummyAccount1!", Keys.TAB, Keys.TAB,Keys.ENTER);
		
		
		

	}

}
