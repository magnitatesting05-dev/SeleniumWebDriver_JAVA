package com.qa.WebElement;
import org.openqa.selenium.Dimension;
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


public class Test119 {


	public static void main(String[] args) throws Exception {

		//1. Launch the browser
		RemoteWebDriver driver=new ChromeDriver();


		//2. Maximize the window
		driver.manage().window().maximize();

		//3. Enter the url in the browser window
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_input_disabled");

		//4. wait for 10 sec
		Thread.sleep(10000);

		//5. Switch into frame
		driver.switchTo().frame("iframeResult");

		//6. Locate the element
		WebElement  e=driver.findElement(By.xpath("//input[@id='fname']"));

		//7. get the name of the located element
		String nameOfTheElement=e.getAccessibleName();
		System.out.println("Accesible name of the Element : "+nameOfTheElement);

		//7.get the type of the located element
		String typeOfTheElement=e.getAriaRole();
		System.out.println("Type of the Element : "+typeOfTheElement);
	}
}












































