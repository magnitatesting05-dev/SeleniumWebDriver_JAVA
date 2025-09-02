package com.qa.testng;

import java.io.File;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Test39 {

	@Test
	public void method1() throws Exception
	{
		RemoteWebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);

		//Take the screenshot
		File src=driver.getScreenshotAs(OutputType.FILE);
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-YYYY-hh-mm-ss");
		Date dt=new Date();
		String fp = System.getProperty("user.dir")+"\\target\\Screenshots\\"+sdf.format(dt)+".png";
		File dest=new File(fp);
		FileHandler.copy(src,dest);



		//Attach the screenshots into ResultFile
		Reporter.log("Testcase passed");
		Reporter.log("<br>");
		Reporter.log("<a href=\" "+fp+"\"> <img src=\" "+fp+"\" height=\"200\" width =\"200\"/> </a>");
		Reporter.log("<br>");
		Reporter.log("Test Passed with screenshot attached");
	}
}








