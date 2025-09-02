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


public class Test97 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.w3schools.com/Html/html_forms.asp");	 
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5. clear th data in exisiting fields in firstname and lastname
		driver.findElement(By.xpath("//input[@id='fname']")).clear();
		driver.findElement(By.xpath("//input[@id='lname']")).clear();
		//6. enter the data in firstname and last name
		driver.findElement(By.xpath("//input[@id='fname']")).sendKeys("Test");
		driver.findElement(By.xpath("//input[@id='lname']")).sendKeys("Sample");
	}
}
		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	