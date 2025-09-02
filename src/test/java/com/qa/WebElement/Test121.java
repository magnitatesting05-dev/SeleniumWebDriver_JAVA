package com.qa.WebElement;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v130.console.model.ConsoleMessage.Source;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;


public class Test121 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser windo
		driver.get("https://shop.polymer-project.org/");

		//4. wait for 10 sec
		Thread.sleep(10000);

		//5. Locate the nearest element to shadow root(open) by using any locator
		driver.findElement(By.xpath("//shop-app[@page='home']"))
		
		//5.1 Go to inside of shadow root(open) by using getShadowRoot() method
		.getShadowRoot()
		//5.2 Locate the target element inside the shadow root  by using any locator except xpath
		.findElement(By.linkText("Men's T-Shirts")) 
		//5.3 Click on the element inside the shadow root .
		.click();
	}
}


	
		












































