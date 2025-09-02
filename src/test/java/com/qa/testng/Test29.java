package com.qa.testng;

import org.testng.annotations.Factory;

public class Test29 {
	@Factory

	public Object[] method5()
	{
		//create objects runner classes

		Test27 obj1=new Test27();
		Test28 obj2=new Test28();

		//store runner classes objects in array
		Object[] tests= new Object[2];
		tests[0]=obj1; //27 test object
		tests[1]=obj2; //28 test object
		return tests; // return array of objects
	}


}
