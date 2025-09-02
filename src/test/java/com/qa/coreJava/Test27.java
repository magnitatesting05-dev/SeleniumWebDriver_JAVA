package com.qa.coreJava;

public class Test27 {
	public int x=10; // instance variable/static variable
	public static int y =20; // static variable
	
	//non static/ Instance method
	
		public void method1()
		{
				System.out.println("Hi");
				method2(); // non static method
				x=30;      // instance variable
				method4();  // static method
				y=40;      // static variable
		}
		 public void method2()
		 {
			 System.out.println("Hyderabad");
			 
		 }
		
		//static method 
	    public static void method3()
	    {
	    	System.out.println("Hello");
	    	method4(); // static method
	    	y=30;    // static variable
	    	// method1(); // we can not call not static method directly from static method directly
	    	//x=30;         // we can not call static variable direcly from static method directly
	    }
	    public static void method4()
	    {
	    	System.out.println("Welcome");
	    }
	} 



