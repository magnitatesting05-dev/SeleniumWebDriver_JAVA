package com.qa.testng;

import org.testng.annotations.Test;

public class Test7 {
	
	@Test(invocationCount=10,invocationTimeOut=10000)
	public void method1()
	{
		System.out.println("Hi");
	}
	

}
