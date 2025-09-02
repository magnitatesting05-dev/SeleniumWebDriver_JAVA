package com.qa.testng;

import org.testng.annotations.Test;

public class Test21 {
	@Test(priority=1)
	public void method1()
	{
		System.out.println("hi");
	}
	@Test(priority=2, enabled=false)
	public void method2()
	{
		System.out.println("hello");
	}
	@Test(priority=3)
	public void method3()
	{
		System.out.println("welcome");
	}

	
}
