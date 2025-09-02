package com.qa.WebElement;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test126 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver  driver= new ChromeDriver();

		//2.Maximize the window
		driver.manage().window().maximize();

		//3.Enter the url 
		driver.get("https://www.gmail.com");

		//4. wait for 10 sec
		Thread.sleep(10000);

		//5.Enter email address in email text field
		driver.findElement(By.xpath("// input[@type='email']")).sendKeys("magnitatesting05@gmail.com");
		Thread.sleep(5000);

		//6. Click on Next button
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		Thread.sleep(5000);

		//7. Enter password in password text field
		driver.findElement(By.xpath("//input[@name='Passwd']")).sendKeys("Behappy@123");
		Thread.sleep(5000);

		//8. Click on Next button
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		Thread.sleep(25000);

		//9.Total  no of rows in a table in WebDriver way
		List<WebElement> l= driver.findElements(By.xpath("(//table)[5]/tbody/tr"));
		System.out.println("Total no of rows in a table by using WebDriver way : " +l.size());
		
		//10. Total no of rows in a table in WebElement way
	      WebElement e =driver.findElement(By.xpath("(//table)[5]"));
	     WebElement e1 = e.findElement(By.xpath("child::tbody"));
		List<WebElement> l1= e1.findElements(By.xpath("child::tr"));
		System.out.println("Total no of rows in a table by using WebElement way :" +l1.size());
	}
}














