package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test7 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.google.co.in");

		//4. Wait statement
		Thread.sleep(10000);
		
		//5.Get the text of the element(parent element along with child nodes text)

		//5.1  locate the element by using SWD-Java (findelemnent () method)
		WebElement e=driver.findElement(By.xpath("//div [@id='SIvCob']"));
		String x=e.getText();
		System.out.println("Parent text element: " +x);
		Thread.sleep(10000);
		
		
		//5.2 Get the text of child element by using javascriptexecutor
		 String y= (String) driver.executeScript("return(arguments[0].childNodes[13].textContent);",e);
		 System.out.println("Child text element: "+y);
		 Thread.sleep(10000);
		 
		 //5.3 get the space as child element text
		 String z= (String)driver.executeScript("return(arguments[0].childNodes[12].textContent);", e);
		 System.out.println("Space as child text element: "+z);
	}
}
		 
		 
		
		
		
	
		
		
		
		
		 

		
		

		






