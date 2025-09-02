package com.qa.WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test34 {

	public static void main(String[] args) throws Exception {
		// 1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();
		//2. Enter the url in the browser
		driver.get("https://www.w3schools.com/jsref/met_win_open.asp");
		//3. wait for 5 seconds
		Thread.sleep(5000);
		//4. maximize the window
		driver.manage().window().maximize();
		//5.click on try it yourself button
		driver.findElement((By.linkText("Try it Yourself »"))).click();

	}

}
