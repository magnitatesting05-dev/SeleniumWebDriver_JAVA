package com.qa.WebElement;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test98 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.facebook.com");	 
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5.Locate the element in the page source
	WebElement 	e=driver.findElement(By.xpath("//input [@id='email']"));
		
		//6. get the attribute value of located element
	 String x= e.getAttribute("placeholder");
	 System.out.println("Attribute value of located element  : "+x);
	 Thread.sleep(2000);
	 //7.Get the cssvalue of located eleemnt
	 String z= e.getCssValue("font-size");
	 System.out.println("CSS value of the located element :" +z);
		
		
	}
}
		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	