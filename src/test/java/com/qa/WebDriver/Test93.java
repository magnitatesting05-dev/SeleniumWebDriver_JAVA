package com.qa.WebDriver;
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


public class Test93 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://demos.jquerymobile.com/1.0b2/docs/forms/radiobuttons/index.html");	 
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5. Collect all the input in a page source
		List<WebElement> l = driver.findElements(By.tagName("input"));
		System.out.println("All input tags in a page  : " +l.size());
		
		//6. go to each element and segregate depends on "type" attribute
		int textFields=0;
		int passwordFields=0;
		int radioFields=0;
		int checkBoxFields=0;
		int buttonFields=0;
		int submitFields=0;
		int emailFields=0;
		int resetFields=0;
		int fileFields=0;
		int hiddenFields=0;
		
		for(WebElement e:l)
		{
			String x= e.getAttribute("type");
			if(x.equalsIgnoreCase("text"))
					{
				       textFields++;
					}
			
			else if(x.equalsIgnoreCase("password"))
		     {
				passwordFields++;
		     }
			else if(x.equalsIgnoreCase("radio"))
			{
				radioFields++;
			
			}
			
			else if(x.equalsIgnoreCase("checkbox"))
			{
				checkBoxFields++;
			}
			else if (x.equalsIgnoreCase("button"))
			{
				buttonFields++;
			}
			else if (x.equalsIgnoreCase("submit"))
			{
				submitFields++;
			}
			else if (x.equalsIgnoreCase("email"))
			{
				emailFields++;
			}
			else if (x.equalsIgnoreCase("reset"))
			{
				resetFields++;
			}
			else if (x.equalsIgnoreCase("file"))
			{
				fileFields++;
			}
			else if (x.equalsIgnoreCase("hidden"))
			{
				hiddenFields++;
			}
			else
			{
				System.out.println("Unknown type :" +x);
			}
		}
	
	System.out.println("No of Text fields : "+textFields);
	System.out.println("No of password fields : "+passwordFields);
	System.out.println("No of radio fields : "+radioFields);
	System.out.println("No of CheckBox fields : "+checkBoxFields);
	System.out.println("No of Button fields : "+buttonFields);
	System.out.println("No of submit fields : "+submitFields);
	System.out.println("No of email fields : "+emailFields);
	System.out.println("No of reset fields : "+resetFields);
	System.out.println("No of file fields : "  +fileFields);
	System.out.println("No of hidden fields : " +hiddenFields);	
}
}

//Collect all input tag and seggregate depends on "type" by using If-else case.

	
	
	
		
			
					
					
					
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	