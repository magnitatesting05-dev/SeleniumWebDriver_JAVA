package com.qa.testng;


import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import atu.testrecorder.ATUTestRecorder;
import atu.testrecorder.exceptions.ATUTestRecorderException;

public class Test48 {
	public ATUTestRecorder rec;
	public RemoteWebDriver driver;
	public String vp;
	
	@BeforeClass
	
	public void startRecord()throws ATUTestRecorderException
	{
		SimpleDateFormat sf=new SimpleDateFormat("dd-MMM-YYYY-hh-mm-ss");
		Date dt= new Date();
		vp="target\\"+this.getClass().getName()+" "+sf.format(dt); //".mov" is default extension
		rec = new ATUTestRecorder(vp,true);
		rec.start();	
		

	}
	
	
	@Test
	public void method1() throws Exception
	{
		RemoteWebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		String title=driver.getTitle();
		System.out.println(title);
		Thread.sleep(5000);
		driver.close();
	}
	@Test
	public void method2() throws Exception
	{
		 driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		String title1=driver.getTitle();
		System.out.println(title1);
		Thread.sleep(5000);
		driver.close();
	}
	
	@Test
	public void method3() throws Exception
	{
		RemoteWebDriver driver=new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(10000);
		String title2=driver.getTitle();
		System.out.println(title2);
		Thread.sleep(5000);
		driver.close();
	}
	
	@AfterClass
	public void stopRecord() throws ATUTestRecorderException
	
	{
	rec.stop();	 // stop the recording
	}
		
	}
	
		



