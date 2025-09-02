package com.qa.operators;

public class Test14 {

	public static void main(String[] args) {
	boolean a=true; //boolean variable
	boolean b=false; //boolean variable
	
	System.out.println(a&a);//true,logical and Operator
	System.out.println(a&b);//false
	System.out.println(b&a);//false
	System.out.println(b&b);//false 
	
	System.out.println("-----------------");
	
	System.out.println(a|a);//true, Logical OR operator
	System.out.println(a|b);//true
	System.out.println(b|a);//true
	System.out.println(b|b);//false 
	
	System.out.println("-----------------");
	
	System.out.println(a^a);//false,exclusive OR Operator
	System.out.println(a^b);//true
	System.out.println(b^a);//true
	System.out.println(b^b);//false 
	
	
	

	}

}
