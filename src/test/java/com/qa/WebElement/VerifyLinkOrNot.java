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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;


public class VerifyLinkOrNot {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.google.co.in"); 
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5.Locate the element 
	WebElement	e=driver.findElement(By.xpath("//a[text()='Gmail']"));
		
		//6. verify the element is link or not
		//before Mouse hover
	String	x=e.getCssValue("text-decoration");
		System.out.println("Before Mouse Hover : " +x);
		
		// After Mouse hover
		//Move the cursor to Gmail eleement
		Actions act =new Actions(driver);
		act.moveToElement(e).build().perform();
		String y=e.getCssValue("text-decoration");
		System.out.println("After Mouse Hover : " +y);
		
		if(y.contains("underline"))
				{
			System.out.println("Itis a link");
				}
			else
			{
				System.out.println("It is not a link");
				
			}
				
				
		
		
		

		
		
		
		
	}
}
		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	