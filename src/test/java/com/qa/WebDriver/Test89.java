package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test89 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.google.co.in");	  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5.To get the count  of all hyper links developed by anchor tag in a page .
		 List<WebElement> l= driver.findElements(By.tagName("a"));
		 System.out.println("Total No of Hyper Links developed by using anchor tag : "+ l.size());
	}
}
		 
		  
// Collect all hyper links with tagname as "a"	  
		  
 
		
		 
	


