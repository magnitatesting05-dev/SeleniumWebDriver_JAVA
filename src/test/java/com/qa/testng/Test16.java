package com.qa.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test16 {
	
	
	@Test(dataProvider="testdata")
	
	public void method1(int x,int y)
	{
		int z= x+y;
		System.out.println(z);
		
	}
	
	@DataProvider(name="testdata")
	public Object[][] datamethod() //method name
	{
		 Object[][] x = new Object[][] {
			                  {30,40},
			                  {60,40},
			                  {10,20}};
			                  return x;
	}
}	    
			                 
		
	
	
	
	


