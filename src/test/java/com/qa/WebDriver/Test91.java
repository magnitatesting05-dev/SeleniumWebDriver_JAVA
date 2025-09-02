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


public class Test91 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.google.co.in");	 
		
		// 4. wait for 10 seconds
		Thread.sleep(10000);
		
		//5. Collect all the links in page source
		List<WebElement> l1= driver.findElements(By.xpath("(//a)|(//href)|(//link)|(//base)|(//area)|(//img)|(//div)"));
		System.out.println("The elements developed by anchor tag, href, link,base,area, img, div : "+l1.size());
		List<WebElement> l2= new ArrayList<WebElement>();
		
		//6. Go to each element and check for href attribute not equal to null
		for(WebElement e:l1)
		{
		if (e.getAttribute("href")!= null)
		{
			Thread.sleep(1000);
			System.out.println("It is a link  : " +e.getAttribute("href"));		
			l2.add(e);
			
		}
		
		else
		{
			
		Thread.sleep(1000);
			System.out.println("It is not a link");
		}
		}
		System.out.println("Only the Link Count : " +l2.size());
	}}
// Collect all the links in a page source
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	