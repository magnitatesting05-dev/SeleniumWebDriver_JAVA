package com.qa.testng;

import org.testng.annotations.Test;

public class Test5 {
	
	@Test(invocationCount=10)
	public void method1()
	{
		System.out.println("Hello");
	}
	

}
