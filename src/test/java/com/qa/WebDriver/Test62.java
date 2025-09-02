package com.qa.WebDriver;

import java.util.ArrayList;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test62 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();
		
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
		
		
		// 9. Click on Compose
		driver.findElement(By.xpath("//div[text()='Compose']")).click();
		Thread.sleep(5000);
		
		//10. Add a cookie
		Cookie cc=new Cookie("Magnitia", "Testing");
	    driver.manage().addCookie(cc);
		Thread.sleep(5000);
		
		//11. get all the cookies
	Set<Cookie> s = driver.manage().getCookies();
	   System.out.println(s);
	   Thread.sleep(5000);
		
	//12. convert set to Array
		List<Cookie> l  = new ArrayList<Cookie> (s);
		System.out.println(l);
		Thread.sleep(5000);
		
		//13. Print all the cookies
		
		for(Cookie c: l)
		{	
			
		System.out.println("Name of Cookie: " +c.getName()+  " Value of Cookie : " +c.getValue());
		
	}	
		
		//14. Get the cookie value based on name
		
	     Cookie k = driver.manage().getCookieNamed("SSID");
	     System.out.println(k);
	       
	    
	    //15.Delete the cookie based on Name
	    driver.manage().deleteCookieNamed("HSID");
	    
	    //16.Delete the cookie based on Object
	    driver.manage().deleteCookie(l.get(4));
	    
	    //17. Delete All cookies
          driver.manage().deleteAllCookies();
	}}


