package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test65 {

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window by using to() in navigation interface.
		  driver.navigate().to("https://www.gmail.com");
		  Thread.sleep(10000);
		
		  //4. Enter the url in the browser window by using to() in navigation interface.
		  driver.navigate().to("https://www.facebook.com");
		  Thread.sleep(10000);
		  
		  //5. Back to previous page
		  driver.navigate().back(); //gmail
		  Thread.sleep(10000);
		  
		  //6.forward to next page
		  driver.navigate().forward(); // facebook
		  
		  //7. refresh the page
		  driver.navigate().refresh(); //facebook
		  
		

	}

}
