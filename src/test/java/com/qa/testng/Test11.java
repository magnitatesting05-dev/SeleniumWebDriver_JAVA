package com.qa.testng;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test11 {

	public int x=10;

	@Test(priority=1, invocationCount=5,successPercentage=50)
	public void method1()
	{
		if(x%2==0)
		{
			System.out.println("Even Number is " +x); //success
			x++;
			Assert.assertTrue(true);
		}
		else
		{
			System.out.println("Odd Number is " +x);   //fail
			x++;
			Assert.fail();
		}


	}



}
