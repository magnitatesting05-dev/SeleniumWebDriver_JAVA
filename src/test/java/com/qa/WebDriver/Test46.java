package com.qa.WebDriver;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test46 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url in the browser window
		driver.get("https://www.facebook.com");
		
		//4. Wait for 10 sec

		Thread.sleep(10000);
		
		//5. create new Window
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(1000);
		
		//6. Create new  Window
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(1000);
		
		
		

		
		


	}

}
