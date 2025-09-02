package com.qa.javascriptexecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test8 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.facebook.com");

		//4. Wait statement
		Thread.sleep(10000);

		//5.zoom in =200%
		driver.executeScript("document.body.style.zoom='200%';");
		Thread.sleep(10000);

		//6.zoom out =50%
		driver.executeScript("document.body.style.zoom = '50%' ;");
		Thread.sleep(10000);

		//7. zoom in =100%
		driver.executeScript("document.body.style.zoom ='100%'; ");
	}
}



























