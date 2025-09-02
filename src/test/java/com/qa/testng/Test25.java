package com.qa.testng;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Test25 {
	
	@Test(priority=1)
	@Parameters({"FirstName", "LastName", "Country"})
	public void method1(String x, String y, String z)
	{
		System.out.println(x+" " +y+" "+z);
	}

}
