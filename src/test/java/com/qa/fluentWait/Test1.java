package com.qa.fluentWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Test1 {

	public static void main(String[] args) {

		//  1 Launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		// 2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.facebook.com");

		//4. Wait statement
		FluentWait<RemoteWebDriver> wait= new FluentWait<RemoteWebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(30)); // maximum waiting time
		wait.pollingEvery(Duration.ofSeconds(1)); // interval time to check the condition

		// 5. Enter username in username field
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='email']"))).sendKeys("9849435783");

		//6. Enter  password in password field
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']"))).sendKeys("DummyAccount1!");

		//7.Click on Login button
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("// button[text()='Log in']"))).click();
	}
}










