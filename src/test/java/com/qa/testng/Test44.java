package com.qa.testng;

import org.testng.ISuite;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class Test44 {
	
@Test
public void method1(ITestContext ct)
{
	int x=10;
	int y=20;
	int z= x+y;
	//set the attribute name and value at suite level
	ISuite s= ct.getSuite();
	      s.setAttribute("output", z);
	
	
	
}

	

}
