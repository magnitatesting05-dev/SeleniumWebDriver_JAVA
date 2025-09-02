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


public class Test104 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.google.co.in");
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5 Locate the element
          WebElement e= driver.findElement(By.xpath("//div[@id='SIvCob']"));
          //6.Get the parent text
          String x= e.getText();
          System.out.println("Parent Text along with Child Nodes text: " +x);
          
          //7.Get the child element text using JS
          for(int i=0;i<=18;i++)
          {
           String y=  (String) driver.executeScript("return(arguments[0].childNodes["+i+"].textContent);" ,e);
         System.out.println("Only the "+i+" Child Node Text : " +y);
          }
          }
          
              
	}

            		   
               
               
      

		
	
	
		
		
	

		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	