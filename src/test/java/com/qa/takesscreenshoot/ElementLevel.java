package com.qa.takesscreenshoot;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ElementLevel {

	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();

		//2.Maximize the window
		driver.manage().window().maximize();

		//3.Enter the url
		driver.get("https://www.facebook.com");

		//4. wait 10 sec
		Thread.sleep(10000);

		//5.Take the screenshot of element in a page
		WebElement e=driver.findElement(By.xpath("//input[@id='email']"));
		File src= e.getScreenshotAs(OutputType.FILE); //.png 
		File dest=new File("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\Element1LevelScreenshot.png");
		
		//6.Copy file from source to destination
		FileHandler.copy(src, dest);


	}

}
