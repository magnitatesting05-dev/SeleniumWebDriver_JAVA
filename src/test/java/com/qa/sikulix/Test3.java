package com.qa.sikulix;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.sikuli.script.Screen;

public class Test3 {

	public static void main(String[] args) throws Exception {
		//1. Launch the chrome Browser
		RemoteWebDriver driver=new ChromeDriver();

		//2.Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_input_type_file");

		//4. wait 10 sec
		Thread.sleep(10000);

		//5.Click on choose file button.(choose file button is under frame,so switch to frame)
		driver.switchTo().frame("iframeResult");
		WebElement e=driver.findElement(By.xpath("(//input[@id='myfile'])[1]"));
		Actions act=new Actions(driver);
		act.moveToElement(e).moveByOffset(-10, 0).build().perform();
		act.click(e).build().perform();
		Thread.sleep(10000);
		//6.Select file from file dialog by using Screen class in sikulix jar file
		Screen s=new Screen();
		s.type("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\src\\test\\resources\\images\\filename.png","C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\PageLvelScreenshot.png");
		Thread.sleep(5000);
		s.click("C:\\Users\\prasa\\OneDrive\\Desktop\\selenium\\workspace\\com.google.gmail\\src\\test\\resources\\images\\open.png");
	}

}
