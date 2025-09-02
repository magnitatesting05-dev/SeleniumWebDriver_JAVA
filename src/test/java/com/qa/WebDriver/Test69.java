package com.qa.WebDriver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test69 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.facebook.com");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5. To collect the multiple matching elements/similar elements by using findElements method
	         List<WebElement> l = driver.findElements(By.xpath("//input[@type='hidden']"));
	         System.out.println(l.size()); // get the count of web elements
	         
	         //6. for the type attribute value of each element
	         
	         for (int i=0; i<l.size(); i++)
	        	 
	         {
	        	String x= l.get(i) .getDomAttribute("type"); // get one by one attribute value of each element
	        	System.out.println(x);
	         }
	         
	}}
	         
	
		  
		
		  
  