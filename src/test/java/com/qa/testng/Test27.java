package com.qa.testng;

import org.testng.annotations.Test;

public class Test27 {
	
	@Test(priority=1)
	public void method1()
	{
		System.out.println("Test27 method1");
	}
	
	@Test(priority=2)
      public void method2()
      {
    	  System.out.println("Test27 method2");
      }
}
