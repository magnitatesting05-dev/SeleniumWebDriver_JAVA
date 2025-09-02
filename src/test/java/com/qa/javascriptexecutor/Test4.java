package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test4 {

	public static void main(String[] args) throws Exception {
		
		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		
		//2. maximize the window
		driver.manage().window().maximize();
		
		//3. Enter the url
		driver.get("https://www.facebook.com");
		
		//4. Wait statement
		Thread.sleep(10000);
		
		//5. Locate  the element emailaddress or phone no by using SWD-Java(findElement())
		WebElement e=driver.findElement(By.xpath(" //input[@id='email']"));
		
		//6. Highlight an element by using Javascriptexecutor
		//6.1 Background colour is green
		driver.executeScript("arguments[0].style.background='green';", e);
		Thread.sleep(10000);
		
		//6.2 Enter the text in red colour
		driver.executeScript("arguments[0].style.color='red';",e);
		driver.executeScript("arguments[0].value='testing@gmail.com';", e);
		Thread.sleep(10000);
		
		//6.3 Border colour is blue with 20px width
		driver.executeScript("arguments[0].style.border='20px blue dotted';", e);
	}
}
		
		
		
		
		
