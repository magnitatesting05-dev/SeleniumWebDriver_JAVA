package com.qa.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test32 {
	
	//Hard 	Assertion(Assert)
	@Test
	public void method1()
	{
		System.out.println("Test32 method1");
		Assert.assertTrue(false); // fail----> it will fail the test
		                           // true -------> it will pass the test
		System.out.println("welcome to Test32 method1");
	}
	
	@Test
	public void method2()
	{
		System.out.println("Test32 method2");
	}
}

	


