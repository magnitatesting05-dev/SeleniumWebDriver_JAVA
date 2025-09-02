package com.qa.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test125 {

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

		//9. get the text of the third email in WebDriver way:
		WebElement e= driver.findElement(By.xpath("(//table)[5]/tbody/tr[3]/td[4]/div[1]"));
		String y=(String) driver.executeScript("return(arguments[0].textContent);", e);
		System.out.println("get the hidden text by using WebDriver way : "+y);
		Thread.sleep(25000);

		//10. get the text in WebElement way :
		for(int i=1;i<=15;i++)
		{
		WebElement e1 =driver.findElement(By.xpath("(//table)[5]/tbody"));
		WebElement e2 = e1.findElement(By.xpath("child::tr["+i+"]"));
		WebElement e3 =e2.findElement(By.xpath("child::td[4]"));
		WebElement e4=e3.findElement(By.xpath("child::div[1]"));
		String z =(String) driver.executeScript("return(arguments [0].textContent);",e4);
		System.out.println("get the hidden text by using WebElement way : "+i+" "+z);
		}
	}
}














