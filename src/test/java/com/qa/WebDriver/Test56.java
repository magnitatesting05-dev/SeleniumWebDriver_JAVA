package com.qa.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test56 {

	public static void main(String[] args) throws InterruptedException {
		
		//1. Launch the browser
		RemoteWebDriver driver =new ChromeDriver();
		
		//2. Enter the url
		driver.get("https://www.gmail.com");
		
		//3. wait for 5 sec
		Thread.sleep(5000);
		
		//4.Minimize the window
		driver.manage().window().fullscreen();

	}

}
