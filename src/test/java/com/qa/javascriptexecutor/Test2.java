package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test2 {

	public static void main(String[] args) throws Exception {
		
		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url
		driver.get("https://www.facebook.com");
		
		//4. Wait statement
		Thread.sleep(10000);
		
		//5. enter the text in emailaddress field
		driver.findElement(By.xpath(" //input[@id='email']")).sendKeys("Testing");
		Thread.sleep(5000);
		
		//6. Enter the text in password field
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Testing");
		Thread.sleep(5000);
		
		//7. click on Login button by using Javascript Executor
		//7.1  locate the element by using SWD-java by using (findelment())
		WebElement e=driver.findElement(By.xpath("//button[@name='login']"));
		
		//7.2 operate the element by using javascript executor (click())
		driver.executeScript("Arguments[0].click();", e); // it will throw error in typo because of the typo in "Arguments"(should be "arguments")
		

	}

}
