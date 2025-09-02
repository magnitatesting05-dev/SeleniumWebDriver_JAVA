package com.qa.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test14 {
	@Test
	public void method1()
	{
		System.out.println("Hi");
		Assert.fail();
	}

	@Test(dependsOnMethods={"method1"},alwaysRun=true)
	public void method2()
	{
		System.out.println("Hello")	;
	}
}
