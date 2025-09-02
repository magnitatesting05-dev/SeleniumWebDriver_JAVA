package com.qa.testng;

import java.util.NoSuchElementException;

import org.testng.annotations.Test;

public class Test4 {
	
	@Test(expectedExceptions= {ArithmeticException.class,NoSuchElementException.class})
	public void method1()
	{
		int x=10;
		int y= 0;
		int z= x/y;
	}
	
	
	
	

}
