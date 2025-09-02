package com.qa.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test17 {
	
	
	@Test(dataProvider="testdata",dataProviderClass=Test18.class)
	
	public void method1(int x,int y)
	{
		int z= x+y;
		System.out.println(z);
		
	}
}	    
			                 
		
	
	
	
	


