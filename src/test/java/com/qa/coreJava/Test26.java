package com.qa.coreJava;

public class Test26 {

	public static void main(String[] args) {
		Test25.method2();
		Test25.method3();  // static methods can be called directly using class name
		
		Test25 t =new Test25();
		t.method1();//  creating an object to class test25
		t.method2();
		t.method3();  // non static methods can be called using object reference
	}

}
