package com.qa.cssselector;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test1 {

	public static void main(String[] args) throws Exception {
		
		// 1. Launch the browser
				RemoteWebDriver driver = new ChromeDriver();

				//2. maximize the window
				driver.manage().window().maximize();
				
				//3. Enter the url
				driver.get("https://www.facebook.com");
				
				//4. Thread.sleep(25000);
				
				//5. Enter email address or phone no in email text field
				driver.findElement(By.cssSelector("input[id='email']")).sendKeys("Testing");
				
				//6.Enter the password in password" text field
				driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Testing");
				
				//7. click on login button
				driver.findElement(By.cssSelector("button[name='login']")).click();
	}
}
				

	