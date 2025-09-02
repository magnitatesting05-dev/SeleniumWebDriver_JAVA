package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test52 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver = new ChromeDriver();
		
		// 2. maximize the window
		driver.manage().window().maximize();
		
		//3.enter the url
		 driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_alert");
		
		//4, wait for 10 sec
		 Thread.sleep(10000);
		
		//5. switch to frame and click on try it
		 driver.switchTo().frame("iframeResult");//switch to frame
		 driver.findElement(By.xpath("//button[text()='Try it']")).click();
		 Thread.sleep(10000);
		 
		 //6. Get the text of the alert.
	      String s= driver.switchTo().alert().getText(); // get the text of the alert
	       System .out.println(s);
		 
		//7.Click on ok button
		 driver.switchTo().alert().accept();
		 Thread.sleep(10000);

	}

}
