package com.qa.takesscreenshoot;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;

public class PageLevel {

	public static void main(String[] args) throws Exception {
		
		//1. Launch the browser
		RemoteWebDriver driver= new ChromeDriver();
		
		//2.Maximize the window
		driver.manage().window().maximize();
		
		//3.Enter the url
		driver.get("https://shop.polymer-project.org/");
		
		//4. wait 10 sec
		Thread.sleep(10000);
		
		//5.Take the screenshot of visible area of page.
		File src=driver.getScreenshotAs(OutputType.FILE); // .png file
		File dest=new File("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\PageLevelScreenshot.png");
		
		//6.Copy file from source to destination
		FileHandler.copy(src, dest);
		

	}

}
