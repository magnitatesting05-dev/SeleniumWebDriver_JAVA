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


public class Test95 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.facebook.com");	 
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5. To locate the element in the page source and operate the element
		//5.1 Fill the email address or phone number
		driver.findElement(By.xpath("//input [@type='text']")).sendKeys("9849435783");
		//5.2 Fill the password field
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("DummyAccount1!");
		//5.3 Click on login button
		driver.findElement(By.xpath("// button[text()='Log in']")).click();
		
		
	}
}
		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	