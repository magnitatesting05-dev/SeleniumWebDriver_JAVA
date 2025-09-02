package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test87 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.w3schools.com/html/html_tables.asp");		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5.To get the count the no of webtables in a page.
		  List <WebElement> l =driver.findElements(By.xpath("//table"));
			System.out.println("Total no  of WebTables  in  a page  " +l.size());

 
		
		 
	}
}

// Give the count of web tables in a page by using xpath expression.