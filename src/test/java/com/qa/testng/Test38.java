package com.qa.testng;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Test38 {
	
	@Test
	public void method1() throws Exception
	{
		RemoteWebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		
		//Take the screenshot
		File src=driver.getScreenshotAs(OutputType.FILE);
		File dest= new File("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\target\\Screenshots\\Page.png");
		FileHandler.copy(src, dest);
		
		//Attach the screenshots into ResultFile
		Reporter.log("Testcase passed");
		Reporter.log("<br>");
		Reporter.log("<a href=\" "+dest+"\"> <img src=\" "+dest+"\" height=\"200\" width =\"200\"/> </a>");
		Reporter.log("<br>");
		Reporter.log("Test Passed with screenshot attached");
	}
}
		
		
		
		
		
		
		
	
		