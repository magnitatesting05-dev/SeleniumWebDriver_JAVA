package com.qa.WebElement;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test113 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.facebook.com");
		
		//4. wait for 10 sec
		Thread.sleep(10000);
		
		//5. Locate the element
		WebElement e= driver.findElement(By.xpath("//input[@id='email']"));
		 
		 //6 .Get the sceenshot of the located element
		//way 2:
		 String x= e.getScreenshotAs(OutputType.BASE64);
		 System.out.println(x);
		 
	}
}
		
// to validate this ouput copy the string value and go to IE/Chrome annd goto "decode base64 image " and clcik on first option.
//It wil navigate to the page and paste this srring in BASE64 Tab and click on option "Decode Base64 to Image". Located element 
// screenshot is dispalyed.//
		
		
		 
		 
		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	