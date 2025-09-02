package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test16 {

	public static void main(String[] args) throws Exception {
		
		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		
		//4.Execute Async script to create multiple alert boxes
		driver.executeAsyncScript("window.setTimeout(function(){window.alert('Hi Ratan sir');},10000);"
				                  +"window.setTimeout(function(){window.alert('How are you doing?');},5000);" 
                                   + "window.alert('Hi students');");
	}
}


				 
				                
		
			
		
		
		
		
	

		
		