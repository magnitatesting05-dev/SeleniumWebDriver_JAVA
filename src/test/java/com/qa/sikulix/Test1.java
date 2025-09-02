package com.qa.sikulix;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.sikuli.script.Screen;



public class Test1 {

	public static void main(String[] args) throws Exception {
		
		//1.Launch the Chrome Browser
				RemoteWebDriver driver= new ChromeDriver();
				
				//2. Maximize the window
				driver.manage().window().maximize();
				
				//3. enter the url 
				driver.get("https://www.goibibo.com");
				
				//4.wait for 10 seconds
				Thread.sleep(10000);
				
				
				//5. Click on Allow button
				Screen s=new Screen();
				s.click("C://Users//prasa//OneDrive//Desktop//selenium//workspace//com.google.gmail//src//test//resources//images//allow.png");

	}

}
