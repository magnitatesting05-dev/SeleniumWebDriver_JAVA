package com.qa.testng;

import org.testng.annotations.DataProvider;

public class Test18 {
	
	
	@DataProvider(name="testdata")
	public Object[][] datamethod() //method name
	{
		 Object[][] x = new Object[][] {
			                  {300,400},
			                  {600,400},
			                  {100,200}};
			                  return x;
	}
}
