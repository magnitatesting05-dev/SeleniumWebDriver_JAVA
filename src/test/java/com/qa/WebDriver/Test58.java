package com.qa.WebDriver;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test58 {

	public static void main(String[] args) throws InterruptedException {
		
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. enter the url
		driver.get("https://www.gmail.com");
		
		//3.wait for 10 sec
		Thread.sleep(10000);
		
		//4.Get the position of browser window
		 Point p=driver.manage().window().getPosition();
		System.out.println("X Coordinate  of the element:" +p.getX());
		System.out.println("Y Coordinate of the element:" +p.getY());
		Thread.sleep(10000);
		
		//5. Set the position of browser window
		Point p1=new Point(300,500);
		driver.manage().window().setPosition(p1);
		System.out.println("After set the browser window X Coordinate  :" +p1.getX());
		System.out.println("After set the browser window Y Coordinate :" +p1.getY());
		Thread.sleep(10000);
		
		
		
		
		
	}

}
