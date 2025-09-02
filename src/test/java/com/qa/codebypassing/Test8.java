
package com.qa.codebypassing;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test8 {

	public static void main(String[] args) {
		// connect to exisitng browser
		ChromeOptions co=new ChromeOptions();
		co.setExperimentalOption("debuggerAddress", "localhost:59698");	
		
		RemoteWebDriver driver=new ChromeDriver(co);
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		

	}

}
