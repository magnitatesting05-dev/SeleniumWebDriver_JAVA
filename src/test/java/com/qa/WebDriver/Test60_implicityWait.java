package com.qa.WebDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test60_implicityWait {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver  driver= new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3.Enter the url 
		driver.get("https://www.gmail.com");
		
		//4. wait for 10 sec
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//5.Enter email address in email text field
		driver.findElement(By.xpath("// input[@type='email']")).sendKeys("magnitatesting05@gmail.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//6. Click on Next button
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//7. Enter password in password text field
		driver.findElement(By.xpath("//input[@name='Passwd']")).sendKeys("Behappy@123");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));	
		
		//8. Click on Next button
		driver.findElement(By.xpath("//span[text()='Next']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// enter OTP for 2 step verification and enter manually(In this tescase, I  didn't get it)
		//Thread.sleep(60000); to enter OTP Manually (in this testcase, I didn't get it)
		
		// 9. Click on Compose
		driver.findElement(By.xpath("//div[text()='Compose']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//10. Enter To address in To field.
		driver.findElement(By.xpath("// input[@aria-label='To recipients']")).sendKeys("pavanialampalli83@gmail.com");
		
		//11. Enter Subject in subject field
		driver.findElement(By.xpath("//input[@aria-label='Subject']")).sendKeys("Testing Purpose");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//12.Enter Body in body field
		driver.findElement(By.xpath("// div[@aria-label='Message Body']")).sendKeys("Hi Pavani \n How are you doing \n Thanks & Regards \n XYZ");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// 13. Do attachments
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\prasa\\OneDrive\\Pictures\\133668890787559235.jpg");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		//14.click on send button
		driver.findElement(By.xpath("//div[text()='Send']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// 15.Get the "Message sent" message
		String s=driver.findElement(By.xpath("//span [text()='Message sent']")).getText();
		System.out.println(s);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//16. click on profile icon
		driver.findElement(By.xpath("//a[contains(@aria-label,'Google Account: ')]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		//17. switch into inside frame and click on sign out button
		driver.switchTo().frame("account");
		driver.findElement(By.xpath("//div [text()='Sign out']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.close();
		
		// this is failed test case as implicitywait() works sometimes and does not work sometimes for findelement() and findelements() methods.
		
		
		
		
		
		
		

	}

}
