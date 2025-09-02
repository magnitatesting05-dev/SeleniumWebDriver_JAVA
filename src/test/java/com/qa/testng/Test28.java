package com.qa.testng;

import org.testng.annotations.Test;

public class Test28 {
	
	@Test(priority=1)
	
	public void method1()
	{
		System.out.println("Test28 method1");
	}
	@Test(priority=2)
	
      public void method2()
      {
    	  System.out.println("Test28 method2");
      }
}
