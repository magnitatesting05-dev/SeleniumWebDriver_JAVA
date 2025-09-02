package com.qa.testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ISuite;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class Test46 {
	@Test
	public void method1(ITestContext ct) throws Exception
	{
		RemoteWebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		String title= driver.getTitle();
		Thread.sleep(5000);
		// set the attribute name and value at suite level
		    ISuite s = ct.getSuite();
		    s.setAttribute("output1", title);
	}
}



		     

		    
		    
		    
		
	
		
		
	