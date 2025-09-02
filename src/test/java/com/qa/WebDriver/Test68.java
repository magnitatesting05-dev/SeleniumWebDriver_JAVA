package com.qa.WebDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test68 {

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.navigate().to("https://www.facebook.com");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(1000);
		  
		  //5.Collecting multiple matching  elements/similar elements by using findElements method
		 List<WebElement> e=driver.findElements(By.xpath("//input[@type='hidden']"));
				  System.out.println(e.size());//get the count of similar elements
				  
				  //6.get the type attribute value of each element
				  for (WebElement l:e)
				  {
					  String x = l.getAttribute("type");
					  System.out.println(x);
				  }
				  
		
		

	}

}
