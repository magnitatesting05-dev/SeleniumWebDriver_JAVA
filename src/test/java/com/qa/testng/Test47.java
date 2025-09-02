package com.qa.testng;

import org.testng.ISuite;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class Test47 {
	@Test
	public void method2(ITestContext ct)
	{
		//retrieve the attribute value
		   ISuite r= ct.getSuite();
		Object k= r.getAttribute("output1"); //facebook login or sing uo
		System.out.println(k);
		   
	}

}
