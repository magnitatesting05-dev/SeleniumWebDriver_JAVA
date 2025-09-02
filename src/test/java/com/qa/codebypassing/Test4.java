package com.qa.codebypassing;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test4 {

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
		Thread.sleep(5000);
		
		// enter OTP for 2 step verification and enter manually(In this tescase, I  didn't get it)
		//Thread.sleep(60000); to enter OTP Manually (in this testcase, I didn't get it)
		
		// 9. Click on Compose
		driver.findElement(By.xpath("//div[text()='Compose']")).click();
		Thread.sleep(5000);
		
		//10. Enter To address in To field.
		driver.findElement(By.xpath("// input[@aria-label='To recipients']")).sendKeys("pavanialampalli83@gmail.com");
		
		//11. Enter Subject in subject field
		driver.findElement(By.xpath("//input[@aria-label='Subject']")).sendKeys("Testing Purpose");
		Thread.sleep(5000);
		
		//12.Enter Body in body field
		driver.findElement(By.xpath("// div[@aria-label='Message Body']")).sendKeys("Hi Pavani \n How are you doing \n Thanks & Regards \n XYZ");
		Thread.sleep(5000);
		
		//13. Do attachment via code by passing file path
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\PageLvelScreenshot.png");
	}
}
		

			

	


