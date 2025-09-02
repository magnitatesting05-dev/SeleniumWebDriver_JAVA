package com.qa.coreJava;

public class Test20 {
	
	//properties
	int x=10;
	float y= 20.5f;
	
	//Constructors methods
	public Test20()
	{
		System.out.println("Defalut Constructor method called");
	}
	//Operational methods/ general methods
	
	public void addTwoNumbers(int a,int b)
	{ 
		int c= a+b;
		System.out.println("The sum of two numbers : " +c); // '+ 'act as Addition
	}
	 public void concatTwoStrings(String a, String b)
	 {
		 String c= a+b;
	System.out.println("Concat two Strings : " +c); // '+' act as  concat
	 }
	

}
