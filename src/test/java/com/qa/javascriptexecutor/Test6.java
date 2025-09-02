package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test6 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://semantic-ui.com/modules/dropdown.html");

		//4. Wait statement
		Thread.sleep(10000);
		
		//5.Get the hidden text of the element

		//5.1  Locate the element by using SWD-Java(findelemnent () method)
		WebElement e=driver.findElement(By.xpath("(//div[text()='Gender'])[1]/following::div[2]"));
		
		//5.2  Operate the element by using JavaScriptexecutor
		String x=(String) driver.executeScript("return(arguments[0].textContent);", e);
		System.out.println("Hidden text element : "+x);
	}
}
		 

		
		

		






