package com.qa.codebypassing;

import java.util.Map;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Test7 {

	public static void main(String[] args) {
	//open Browser
		RemoteWebDriver driver=new ChromeDriver();
		//get the browser capabilites in key value pairs
		Capabilities c= driver.getCapabilities();
		Map<String,Object> m=c.asMap();
		
		m.forEach((key,value)->
		{
			System.out.println("key is : " +key+ "value is : "+value);
		});
		//dont close the browser
		//localhost:59698
			
			
			
		}

	}


