package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test66 {

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		  RemoteWebDriver driver=new ChromeDriver();
		  
		
		//2. Maximize the window
		  driver.manage().window().maximize();
		
		//3. Enter the url in the browser window
		  Long st= System.currentTimeMillis();
		  driver.get("https://www.gmail.com");
		  Long et= System.currentTimeMillis();
		  System.out.println(et-st);
		
		
		

	}

}
