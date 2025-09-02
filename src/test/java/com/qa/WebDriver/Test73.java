package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test73 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://www.flipkart.com");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5. To get the count of all elements by using findElemeents method
		List<WebElement> l= driver.findElements(By.xpath("//*"));
		System.out.println(l.size());
		 Thread.sleep(5000);
	        
		//6. To print all the elements 
		for (WebElement e:l)
		{
			String x= e.getTagName();
			System.out.println(x);
		}
	        }
}
	        
	
		  
		
		  
  