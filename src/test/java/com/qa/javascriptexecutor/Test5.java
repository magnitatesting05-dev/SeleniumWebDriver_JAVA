package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test5 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.google.co.in");

		//4. Wait statement
		Thread.sleep(10000);


		//5.  Locate the element by using SWD-Java(findelemnent () method)
		WebElement e=driver.findElement(By.xpath("//textarea[@name='q']"));

		//6.Operate the element by using Javascriptexecutor
		//change1: Disable the element
		driver.executeScript("arguments[0].disabled=true;", e);
		Thread.sleep(10000);

		//change2: Enable the element
		driver.executeScript("arguments[0].disabled=false;", e);
		Thread.sleep(10000);

		//Locate the element by using SWD-Java
		WebElement e1= driver.findElement(By.xpath("(//*[name()='svg'])[6]"));

		//change 3 : Remove the element
		driver.executeScript("arguments[0].remove();", e1);
	}
}







