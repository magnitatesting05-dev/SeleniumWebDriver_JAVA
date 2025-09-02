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


public class Test101_JavaScriptExecutor {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://semantic-ui.com/modules/dropdown.html");
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5 Locate the element
              WebElement e =driver.findElement(By.xpath("// div[text()='Gender'][1]/following::div[2]"));
               String x  = e.getText();//empty
               System.out.println("Hidden text : "+x);
               
               //6.get the hidden text using JavaScript Executor
               String y= (String) driver.executeScript("return(arguments[0].textContent);",e);
               System.out.println("Hidden Text using JS : "+y);
               
	}
}
            		   
               
               
      

		
	
	
		
		
	

		
		
		
	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	