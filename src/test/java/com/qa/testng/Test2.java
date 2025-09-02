package com.qa.testng;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Test2 {
	
	public RemoteWebDriver driver;
	
	@Test(description="Launch chrome browser and maximize the window")
	public void launchBrowser()
	{
		driver=new ChromeDriver();
      	driver.manage().window().maximize();
		
	}
      @Test(description="Launch the url in the browser")
      public void launchURL()
      {
    	  driver.get("https://www.facebook.com");
      }
      

}
