package com.qa.coreJava;

public class Test17 {

	public static void main(String[] args) {

		Test16 t1= new Test16(); // No args constructor method
		Test16 t2= new Test16(5) ; // one agrument constructor
		Test16 t3= new Test16(10,20); // 2 argument constructor
		Test16 t4= new Test16( 15,"hello");  // integer and string argumnet constructor
		Test16 t5= new Test16("hello", 15); // String and integer argument 
		Test16 t6 = new Test16(20,32.5f, "Hi"); // intger, float and string argument constructor


	}

}
