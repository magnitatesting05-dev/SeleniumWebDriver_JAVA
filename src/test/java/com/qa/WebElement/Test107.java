package com.qa.WebElement;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test107 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.gmail.com");
				
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5 Locate the element
		WebElement e=driver.findElement(By.xpath("//input[@type='email']"));
		
		//6.verfiy the element is dispalyed or not and returns boolean value
		boolean x=e.isDisplayed();
		if(x==true)
		{
			System.out.println("Element is dispalyed");
			
		//7. verify the lement is enabled / disabled
		if(e.isEnabled())
		{
			System.out.println("Element is enabled");
		}
		else
		{
			System.out.println("Element is disabled");
		}
		}
		else
			
		{
			System.out.println("Element is not dispalyed");
			
		}
	
		
		}}
          
          
              
	

            		   
               
               
      

		
	
	
		
		
	

		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	