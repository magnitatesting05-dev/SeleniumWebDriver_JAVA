package com.qa.WebDriver;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test79 {
	

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  driver.get("https://netbanking.hdfcbank.com");
		  
		  // 4. wait for 10 seconds
		  Thread.sleep(10000);
		  
		  //5 Collect  all the images in a page
		List <WebElement> l =driver.findElements(By.tagName("img"));
		System.out.println(l.size());
		  
		 
	}
}

// collect all images in a page using any banking url.
		 
  