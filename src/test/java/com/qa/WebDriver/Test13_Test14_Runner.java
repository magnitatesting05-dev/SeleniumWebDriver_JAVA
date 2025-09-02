package com.qa.WebDriver;

public class Test13_Test14_Runner {

	public static void main(String[] args) {
		
		//way1: Create a object for Test14 concrete class by using constructors methods
		
		Test14 obj=new Test14();
		obj.method1();
		obj.method2();
		obj.method3();
	
	//way2 : create a object for abstract classs Test13 by using a concrete class Test14

       Test13 obj1=new Test14();
       obj1.method1();
       obj1.method2();
}
}