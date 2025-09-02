package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.remote.RemoteWebDriver;

public class Test18 {

	public static void main(String[] args)throws Exception {
		
		// 1. Launch the Chrome browser
		RemoteWebDriver driver= new ChromeDriver();
		
		// 2. Enter the url in the browser
		
		driver.get("https://www.flipkart.com");
		
		//3. wait for 5 seconds
		
		Thread.sleep(5000);
		
		//4. get the current url of the browser.
		
		String x=driver.getCurrentUrl();
		
		System.out.println(x);
		
		//5. Check the website is secured or not?
		
		if (x.startsWith("https"))
		{
			System.out.println("It is a secured website");
			}
			else
			{
				System.out.println("It is not secured website");                       
			}
			
	}

}
