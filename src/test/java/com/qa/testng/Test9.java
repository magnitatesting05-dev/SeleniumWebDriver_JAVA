package com.qa.testng;

import org.testng.annotations.Test;

public class Test9 {
	
	@Test(priority=3)
	public void method1()
	{
		System.out.println("Hi");
	}
	@Test(priority=2)
	public void method2()
	{
		System.out.println("Hello");
	}
	@Test(priority=1)
	public void method3()
	{
		System.out.println("Welcome");
	}
	

}
