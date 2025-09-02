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


public class Test108 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://demos.jquerymobile.com/1.0b2/docs/forms/radiobuttons/index.html");
				
				
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5 Locate the element
		WebElement e=driver.findElement(By.xpath("//input[@id='radio-pet-1']"));
		
		//6.verfiy the element is dispalyed or not and returns boolean value
		if(e.isDisplayed())
		{
			Thread.sleep(2000);
			System.out.println("Radiobutton is dispalyed");
			if(e.isEnabled())
			{
			Thread.sleep(2000);
			System.out.println("Radiobutton is enabled");
			Thread.sleep(5000);
			if(e.isSelected())
			{
				Thread.sleep(2000);
				System.out.println("Radiobutton is selected");
			}
			else
			{
			System.out.println("Radiobutton is not selected");
			}
			}
			else
			{
				System.out.println("Radiobutton is disabled");
			}
		}
		else	
		{
			System.out.println("Radiobutton is not dispalyed");
			
		}
	}}
	
				
		
		
	
          
          
              
	

            		   
               
               
      

		
	
	
		
		
	

		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	