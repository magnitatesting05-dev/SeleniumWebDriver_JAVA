package com.qa.testng;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Test26 {
	
	@Test(priority=1)
	@Parameters({"FirstName", "LastName", "Country"})
	public void method1(@Optional("Sonia")String x,@Optional("Gandhi") String y, @Optional("India")String z)
	{
		System.out.println(x+" " +y+" "+z);
	}

}
