package com.qa.relativeby;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.locators.RelativeLocator.RelativeBy;

public class Test5 {

	public static void main(String[] args) throws Exception {

		// 1.Launch the browser
		RemoteWebDriver driver = new ChromeDriver();

		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Ener the url
		driver.get("https://www.facebook.com");

		//4. Wait statement
		Thread.sleep(10000);

		//5. Fill the password field by using relative locator
		//  RelativeBy rb= RelativeLocator.with(By.tagName("input")); //Target element details
		// driver.findElement( rb.below(By.xpath("//input[@id='email']"))).sendKeys("testing");

		//6. one line of code
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.xpath("//input[@id='email']"))).sendKeys("testing");
	}
}




