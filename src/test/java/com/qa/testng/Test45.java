package com.qa.testng;

import org.testng.ISuite;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class Test45 {
	@Test
	public void method1(ITestContext ct)
	{
		//retrieve the attribute value
		ISuite s=ct.getSuite();
		   Object k= s.getAttribute("output"); //30
		   System.out.println(k);
	}

}
