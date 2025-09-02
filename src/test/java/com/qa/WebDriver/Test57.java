package com.qa.WebDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test57 {

	public static void main(String[] args) throws InterruptedException {
		
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. enter the url
		driver.get("https://www.gmail.com");
		
		//3.wait for 10 sec
		Thread.sleep(10000);
		
		//4.Get the size of browser window
		Dimension d=driver.manage().window().getSize();
		System.out.println("width of the element:" +d.getWidth());
		System.out.println("Height of the element:" +d.getHeight());
		Thread.sleep(10000);
		
		//5.Set the size of browser window
		Dimension d1=new Dimension(300,500);
		driver.manage().window().setSize(d1);
		System.out.println("After set the browser window width  :" +d1.getWidth());
		System.out.println("After set the browser window height :" +d1.getHeight());
		Thread.sleep(10000);
		
		
		
		
		
	}

}
