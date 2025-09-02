package com.qa.testng;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Test33 {
	
	//soft 	Assertion(verify)
	@Test
	public void method1()
	{
		System.out.println("Test33 method1");
		SoftAssert sa=new SoftAssert();
		sa.assertTrue(false); // fail----> it will fail the test
		                           // true -------> it will pass the test
		System.out.println("welcome to Test33 method1");
		sa.assertAll(); // this will report all the softassertions that have failed
	}
	
	@Test
	public void method2()
	{
		System.out.println("Test33 method2");
	}
}

	


