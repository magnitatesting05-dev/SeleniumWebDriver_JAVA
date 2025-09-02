package com.qa.WebDriver;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test38 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url in the browser
		driver.get("https://www.facebook.com");
		
		//4.wait for 5 sec
		Thread.sleep(5000);
		
		//4.Enter email address in email text field
		driver.findElement(By.xpath("// input[ @id='email']")).sendKeys("9849435783");
		Thread.sleep(5000);
		
		//5. enter the password in password text field
		driver.findElement(By.xpath("// input [@name='pass']")).sendKeys("DummyAccount1!");
		Thread.sleep(5000);
		//6. click on login button
		driver.findElement(By.xpath("// button[@name='login']")).click();
		Thread.sleep(10000);
		
		//7. click on Allow button in Webpush notification
		Robot r=new Robot();
		/*
		 * r.keyPress(KeyEvent.VK_TAB); r.keyRelease(KeyEvent.VK_TAB);
		 * Thread.sleep(5000); r.keyPress(KeyEvent.VK_TAB);
		 * r.keyRelease(KeyEvent.VK_TAB); Thread.sleep(5000);
		 * r.keyPress(KeyEvent.VK_ENTER); r.keyRelease(KeyEvent.VK_ENTER);
		 */
		
		// 8.close(below code is to close button  web notifications)
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(5000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		
		
		
		// Enter all values correctly.It is similar to Testcase36.
				
	
		

	}

}
