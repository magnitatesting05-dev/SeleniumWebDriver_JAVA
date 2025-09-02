package com.qa.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Test34 {
	
	// expected result we will get from the requirements document
	public String expectedResult="Facebook helps you connect and share with the people in your life.";
	@Test(priority=1)
	
	public void method1() throws Exception
	{
		RemoteWebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		// Actual result will get from the application
		WebElement e=driver.findElement(By.xpath("//h2[contains(text(),'Facebook helps you connect')]"));
		String actualResult=e.getText();
		Thread.sleep(5000);
		Assert.assertEquals(actualResult, expectedResult);
	}
}
		
		
	