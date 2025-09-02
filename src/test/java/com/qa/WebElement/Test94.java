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


public class Test94 {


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
		WebElement e=driver.findElement(By.xpath("//a[text()='Create new account']")); // locate the element in a page source
		//6. Operate the element 
		e.click();
		
		//7.wait for 10 sec
		Thread.sleep(10000);
		
		//8. Locate element in a page source and operate 
		Thread.sleep(10000);
		driver.findElement(By.xpath("(//input[@type='radio']) [2]")).click(); // locate the element and operate the element
	}
}
		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	