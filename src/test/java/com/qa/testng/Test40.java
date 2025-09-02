package com.qa.testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Test41.class)
public class Test40 {
	@Test
	public void method1() throws Exception
	{
		RemoteWebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(5000);
	}
	@Test
	public void method2()
	{
		Assert.assertTrue(false);
		System.out.println("Test40 method2");
	}
	@Test
	public void method3()
	{
		System.out.println("Test40 method3");
		throw new SkipException("Skipping this test method");
	}
}
		
		
		
	
	


