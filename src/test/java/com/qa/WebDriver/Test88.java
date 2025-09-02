package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test88 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://semantic-ui.com/");	  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5.To get the count  of all drop downs in page source.
		  List <WebElement> l =driver.findElements(By.xpath("(// div[contains(@class,'dropdown')]) |(//select)"));
		   System.out.println("Total count of all dropdowns in a page  " +l.size());

 
		
		 
	}
}

// Collect all dropdowns in page source.