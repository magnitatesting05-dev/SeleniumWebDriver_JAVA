package com.qa.testng;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Test15 {
	@Test(groups= {"smoketest", "regressiontest","realtest"})
	public void method1()
	{	
		System.out.println("Hi");		
	}

	@Test(groups= {"retest", "regressiontest","realtest"})
	public void method2()
	{	
		System.out.println("Hello");
	}

	@Test(groups= {"smoketest","realtest"})
	public void method3()
	{	
		System.out.println("Welcome");	
	}

	@Test(groups= {"regressiontest","realtest"})
	public void method4()
	{	
		System.out.println("how are you?");
	}

}



