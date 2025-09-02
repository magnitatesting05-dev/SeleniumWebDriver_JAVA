package com.qa.javascriptexecutor;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test15 {

	public static void main(String[] args) throws Exception {

		// 1.launch the browser
		RemoteWebDriver driver=new ChromeDriver();

		//2. maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_input_attributes_value");
		Thread.sleep(10000);

		//4. get the total count of frames in a browser page
		List<WebElement>l=driver.findElements(By.tagName("iframe"));
		System.out.println(l.size());

		//5. get the total count of frames by using javascript executor
		Long x=(Long)driver.executeScript("return(window.frames.length);");
		System.out.println("Total no of frames by using Javascriptexecutor:" +x);
	}
}













