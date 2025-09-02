package com.qa.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Test1 {
	public RemoteWebDriver driver;
	@Test
	public void method1()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test
	public void method2() throws Exception
	{
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
	}
	@Test
	public void method3() throws Exception
	{
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Testing@gmail.com");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("tesing");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@name='login']")).click();
	}
	}
	
	
	
	
	


