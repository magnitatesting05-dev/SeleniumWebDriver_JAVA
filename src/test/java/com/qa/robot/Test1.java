package com.qa.robot;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test1 {

	public static void main(String[] args) throws Exception {
		
	//1.Launch the Chrome Browser
		RemoteWebDriver driver= new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url 
		driver.get("https://goibibo.com");
		
		//4.wait for 10 seconds
		Thread.sleep(10000);
		
		//5.Press Esc key in keyboard
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_ESCAPE);
		r.keyRelease(KeyEvent.VK_ESCAPE);
		
		
		

	}

}
