package com.qa.robot;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test2 {

	public static void main(String[] args) throws Exception {
		
	//1.Launch the Chrome Browser
		RemoteWebDriver driver= new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url 
		driver.get("https://goibibo.com");
		
		//4.wait for 10 seconds
		Thread.sleep(10000);
		
		//5. Click Allow//first time Tab Pressing
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(5000);
		
		//2nd time Tab Pressing
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(5000);
		
		//6. Click on Enter key
		r.keyPress(KeyEvent.VK_ENTER);
	}
}
		
		
		
		

	


