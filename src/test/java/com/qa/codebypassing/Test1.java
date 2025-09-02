package com.qa.codebypassing;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test1 {

	public static void main(String[] args) throws Exception {
		
		//Click on Allow button in web push notificstions in chrome browser
		
	   Map<String,Object> hm = new HashMap<String, Object>();  //1-----> Allow, 2------> Block
		hm.put("profile.default_content_setting_values.notifications", 1);
		
		ChromeOptions co=new ChromeOptions();
		co.setExperimentalOption("prefs", hm);	
		
		//1.Launch the Chrome Browser
		RemoteWebDriver driver= new ChromeDriver(co);
		
		//2. Maximize the window
		driver.manage().window().maximize();
		
		//3. enter the url 
		driver.get("https://www.goibibo.com");
		
		//4.wait for 10 seconds
		Thread.sleep(10000);
		
		

	}

}
