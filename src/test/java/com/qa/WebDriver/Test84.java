package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test84 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.flipkart.com");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5.To colledt the radio buttons in a page Source
		  List <WebElement> l =driver.findElements(By.xpath("//input[@type='radio']")); 
			System.out.println("Total no  of radio buttons  in  a page source " +l.size());

 
		
		 
	}
}

// collect all the radio buttons in a page source