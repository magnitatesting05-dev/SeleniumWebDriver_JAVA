package com.qa.fluentWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class Test3 {

	public static void main(String[] args) throws Exception{
		// 1. Launch the chrome browser
		RemoteWebDriver driver= new ChromeDriver();

		//2.Maximize the browser window
		driver.manage().window().maximize();

		//3.Enter the url in the browser
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_input_attributes_value");

		//4. wait statement
		FluentWait<RemoteWebDriver> wait = new FluentWait<RemoteWebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(30)); // maximum waiting time
		wait.pollingEvery(Duration.ofSeconds(1)); //interval time to check the condition

		//5. switch to frame by using WebElement of the frame
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("iframeResult"));  //@id='iframeResult

		//6. clear the existing value  in First name field.
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='fname']"))).clear();

		//8. Enter the First name field  value as Testing
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='fname']"))).sendKeys("Testing");
	}
}





