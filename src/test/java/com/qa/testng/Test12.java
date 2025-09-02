package com.qa.testng;

import org.testng.annotations.Test;

public class Test12 {
	
	@Test
	public void method1()
	{
		System.out.println("hi");
		
	}
	@Test(dependsOnMethods={"method1"}) //method2() depends on method1(),method1() passed, it will execute method2()
public void method2()
{
		System.out.println("hello");
}
}
